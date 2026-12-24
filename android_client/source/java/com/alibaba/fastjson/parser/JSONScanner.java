package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import com.taobao.weex.common.WXRequest;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    private boolean checkTime(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c2 >= '0' && c2 <= '4') {
                }
                return false;
            }
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        }
        if (c3 < '0' || c3 > '5') {
            if (c3 != '6' || c4 != '0') {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        return (c5 < '0' || c5 > '5') ? c5 == '6' && c6 == '0' : c6 >= '0' && c6 <= '9';
    }

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = str.length();
        this.f89bp = -1;
        next();
        if (this.f90ch == 65279) {
            next();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        return i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i = this.f89bp + 1;
        this.f89bp = i;
        char cCharAt = i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
        this.f90ch = cCharAt;
        return cCharAt;
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    protected final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.f89bp, cArr);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token == 26) {
            int i = this.f91np + 1;
            int i2 = this.f92sp;
            if (i2 % 2 != 0) {
                throw new JSONException("illegal state. " + i2);
            }
            int i3 = i2 / 2;
            byte[] bArr = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = (i4 * 2) + i;
                char cCharAt = this.text.charAt(i5);
                char cCharAt2 = this.text.charAt(i5 + 1);
                char c = '0';
                int i6 = cCharAt - (cCharAt <= '9' ? '0' : '7');
                if (cCharAt2 > '9') {
                    c = '7';
                }
                bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c));
            }
            return bArr;
        }
        if (!this.hasSpecial) {
            return IOUtils.decodeBase64(this.text, this.f91np + 1, this.f92sp);
        }
        return IOUtils.decodeBase64(new String(this.sbuf, 0, this.f92sp));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        if (!this.hasSpecial) {
            return subString(this.f91np + 1, this.f92sp);
        }
        return new String(this.sbuf, 0, this.f92sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            if (i2 < this.sbuf.length) {
                this.text.getChars(i, i + i2, this.sbuf, 0);
                return new String(this.sbuf, 0, i2);
            }
            char[] cArr = new char[i2];
            this.text.getChars(i, i2 + i, cArr, 0);
            return new String(cArr);
        }
        return this.text.substring(i, i2 + i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID && i2 < this.sbuf.length) {
            this.text.getChars(i, i2 + i, this.sbuf, 0);
            return this.sbuf;
        }
        char[] cArr = new char[i2];
        this.text.getChars(i, i2 + i, cArr, 0);
        return cArr;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.f91np + this.f92sp) - 1);
        int i = this.f92sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        return subString(this.f91np, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.f91np + this.f92sp) - 1);
        int i = this.f92sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        if (i > 65535) {
            throw new JSONException("decimal overflow");
        }
        int i2 = this.f91np;
        if (i < this.sbuf.length) {
            this.text.getChars(i2, i2 + i, this.sbuf, 0);
            return new BigDecimal(this.sbuf, 0, i, MathContext.UNLIMITED);
        }
        char[] cArr = new char[i];
        this.text.getChars(i2, i2 + i, cArr, 0);
        return new BigDecimal(cArr, 0, i, MathContext.UNLIMITED);
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.f89bp);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        if (r5 != ' ') goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean scanISO8601DateIfMatch(boolean z, int i) throws NumberFormatException {
        boolean z2;
        char c;
        char c2;
        char c3;
        char c4;
        char cCharAt;
        char c5;
        int i2;
        int i3;
        int i4;
        int i5;
        char c6;
        char c7;
        char cCharAt2;
        char c8;
        char c9;
        char c10;
        int i6;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        int i7;
        char c18;
        int i8;
        int i9;
        char cCharAt3;
        char c19;
        char c20;
        char c21;
        int i10;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        if (i < 8) {
            return false;
        }
        char cCharAt7 = charAt(this.f89bp);
        char cCharAt8 = charAt(this.f89bp + 1);
        char cCharAt9 = charAt(this.f89bp + 2);
        char cCharAt10 = charAt(this.f89bp + 3);
        char cCharAt11 = charAt(this.f89bp + 4);
        char cCharAt12 = charAt(this.f89bp + 5);
        char cCharAt13 = charAt(this.f89bp + 6);
        char cCharAt14 = charAt(this.f89bp + 7);
        if (z || i <= 13) {
            z2 = false;
        } else {
            char cCharAt15 = charAt((this.f89bp + i) - 1);
            z2 = false;
            char cCharAt16 = charAt((this.f89bp + i) - 2);
            if (cCharAt7 == '/' && cCharAt8 == 'D' && cCharAt9 == 'a' && cCharAt10 == 't' && cCharAt11 == 'e' && cCharAt12 == '(' && cCharAt15 == '/' && cCharAt16 == ')') {
                int i11 = -1;
                for (int i12 = 6; i12 < i; i12++) {
                    char cCharAt17 = charAt(this.f89bp + i12);
                    if (cCharAt17 != '+') {
                        if (cCharAt17 < '0' || cCharAt17 > '9') {
                            break;
                        }
                    } else {
                        i11 = i12;
                    }
                }
                if (i11 == -1) {
                    return false;
                }
                int i13 = this.f89bp + 6;
                long j = Long.parseLong(subString(i13, (this.f89bp + i11) - i13));
                this.calendar = Calendar.getInstance(this.timeZone, this.locale);
                this.calendar.setTimeInMillis(j);
                this.token = 5;
                return true;
            }
        }
        if (i != 8 && i != 14) {
            if (i == 16) {
                char cCharAt18 = charAt(this.f89bp + 10);
                if (cCharAt18 == 'T') {
                }
            } else if (i != 17 || charAt(this.f89bp + 6) == '-') {
                if (i < 9) {
                    return z2;
                }
                char cCharAt19 = charAt(this.f89bp + 8);
                char cCharAt20 = charAt(this.f89bp + 9);
                if ((cCharAt11 == '-' && cCharAt14 == '-') || (cCharAt11 == '/' && cCharAt14 == '/')) {
                    if (cCharAt20 == ' ') {
                        c11 = cCharAt7;
                        c12 = cCharAt12;
                        c13 = cCharAt10;
                        c14 = cCharAt13;
                        c15 = cCharAt19;
                        c16 = cCharAt8;
                        c17 = cCharAt9;
                        i7 = 9;
                        c18 = '0';
                    } else {
                        c11 = cCharAt7;
                        c12 = cCharAt12;
                        c13 = cCharAt10;
                        c15 = cCharAt20;
                        c14 = cCharAt13;
                        c18 = cCharAt19;
                        c16 = cCharAt8;
                        c17 = cCharAt9;
                        i7 = 10;
                    }
                } else if (cCharAt11 == '-' && cCharAt13 == '-') {
                    if (cCharAt19 == ' ') {
                        c11 = cCharAt7;
                        c14 = cCharAt12;
                        c13 = cCharAt10;
                        c15 = cCharAt14;
                        c16 = cCharAt8;
                        c17 = cCharAt9;
                        i7 = 8;
                        c12 = '0';
                        c18 = '0';
                    } else {
                        c11 = cCharAt7;
                        c14 = cCharAt12;
                        c13 = cCharAt10;
                        c18 = cCharAt14;
                        c15 = cCharAt19;
                        c16 = cCharAt8;
                        c17 = cCharAt9;
                        i7 = 9;
                        c12 = '0';
                    }
                } else if ((cCharAt9 == '.' && cCharAt12 == '.') || (cCharAt9 == '-' && cCharAt12 == '-')) {
                    c18 = cCharAt7;
                    c14 = cCharAt11;
                    c12 = cCharAt10;
                    c13 = cCharAt20;
                    c11 = cCharAt13;
                    c16 = cCharAt14;
                    c17 = cCharAt19;
                    c15 = cCharAt8;
                    i7 = 10;
                } else if (cCharAt19 == 'T') {
                    c11 = cCharAt7;
                    c12 = cCharAt11;
                    c14 = cCharAt12;
                    c13 = cCharAt10;
                    c18 = cCharAt13;
                    c15 = cCharAt14;
                    c16 = cCharAt8;
                    c17 = cCharAt9;
                    i7 = 8;
                } else {
                    if (cCharAt11 != 24180 && cCharAt11 != 45380) {
                        return z2;
                    }
                    if (cCharAt14 != 26376 && cCharAt14 != 50900) {
                        if (cCharAt13 != 26376 && cCharAt13 != 50900) {
                            return z2;
                        }
                        if (cCharAt19 == 26085 || cCharAt19 == 51068) {
                            c11 = cCharAt7;
                            c14 = cCharAt12;
                            c13 = cCharAt10;
                            c15 = cCharAt14;
                            c16 = cCharAt8;
                            c17 = cCharAt9;
                            i7 = 10;
                            c12 = '0';
                            c18 = '0';
                        } else {
                            if (cCharAt20 != 26085 && cCharAt20 != 51068) {
                                return z2;
                            }
                            c11 = cCharAt7;
                            c14 = cCharAt12;
                            c13 = cCharAt10;
                            c18 = cCharAt14;
                            c15 = cCharAt19;
                            c16 = cCharAt8;
                            c17 = cCharAt9;
                            i7 = 10;
                            c12 = '0';
                        }
                    } else if (cCharAt20 == 26085 || cCharAt20 == 51068) {
                        c11 = cCharAt7;
                        c12 = cCharAt12;
                        c13 = cCharAt10;
                        c14 = cCharAt13;
                        c15 = cCharAt19;
                        c16 = cCharAt8;
                        c17 = cCharAt9;
                        i7 = 10;
                        c18 = '0';
                    } else {
                        if (charAt(this.f89bp + 10) != 26085 && charAt(this.f89bp + 10) != 51068) {
                            return z2;
                        }
                        c11 = cCharAt7;
                        c12 = cCharAt12;
                        c13 = cCharAt10;
                        c15 = cCharAt20;
                        c14 = cCharAt13;
                        c18 = cCharAt19;
                        c16 = cCharAt8;
                        c17 = cCharAt9;
                        i7 = 11;
                    }
                }
                char c22 = c11;
                char c23 = c16;
                char c24 = c17;
                char c25 = c13;
                char c26 = c12;
                char c27 = c14;
                char c28 = c18;
                char c29 = c15;
                if (!checkDate(c11, c16, c17, c13, c12, c14, c18, c15)) {
                    return z2;
                }
                setCalendar(c22, c23, c24, c25, c26, c27, c28, c29);
                char cCharAt21 = charAt(this.f89bp + i7);
                if (cCharAt21 == 'T' && i == 16 && i7 == 8 && charAt(this.f89bp + 15) == 'Z') {
                    char cCharAt22 = charAt(this.f89bp + i7 + 1);
                    char cCharAt23 = charAt(this.f89bp + i7 + 2);
                    char cCharAt24 = charAt(this.f89bp + i7 + 3);
                    char cCharAt25 = charAt(this.f89bp + i7 + 4);
                    char cCharAt26 = charAt(this.f89bp + i7 + 5);
                    char cCharAt27 = charAt(this.f89bp + i7 + 6);
                    if (!checkTime(cCharAt22, cCharAt23, cCharAt24, cCharAt25, cCharAt26, cCharAt27)) {
                        return z2;
                    }
                    setTime(cCharAt22, cCharAt23, cCharAt24, cCharAt25, cCharAt26, cCharAt27);
                    this.calendar.set(14, 0);
                    if (this.calendar.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs = TimeZone.getAvailableIDs(0);
                        if (availableIDs.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                        }
                    }
                    this.token = 5;
                    return true;
                }
                if (cCharAt21 != 'T' && (cCharAt21 != ' ' || z)) {
                    if (cCharAt21 == '\"' || cCharAt21 == 26 || cCharAt21 == 26085 || cCharAt21 == 51068) {
                        this.calendar.set(11, 0);
                        this.calendar.set(12, 0);
                        this.calendar.set(13, 0);
                        this.calendar.set(14, 0);
                        int i14 = this.f89bp + i7;
                        this.f89bp = i14;
                        this.f90ch = charAt(i14);
                        this.token = 5;
                        return true;
                    }
                    if ((cCharAt21 != '+' && cCharAt21 != '-') || this.len != i7 + 6 || charAt(this.f89bp + i7 + 3) != ':' || charAt(this.f89bp + i7 + 4) != '0' || charAt(this.f89bp + i7 + 5) != '0') {
                        return false;
                    }
                    setTime('0', '0', '0', '0', '0', '0');
                    this.calendar.set(14, 0);
                    setTimeZone(cCharAt21, charAt(this.f89bp + i7 + 1), charAt(this.f89bp + i7 + 2));
                    return true;
                }
                if (i < i7 + 9 || charAt(this.f89bp + i7 + 3) != ':' || charAt(this.f89bp + i7 + 6) != ':') {
                    return false;
                }
                char cCharAt28 = charAt(this.f89bp + i7 + 1);
                char cCharAt29 = charAt(this.f89bp + i7 + 2);
                char cCharAt30 = charAt(this.f89bp + i7 + 4);
                char cCharAt31 = charAt(this.f89bp + i7 + 5);
                char cCharAt32 = charAt(this.f89bp + i7 + 7);
                char cCharAt33 = charAt(this.f89bp + i7 + 8);
                if (!checkTime(cCharAt28, cCharAt29, cCharAt30, cCharAt31, cCharAt32, cCharAt33)) {
                    return false;
                }
                setTime(cCharAt28, cCharAt29, cCharAt30, cCharAt31, cCharAt32, cCharAt33);
                if (charAt(this.f89bp + i7 + 9) == '.') {
                    int i15 = i7 + 11;
                    if (i < i15 || (cCharAt4 = charAt(this.f89bp + i7 + 10)) < '0' || cCharAt4 > '9') {
                        return false;
                    }
                    i9 = cCharAt4 - '0';
                    if (i <= i15 || (cCharAt6 = charAt(this.f89bp + i7 + 11)) < '0' || cCharAt6 > '9') {
                        i8 = 1;
                    } else {
                        i9 = (i9 * 10) + (cCharAt6 - '0');
                        i8 = 2;
                    }
                    if (i8 == 2 && (cCharAt5 = charAt(this.f89bp + i7 + 12)) >= '0' && cCharAt5 <= '9') {
                        i9 = (i9 * 10) + (cCharAt5 - '0');
                        i8 = 3;
                    }
                } else {
                    i8 = -1;
                    i9 = 0;
                }
                this.calendar.set(14, i9);
                char cCharAt34 = charAt(this.f89bp + i7 + 10 + i8);
                if (cCharAt34 == ' ') {
                    i8++;
                    cCharAt34 = charAt(this.f89bp + i7 + 10 + i8);
                }
                int i16 = i8;
                char c30 = cCharAt34;
                if (c30 == '+' || c30 == '-') {
                    char cCharAt35 = charAt(this.f89bp + i7 + 10 + i16 + 1);
                    if (cCharAt35 < '0' || cCharAt35 > '1' || (cCharAt3 = charAt(this.f89bp + i7 + 10 + i16 + 2)) < '0' || cCharAt3 > '9') {
                        return false;
                    }
                    char cCharAt36 = charAt(this.f89bp + i7 + 10 + i16 + 3);
                    if (cCharAt36 == ':') {
                        char cCharAt37 = charAt(this.f89bp + i7 + 10 + i16 + 4);
                        char cCharAt38 = charAt(this.f89bp + i7 + 10 + i16 + 5);
                        if (cCharAt37 == '4' && cCharAt38 == '5') {
                            if (cCharAt35 != '1' || (cCharAt3 != '2' && cCharAt3 != '3')) {
                                if (cCharAt35 != '0') {
                                    return false;
                                }
                                if (cCharAt3 != '5' && cCharAt3 != '8') {
                                    return false;
                                }
                            }
                        } else if ((cCharAt37 != '0' && cCharAt37 != '3') || cCharAt38 != '0') {
                            return false;
                        }
                        c20 = cCharAt37;
                        c19 = cCharAt3;
                        c21 = cCharAt38;
                        i10 = 6;
                    } else {
                        if (cCharAt36 == '0') {
                            char cCharAt39 = charAt(this.f89bp + i7 + 10 + i16 + 4);
                            if (cCharAt39 != '0' && cCharAt39 != '3') {
                                return false;
                            }
                            c20 = cCharAt39;
                            c19 = cCharAt3;
                        } else {
                            if (cCharAt36 == '3' && charAt(this.f89bp + i7 + 10 + i16 + 4) == '0') {
                                c19 = cCharAt3;
                                c20 = '3';
                            }
                            if (cCharAt36 == '4' && charAt(this.f89bp + i7 + 10 + i16 + 4) == '5') {
                                c19 = cCharAt3;
                                c20 = '4';
                                c21 = '5';
                                i10 = 5;
                            } else {
                                c19 = cCharAt3;
                                c20 = '0';
                                c21 = '0';
                                i10 = 3;
                            }
                        }
                        c21 = '0';
                        i10 = 5;
                    }
                    setTimeZone(c30, cCharAt35, c19, c20, c21);
                } else if (c30 == 'Z') {
                    if (this.calendar.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                        if (availableIDs2.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                        }
                    }
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                int i17 = i7 + 10 + i16 + i10;
                char cCharAt40 = charAt(this.f89bp + i17);
                if (cCharAt40 != 26 && cCharAt40 != '\"') {
                    return false;
                }
                int i18 = this.f89bp + i17;
                this.f89bp = i18;
                this.f90ch = charAt(i18);
                this.token = 5;
                return true;
            }
        }
        if (z) {
            return z2;
        }
        char cCharAt41 = charAt(this.f89bp + 8);
        boolean z3 = cCharAt11 == '-' && cCharAt14 == '-';
        boolean z4 = z3 && i == 16;
        boolean z5 = z3 && i == 17;
        if (z5 || z4) {
            c = cCharAt7;
            c2 = cCharAt12;
            c3 = cCharAt10;
            c4 = cCharAt13;
            cCharAt = charAt(this.f89bp + 9);
            c5 = cCharAt41;
        } else if (cCharAt11 == '-' && cCharAt13 == '-') {
            c = cCharAt7;
            c4 = cCharAt12;
            c3 = cCharAt10;
            cCharAt = cCharAt14;
            c2 = '0';
            c5 = '0';
        } else {
            c = cCharAt7;
            c2 = cCharAt11;
            c4 = cCharAt12;
            c3 = cCharAt10;
            c5 = cCharAt13;
            cCharAt = cCharAt14;
        }
        char c31 = c2;
        char c32 = c4;
        char c33 = c5;
        char c34 = cCharAt;
        if (!checkDate(c, cCharAt8, cCharAt9, c3, c2, c4, c5, cCharAt)) {
            return false;
        }
        setCalendar(c, cCharAt8, cCharAt9, c3, c31, c32, c33, c34);
        if (i != 8) {
            char cCharAt42 = charAt(this.f89bp + 9);
            char cCharAt43 = charAt(this.f89bp + 10);
            char cCharAt44 = charAt(this.f89bp + 11);
            char cCharAt45 = charAt(this.f89bp + 12);
            char cCharAt46 = charAt(this.f89bp + 13);
            if ((z5 && cCharAt43 == 'T' && cCharAt46 == ':' && charAt(this.f89bp + 16) == 'Z') || (z4 && ((cCharAt43 == ' ' || cCharAt43 == 'T') && cCharAt46 == ':'))) {
                char cCharAt47 = charAt(this.f89bp + 14);
                cCharAt2 = charAt(this.f89bp + 15);
                c10 = cCharAt44;
                c8 = cCharAt47;
                c9 = cCharAt45;
                c7 = '0';
                c6 = '0';
            } else {
                c6 = cCharAt46;
                c7 = cCharAt45;
                cCharAt2 = cCharAt44;
                c8 = cCharAt43;
                c9 = cCharAt42;
                c10 = cCharAt41;
            }
            boolean zCheckTime = checkTime(c10, c9, c8, cCharAt2, c7, c6);
            char c35 = c8;
            char c36 = c10;
            char c37 = c9;
            if (!zCheckTime) {
                return false;
            }
            if (i != 17 || z5) {
                i6 = 0;
            } else {
                char cCharAt48 = charAt(this.f89bp + 14);
                char cCharAt49 = charAt(this.f89bp + 15);
                char cCharAt50 = charAt(this.f89bp + 16);
                if (cCharAt48 < '0' || cCharAt48 > '9' || cCharAt49 < '0' || cCharAt49 > '9' || cCharAt50 < '0' || cCharAt50 > '9') {
                    return false;
                }
                i6 = ((cCharAt48 - '0') * 100) + ((cCharAt49 - '0') * 10) + (cCharAt50 - '0');
            }
            i3 = ((c35 - '0') * 10) + (cCharAt2 - '0');
            i5 = (c37 - '0') + ((c36 - '0') * 10);
            i2 = ((c7 - '0') * 10) + (c6 - '0');
            i4 = i6;
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        this.calendar.set(11, i5);
        this.calendar.set(12, i3);
        this.calendar.set(13, i2);
        this.calendar.set(14, i4);
        this.token = 5;
        return true;
    }

    protected void setTime(char c, char c2, char c3, char c4, char c5, char c6) {
        this.calendar.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.calendar.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    protected void setTimeZone(char c, char c2, char c3) {
        setTimeZone(c, c2, c3, '0', '0');
    }

    protected void setTimeZone(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * 3600000) + ((((c4 - '0') * 10) + (c5 - '0')) * WXRequest.DEFAULT_TIMEOUT_MS);
        if (c == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            this.calendar.setTimeZone(new SimpleTimeZone(i, Integer.toString(i)));
        }
    }

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        this.calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.calendar.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        return this.f89bp == this.len || (this.f90ch == 26 && this.f89bp + 1 >= this.len);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if (r12 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
    
        if (r4 >= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        if (r7 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0071, code lost:
    
        if (r12 == '\"') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0075, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        r15 = r15 + 2;
        r12 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        if (r12 == ',') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0083, code lost:
    
        if (r12 != '}') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008a, code lost:
    
        if (isWhitespace(r12) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        r15 = r11 + 1;
        r12 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0093, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0095, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0096, code lost:
    
        r11 = r11 - 1;
        r14.f89bp = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009b, code lost:
    
        if (r12 != ',') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009d, code lost:
    
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
        r14.f90ch = charAt(r15);
        r14.matchStat = 3;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ad, code lost:
    
        if (r3 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b0, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b1, code lost:
    
        if (r12 != '}') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b3, code lost:
    
        r14.f89bp = r11;
        r8 = r14.f89bp + 1;
        r14.f89bp = r8;
        r8 = charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00be, code lost:
    
        if (r8 != ',') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c0, code lost:
    
        r14.token = 16;
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
        r14.f90ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d0, code lost:
    
        if (r8 != ']') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d2, code lost:
    
        r14.token = 15;
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
        r14.f90ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e2, code lost:
    
        if (r8 != '}') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e4, code lost:
    
        r14.token = 13;
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
        r14.f90ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f6, code lost:
    
        if (r8 != 26) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f8, code lost:
    
        r14.token = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fc, code lost:
    
        r14.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0104, code lost:
    
        if (isWhitespace(r8) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0106, code lost:
    
        r8 = r14.f89bp + 1;
        r14.f89bp = r8;
        r8 = charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0110, code lost:
    
        r14.f89bp = r1;
        r14.f90ch = r2;
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0116, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0117, code lost:
    
        if (r3 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x011a, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x007c, code lost:
    
        r11 = r15;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int scanFieldInt(char[] cArr) {
        this.matchStat = 0;
        int i = this.f89bp;
        char c = this.f90ch;
        if (!charArrayCompare(this.text, this.f89bp, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.f89bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2 = length + 2;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = cCharAt - '0';
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = charAt(i2);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            int i5 = i3 * 10;
            if (i5 < i3) {
                this.matchStat = -1;
                return 0;
            }
            i3 = i5 + (cCharAt2 - '0');
            i2 = i4;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.f89bp;
        char c = this.f90ch;
        while (!charArrayCompare(this.text, this.f89bp, cArr)) {
            if (isWhitespace(this.f90ch)) {
                next();
                while (isWhitespace(this.f90ch)) {
                    next();
                }
            } else {
                this.matchStat = -2;
                return stringDefaultValue();
            }
        }
        int length = this.f89bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        int i3 = 0;
        if (cCharAt != '\"') {
            while (isWhitespace(cCharAt)) {
                i3++;
                int i4 = i2 + 1;
                char cCharAt2 = charAt(i2);
                i2 = i4;
                cCharAt = cCharAt2;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int iIndexOf = indexOf('\"', i2);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(i2, iIndexOf - i2);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i5 = 0;
                for (int i6 = iIndexOf - 1; i6 >= 0 && charAt(i6) == '\\'; i6--) {
                    i5++;
                }
                if (i5 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf('\"', iIndexOf + 1);
            }
            int length2 = iIndexOf - (((this.f89bp + cArr.length) + 1) + i3);
            strSubString = readString(sub_chars(this.f89bp + cArr.length + 1 + i3, length2), length2);
        }
        if ((this.features & Feature.TrimStringFieldValue.mask) != 0) {
            strSubString = strSubString.trim();
        }
        char cCharAt3 = charAt(iIndexOf + 1);
        while (cCharAt3 != ',' && cCharAt3 != '}') {
            if (isWhitespace(cCharAt3)) {
                char cCharAt4 = charAt(iIndexOf + 2);
                iIndexOf++;
                cCharAt3 = cCharAt4;
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        this.f89bp = iIndexOf + 1;
        this.f90ch = cCharAt3;
        if (cCharAt3 == ',') {
            int i7 = this.f89bp + 1;
            this.f89bp = i7;
            this.f90ch = charAt(i7);
            this.matchStat = 3;
            return strSubString;
        }
        int i8 = this.f89bp + 1;
        this.f89bp = i8;
        char cCharAt5 = charAt(i8);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i9 = this.f89bp + 1;
            this.f89bp = i9;
            this.f90ch = charAt(i9);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i10 = this.f89bp + 1;
            this.f89bp = i10;
            this.f90ch = charAt(i10);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i11 = this.f89bp + 1;
            this.f89bp = i11;
            this.f90ch = charAt(i11);
        } else if (cCharAt5 == 26) {
            this.token = 20;
        } else {
            this.f89bp = i;
            this.f90ch = c;
            this.matchStat = -1;
            return stringDefaultValue();
        }
        this.matchStat = 4;
        return strSubString;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        Date date;
        char cCharAt;
        long j;
        Date date2;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        int i = this.f89bp;
        char c = this.f90ch;
        Date date3 = null;
        if (!charArrayCompare(this.text, this.f89bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.f89bp + cArr.length;
        int i2 = length + 1;
        char cCharAt3 = charAt(length);
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf('\"', i2);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.f89bp = i2;
            if (scanISO8601DateIfMatch(false, iIndexOf - i2)) {
                date2 = this.calendar.getTime();
                cCharAt2 = charAt(iIndexOf + 1);
                this.f89bp = i;
                while (cCharAt2 != ',' && cCharAt2 != '}') {
                    if (isWhitespace(cCharAt2)) {
                        int i3 = iIndexOf + 1;
                        char cCharAt4 = charAt(iIndexOf + 2);
                        iIndexOf = i3;
                        cCharAt2 = cCharAt4;
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                }
                this.f89bp = iIndexOf + 1;
                this.f90ch = cCharAt2;
                date = null;
            } else {
                this.f89bp = i;
                this.matchStat = -1;
                return null;
            }
        } else {
            char c2 = '9';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i2);
                i2 = length + 2;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                date = null;
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    int i4 = i2 + 1;
                    date = date3;
                    cCharAt = charAt(i2);
                    if (cCharAt < '0' || cCharAt > c2) {
                        break;
                    }
                    j = (j * 10) + (cCharAt - '0');
                    i2 = i4;
                    date3 = date;
                    c2 = '9';
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.f89bp = i2;
                }
            }
            if (j < 0) {
                this.matchStat = -1;
                return date;
            }
            if (z) {
                j = -j;
            }
            date2 = new Date(j);
            cCharAt2 = cCharAt;
        }
        if (cCharAt2 == ',') {
            int i5 = this.f89bp + 1;
            this.f89bp = i5;
            this.f90ch = charAt(i5);
            this.matchStat = 3;
            this.token = 16;
            return date2;
        }
        int i6 = this.f89bp + 1;
        this.f89bp = i6;
        char cCharAt5 = charAt(i6);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i7 = this.f89bp + 1;
            this.f89bp = i7;
            this.f90ch = charAt(i7);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i8 = this.f89bp + 1;
            this.f89bp = i8;
            this.f90ch = charAt(i8);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i9 = this.f89bp + 1;
            this.f89bp = i9;
            this.f90ch = charAt(i9);
        } else if (cCharAt5 == 26) {
            this.token = 20;
        } else {
            this.f89bp = i;
            this.f90ch = c;
            this.matchStat = -1;
            return date;
        }
        this.matchStat = 4;
        return date2;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        while (!charArrayCompare(this.text, this.f89bp, cArr)) {
            if (isWhitespace(this.f90ch)) {
                next();
                while (isWhitespace(this.f90ch)) {
                    next();
                }
            } else {
                this.matchStat = -2;
                return 0L;
            }
        }
        int length = this.f89bp + cArr.length;
        int i = length + 1;
        char cCharAt = charAt(length);
        if (cCharAt != '\"') {
            while (isWhitespace(cCharAt)) {
                cCharAt = charAt(i);
                i++;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
        }
        long j = TypeUtils.fnv1a_64_magic_hashcode;
        while (true) {
            int i2 = i + 1;
            char cCharAt2 = charAt(i);
            if (cCharAt2 == '\"') {
                this.f89bp = i2;
                char cCharAt3 = charAt(this.f89bp);
                this.f90ch = cCharAt3;
                while (cCharAt3 != ',') {
                    if (cCharAt3 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.f89bp + 1;
                            this.f89bp = i3;
                            this.f90ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.f89bp + 1;
                            this.f89bp = i4;
                            this.f90ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.f89bp + 1;
                            this.f89bp = i5;
                            this.f90ch = charAt(i5);
                        } else if (current == 26) {
                            this.token = 20;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (isWhitespace(cCharAt3)) {
                        int i6 = this.f89bp + 1;
                        this.f89bp = i6;
                        cCharAt3 = charAt(i6);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i7 = this.f89bp + 1;
                this.f89bp = i7;
                this.f90ch = charAt(i7);
                this.matchStat = 3;
                return j;
            }
            if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ cCharAt2) * TypeUtils.fnv1a_64_magic_prime;
            i = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e4, code lost:
    
        if (r1 != ']') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ea, code lost:
    
        if (r3.size() != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ec, code lost:
    
        r2 = r9 + 1;
        r1 = charAt(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f3, code lost:
    
        r18.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        return null;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        int i;
        char cCharAt;
        boolean z;
        char cCharAt2;
        int i2;
        this.matchStat = 0;
        while (true) {
            if (this.f90ch != '\n' && this.f90ch != ' ') {
                break;
            }
            int i3 = this.f89bp + 1;
            this.f89bp = i3;
            this.f90ch = i3 >= this.len ? JSONLexer.EOI : this.text.charAt(i3);
        }
        if (!charArrayCompare(this.text, this.f89bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int i4 = this.f89bp;
        char c = this.f90ch;
        int length = this.f89bp + cArr.length;
        int i5 = length + 1;
        if (charAt(length) != '[') {
            if (this.text.startsWith("ull", i5)) {
                i = length + 5;
                cCharAt = charAt(length + 4);
                collectionNewCollectionByType = null;
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            int i6 = length + 2;
            char cCharAt3 = charAt(i5);
            while (true) {
                if (cCharAt3 != '\"') {
                    if (cCharAt3 != 'n' || !this.text.startsWith("ull", i6)) {
                        break;
                    }
                    char cCharAt4 = charAt(i6 + 3);
                    collectionNewCollectionByType.add(null);
                    cCharAt2 = cCharAt4;
                    i2 = i6 + 4;
                } else {
                    int iIndexOf = indexOf('\"', i6);
                    if (iIndexOf == -1) {
                        throw new JSONException("unclosed str");
                    }
                    String strSubString = subString(i6, iIndexOf - i6);
                    if (strSubString.indexOf(92) != -1) {
                        while (true) {
                            int i7 = 0;
                            for (int i8 = iIndexOf - 1; i8 >= 0 && charAt(i8) == '\\'; i8--) {
                                i7++;
                            }
                            if (i7 % 2 == 0) {
                                break;
                            }
                            iIndexOf = indexOf('\"', iIndexOf + 1);
                        }
                        int i9 = iIndexOf - i6;
                        strSubString = readString(sub_chars(i6, i9), i9);
                    }
                    int i10 = iIndexOf + 1;
                    i2 = iIndexOf + 2;
                    cCharAt2 = charAt(i10);
                    collectionNewCollectionByType.add(strSubString);
                }
                if (cCharAt2 == ',') {
                    i6 = i2 + 1;
                    cCharAt3 = charAt(i2);
                } else if (cCharAt2 == ']') {
                    i = i2 + 1;
                    cCharAt = charAt(i2);
                    while (isWhitespace(cCharAt)) {
                        int i11 = i + 1;
                        char cCharAt5 = charAt(i);
                        i = i11;
                        cCharAt = cCharAt5;
                    }
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
        }
        this.f89bp = i;
        if (cCharAt == ',') {
            this.f90ch = charAt(this.f89bp);
            this.matchStat = 3;
            return collectionNewCollectionByType;
        }
        if (cCharAt == '}') {
            char cCharAt6 = charAt(this.f89bp);
            do {
                if (cCharAt6 == ',') {
                    this.token = 16;
                    int i12 = this.f89bp + 1;
                    this.f89bp = i12;
                    this.f90ch = charAt(i12);
                } else if (cCharAt6 == ']') {
                    this.token = 15;
                    int i13 = this.f89bp + 1;
                    this.f89bp = i13;
                    this.f90ch = charAt(i13);
                } else if (cCharAt6 == '}') {
                    this.token = 13;
                    int i14 = this.f89bp + 1;
                    this.f89bp = i14;
                    this.f90ch = charAt(i14);
                } else if (cCharAt6 == 26) {
                    this.token = 20;
                    this.f90ch = cCharAt6;
                } else {
                    z = false;
                    while (isWhitespace(cCharAt6)) {
                        int i15 = i + 1;
                        char cCharAt7 = charAt(i);
                        this.f89bp = i15;
                        i = i15;
                        cCharAt6 = cCharAt7;
                        z = true;
                    }
                }
                this.matchStat = 4;
                return collectionNewCollectionByType;
            } while (z);
            this.matchStat = -1;
            return null;
        }
        this.f90ch = c;
        this.f89bp = i4;
        this.matchStat = -1;
        return null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        int i;
        long j;
        char cCharAt;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f89bp;
        char c = this.f90ch;
        long j2 = 0;
        if (!charArrayCompare(this.text, this.f89bp, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.f89bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3 = length + 2;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(i3);
            i3++;
            z = true;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.f89bp = i2;
            this.f90ch = c;
            this.matchStat = -1;
            return 0L;
        }
        long j3 = cCharAt2 - '0';
        while (true) {
            i = i3 + 1;
            j = j2;
            cCharAt = charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j3 = (j3 * 10) + (cCharAt - '0');
            i3 = i;
            j2 = j;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return j;
        }
        if (z2) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return j;
            }
            cCharAt = charAt(i);
            i = i3 + 2;
        }
        if (cCharAt == ',' || cCharAt == '}') {
            this.f89bp = i - 1;
        }
        if (j3 < j && (j3 != Long.MIN_VALUE || !z)) {
            this.f89bp = i2;
            this.f90ch = c;
            this.matchStat = -1;
            return j;
        }
        while (true) {
            if (cCharAt == ',') {
                int i4 = this.f89bp + 1;
                this.f89bp = i4;
                this.f90ch = charAt(i4);
                this.matchStat = 3;
                this.token = 16;
                if (z) {
                    return -j3;
                }
            } else if (cCharAt == '}') {
                int i5 = this.f89bp + 1;
                this.f89bp = i5;
                char cCharAt3 = charAt(i5);
                while (true) {
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i6 = this.f89bp + 1;
                        this.f89bp = i6;
                        this.f90ch = charAt(i6);
                        break;
                    }
                    if (cCharAt3 == ']') {
                        this.token = 15;
                        int i7 = this.f89bp + 1;
                        this.f89bp = i7;
                        this.f90ch = charAt(i7);
                        break;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        int i8 = this.f89bp + 1;
                        this.f89bp = i8;
                        this.f90ch = charAt(i8);
                        break;
                    }
                    if (cCharAt3 == 26) {
                        this.token = 20;
                        break;
                    }
                    if (isWhitespace(cCharAt3)) {
                        int i9 = this.f89bp + 1;
                        this.f89bp = i9;
                        cCharAt3 = charAt(i9);
                    } else {
                        this.f89bp = i2;
                        this.f90ch = c;
                        this.matchStat = -1;
                        return j;
                    }
                }
                this.matchStat = 4;
                if (z) {
                    return -j3;
                }
            } else if (isWhitespace(cCharAt)) {
                this.f89bp = i;
                char cCharAt4 = charAt(i);
                i++;
                cCharAt = cCharAt4;
            } else {
                this.matchStat = -1;
                return j;
            }
        }
        return j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x010c  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scanFieldBoolean(char[] cArr) {
        char cCharAt;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.f89bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i = this.f89bp;
        int length = this.f89bp + cArr.length;
        int i2 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i2);
            i2 = length + 2;
        }
        if (cCharAt2 == 't') {
            int i3 = i2 + 1;
            if (charAt(i2) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i4 = i2 + 2;
            if (charAt(i3) != 'u') {
                this.matchStat = -1;
                return false;
            }
            int i5 = i2 + 3;
            if (charAt(i4) != 'e') {
                this.matchStat = -1;
                return false;
            }
            if (z2) {
                int i6 = i2 + 4;
                if (charAt(i5) != '\"') {
                    this.matchStat = -1;
                    return false;
                }
                i5 = i6;
            }
            this.f89bp = i5;
            cCharAt = charAt(this.f89bp);
        } else {
            if (cCharAt2 == 'f') {
                int i7 = i2 + 1;
                if (charAt(i2) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i8 = i2 + 2;
                if (charAt(i7) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i9 = i2 + 3;
                if (charAt(i8) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i10 = i2 + 4;
                if (charAt(i9) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i11 = i2 + 5;
                    if (charAt(i10) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i10 = i11;
                }
                this.f89bp = i10;
                cCharAt = charAt(this.f89bp);
            } else if (cCharAt2 == '1') {
                if (z2) {
                    int i12 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i12;
                }
                this.f89bp = i2;
                cCharAt = charAt(this.f89bp);
            } else if (cCharAt2 == '0') {
                if (z2) {
                    int i13 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i13;
                }
                this.f89bp = i2;
                cCharAt = charAt(this.f89bp);
            } else {
                this.matchStat = -1;
                return false;
            }
            z = false;
            while (cCharAt != ',') {
                if (cCharAt == '}') {
                    int i14 = this.f89bp + 1;
                    this.f89bp = i14;
                    char cCharAt3 = charAt(i14);
                    while (true) {
                        if (cCharAt3 == ',') {
                            this.token = 16;
                            int i15 = this.f89bp + 1;
                            this.f89bp = i15;
                            this.f90ch = charAt(i15);
                            break;
                        }
                        if (cCharAt3 == ']') {
                            this.token = 15;
                            int i16 = this.f89bp + 1;
                            this.f89bp = i16;
                            this.f90ch = charAt(i16);
                            break;
                        }
                        if (cCharAt3 == '}') {
                            this.token = 13;
                            int i17 = this.f89bp + 1;
                            this.f89bp = i17;
                            this.f90ch = charAt(i17);
                            break;
                        }
                        if (cCharAt3 == 26) {
                            this.token = 20;
                            break;
                        }
                        if (isWhitespace(cCharAt3)) {
                            int i18 = this.f89bp + 1;
                            this.f89bp = i18;
                            cCharAt3 = charAt(i18);
                        } else {
                            this.matchStat = -1;
                            return false;
                        }
                    }
                    this.matchStat = 4;
                    return z;
                }
                if (isWhitespace(cCharAt)) {
                    int i19 = this.f89bp + 1;
                    this.f89bp = i19;
                    cCharAt = charAt(i19);
                } else {
                    this.f89bp = i;
                    charAt(this.f89bp);
                    this.matchStat = -1;
                    return false;
                }
            }
            int i20 = this.f89bp + 1;
            this.f89bp = i20;
            this.f90ch = charAt(i20);
            this.matchStat = 3;
            this.token = 16;
            return z;
        }
        z = true;
        while (cCharAt != ',') {
        }
        int i202 = this.f89bp + 1;
        this.f89bp = i202;
        this.f90ch = charAt(i202);
        this.matchStat = 3;
        this.token = 16;
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        if (r13 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        if (r7 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (r13 == '\"') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0088, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
    
        r13 = charAt(r12);
        r12 = r4 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0090, code lost:
    
        if (r3 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0097, code lost:
    
        if (r13 != r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0099, code lost:
    
        r16.f89bp = r12;
        r16.f90ch = charAt(r16.f89bp);
        r16.matchStat = 3;
        r16.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a8, code lost:
    
        if (r6 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ab, code lost:
    
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b0, code lost:
    
        if (isWhitespace(r13) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b2, code lost:
    
        r13 = charAt(r12);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ba, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        if (r6 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bf, code lost:
    
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c0, code lost:
    
        return r3;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int scanInt(char c) {
        this.matchStat = 0;
        int i = this.f89bp;
        int i2 = this.f89bp;
        int i3 = i2 + 1;
        char cCharAt = charAt(i2);
        while (isWhitespace(cCharAt)) {
            int i4 = i3 + 1;
            char cCharAt2 = charAt(i3);
            i3 = i4;
            cCharAt = cCharAt2;
        }
        boolean z = cCharAt == '\"';
        if (z) {
            int i5 = i3 + 1;
            char cCharAt3 = charAt(i3);
            i3 = i5;
            cCharAt = cCharAt3;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            int i6 = i3 + 1;
            char cCharAt4 = charAt(i3);
            i3 = i6;
            cCharAt = cCharAt4;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            if (cCharAt == 'n') {
                int i7 = i3 + 1;
                if (charAt(i3) == 'u') {
                    int i8 = i3 + 2;
                    if (charAt(i7) == 'l') {
                        int i9 = i3 + 3;
                        if (charAt(i8) == 'l') {
                            this.matchStat = 5;
                            int i10 = i3 + 4;
                            char cCharAt5 = charAt(i9);
                            if (z && cCharAt5 == '\"') {
                                cCharAt5 = charAt(i10);
                                i10 = i3 + 5;
                            }
                            while (cCharAt5 != ',') {
                                if (cCharAt5 == ']') {
                                    this.f89bp = i10;
                                    this.f90ch = charAt(this.f89bp);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0;
                                }
                                if (isWhitespace(cCharAt5)) {
                                    char cCharAt6 = charAt(i10);
                                    i10++;
                                    cCharAt5 = cCharAt6;
                                } else {
                                    this.matchStat = -1;
                                    return 0;
                                }
                            }
                            this.f89bp = i10;
                            this.f90ch = charAt(this.f89bp);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0;
        }
        int i11 = cCharAt - '0';
        while (true) {
            int i12 = i3 + 1;
            char cCharAt7 = charAt(i3);
            if (cCharAt7 < '0' || cCharAt7 > '9') {
                break;
            }
            int i13 = i11 * 10;
            if (i13 < i11) {
                throw new JSONException("parseInt error : " + subString(i, i3));
            }
            i11 = i13 + (cCharAt7 - '0');
            i3 = i12;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public double scanDouble(char c) throws NumberFormatException {
        int i;
        char cCharAt;
        boolean z;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        double d;
        int i5;
        char cCharAt2;
        this.matchStat = 0;
        int i6 = this.f89bp;
        int i7 = i6 + 1;
        char cCharAt3 = charAt(i6);
        boolean z2 = cCharAt3 == '\"';
        if (z2) {
            cCharAt3 = charAt(i7);
            i7 = i6 + 2;
        }
        boolean z3 = cCharAt3 == '-';
        if (z3) {
            cCharAt3 = charAt(i7);
            i7++;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            boolean z4 = z2;
            if (cCharAt3 == 'n') {
                int i8 = i7 + 1;
                if (charAt(i7) == 'u') {
                    int i9 = i7 + 2;
                    if (charAt(i8) == 'l') {
                        int i10 = i7 + 3;
                        if (charAt(i9) == 'l') {
                            this.matchStat = 5;
                            int i11 = i7 + 4;
                            char cCharAt4 = charAt(i10);
                            if (z4 && cCharAt4 == '\"') {
                                cCharAt4 = charAt(i11);
                                i11 = i7 + 5;
                            }
                            while (cCharAt4 != ',') {
                                if (cCharAt4 == ']') {
                                    this.f89bp = i11;
                                    this.f90ch = charAt(this.f89bp);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0.0d;
                                }
                                if (isWhitespace(cCharAt4)) {
                                    int i12 = i11 + 1;
                                    char cCharAt5 = charAt(i11);
                                    i11 = i12;
                                    cCharAt4 = cCharAt5;
                                } else {
                                    this.matchStat = -1;
                                    return 0.0d;
                                }
                            }
                            this.f89bp = i11;
                            this.f90ch = charAt(this.f89bp);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0.0d;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0.0d;
        }
        long j3 = cCharAt3 - '0';
        while (true) {
            i = i7 + 1;
            cCharAt = charAt(i7);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i7 = i;
            j3 = (j3 * 10) + (cCharAt - '0');
        }
        if (cCharAt == '.') {
            int i13 = i7 + 2;
            char cCharAt6 = charAt(i);
            if (cCharAt6 < '0' || cCharAt6 > '9') {
                this.matchStat = -1;
                return 0.0d;
            }
            long j4 = (j3 * 10) + (cCharAt6 - '0');
            long j5 = 10;
            while (true) {
                i5 = i13 + 1;
                cCharAt2 = charAt(i13);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                long j6 = (j4 * 10) + (cCharAt2 - '0');
                j5 *= 10;
                i13 = i5;
                j4 = j6;
            }
            z = z2;
            j = j4;
            j2 = j5;
            i = i5;
            cCharAt = cCharAt2;
        } else {
            z = z2;
            j = j3;
            j2 = 1;
        }
        boolean z5 = cCharAt == 'e' || cCharAt == 'E';
        if (z5) {
            int i14 = i + 1;
            char cCharAt7 = charAt(i);
            if (cCharAt7 == '+' || cCharAt7 == '-') {
                i += 2;
                cCharAt = charAt(i14);
            } else {
                i = i14;
                cCharAt = cCharAt7;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                char cCharAt8 = charAt(i);
                i++;
                cCharAt = cCharAt8;
            }
        }
        if (!z) {
            i2 = this.f89bp;
            int i15 = i;
            i3 = (i - i2) - 1;
            i4 = i15;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0.0d;
            }
            int i16 = i + 1;
            char cCharAt9 = charAt(i);
            i2 = this.f89bp + 1;
            i3 = (i16 - i2) - 2;
            i4 = i16;
            cCharAt = cCharAt9;
        }
        if (z5 || i3 >= 18) {
            d = Double.parseDouble(subString(i2, i3));
        } else {
            d = j / j2;
            if (z3) {
                d = -d;
            }
        }
        if (cCharAt == c) {
            this.f89bp = i4;
            this.f90ch = charAt(this.f89bp);
            this.matchStat = 3;
            this.token = 16;
            return d;
        }
        this.matchStat = -1;
        return d;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.f89bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(i3);
            i3 = i2 + 2;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(i3);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j = (j * 10) + (cCharAt - '0');
                i3 = i;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0L;
            }
            if (z) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                }
                cCharAt = charAt(i);
                i = i3 + 2;
            }
            if (j < 0 && (j != Long.MIN_VALUE || !z2)) {
                this.matchStat = -1;
                return 0L;
            }
            while (cCharAt != c) {
                if (isWhitespace(cCharAt)) {
                    cCharAt = charAt(i);
                    i++;
                } else {
                    this.matchStat = -1;
                    return j;
                }
            }
            this.f89bp = i;
            this.f90ch = charAt(this.f89bp);
            this.matchStat = 3;
            this.token = 16;
            return z2 ? -j : j;
        }
        if (cCharAt2 == 'n') {
            int i4 = i3 + 1;
            if (charAt(i3) == 'u') {
                int i5 = i3 + 2;
                if (charAt(i4) == 'l') {
                    int i6 = i3 + 3;
                    if (charAt(i5) == 'l') {
                        this.matchStat = 5;
                        int i7 = i3 + 4;
                        char cCharAt3 = charAt(i6);
                        if (z && cCharAt3 == '\"') {
                            cCharAt3 = charAt(i7);
                            i7 = i3 + 5;
                        }
                        while (cCharAt3 != ',') {
                            if (cCharAt3 == ']') {
                                this.f89bp = i7;
                                this.f90ch = charAt(this.f89bp);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0L;
                            }
                            if (isWhitespace(cCharAt3)) {
                                char cCharAt4 = charAt(i7);
                                i7++;
                                cCharAt3 = cCharAt4;
                            } else {
                                this.matchStat = -1;
                                return 0L;
                            }
                        }
                        this.f89bp = i7;
                        this.f90ch = charAt(this.f89bp);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0L;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date scanDate(char c) {
        long j;
        char cCharAt;
        Date date;
        boolean z = false;
        this.matchStat = 0;
        int i = this.f89bp;
        char c2 = this.f90ch;
        int i2 = this.f89bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        if (cCharAt2 != '\"') {
            if (cCharAt2 != '-' && (cCharAt2 < '0' || cCharAt2 > '9')) {
                if (cCharAt2 == 'n') {
                    int i4 = i2 + 2;
                    if (charAt(i3) == 'u') {
                        int i5 = i2 + 3;
                        if (charAt(i4) == 'l') {
                            int i6 = i2 + 4;
                            if (charAt(i5) == 'l') {
                                cCharAt = charAt(i6);
                                this.f89bp = i6;
                                date = null;
                            }
                        }
                    }
                }
                this.f89bp = i;
                this.f90ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (cCharAt2 == '-') {
                cCharAt2 = charAt(i3);
                i3 = i2 + 2;
                z = true;
            }
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                j = 0;
            } else {
                j = cCharAt2 - '0';
                while (true) {
                    int i7 = i3 + 1;
                    cCharAt2 = charAt(i3);
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    j = (j * 10) + (cCharAt2 - '0');
                    i3 = i7;
                }
                if (cCharAt2 == ',' || cCharAt2 == ']') {
                    this.f89bp = i3;
                }
            }
            cCharAt = cCharAt2;
            if (j < 0) {
                this.f89bp = i;
                this.f90ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
            if (cCharAt != ',') {
                int i8 = this.f89bp + 1;
                this.f89bp = i8;
                this.f90ch = charAt(i8);
                this.matchStat = 3;
                return date;
            }
            int i9 = this.f89bp + 1;
            this.f89bp = i9;
            char cCharAt3 = charAt(i9);
            if (cCharAt3 == ',') {
                this.token = 16;
                int i10 = this.f89bp + 1;
                this.f89bp = i10;
                this.f90ch = charAt(i10);
            } else if (cCharAt3 == ']') {
                this.token = 15;
                int i11 = this.f89bp + 1;
                this.f89bp = i11;
                this.f90ch = charAt(i11);
            } else if (cCharAt3 == '}') {
                this.token = 13;
                int i12 = this.f89bp + 1;
                this.f89bp = i12;
                this.f90ch = charAt(i12);
            } else if (cCharAt3 == 26) {
                this.f90ch = JSONLexer.EOI;
                this.token = 20;
            } else {
                this.f89bp = i;
                this.f90ch = c2;
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        }
        int iIndexOf = indexOf('\"', i3);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        this.f89bp = i3;
        if (scanISO8601DateIfMatch(false, iIndexOf - i3)) {
            date = this.calendar.getTime();
            cCharAt = charAt(iIndexOf + 1);
            this.f89bp = i;
            while (cCharAt != ',' && cCharAt != ']') {
                if (isWhitespace(cCharAt)) {
                    cCharAt = charAt(iIndexOf + 2);
                    iIndexOf++;
                } else {
                    this.f89bp = i;
                    this.f90ch = c2;
                    this.matchStat = -1;
                    return null;
                }
            }
            this.f89bp = iIndexOf + 1;
            this.f90ch = cCharAt;
        } else {
            this.f89bp = i;
            this.f90ch = c2;
            this.matchStat = -1;
            return null;
        }
        if (cCharAt != ',') {
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    protected final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < this.f89bp) {
            if (this.text.charAt(i) == '\n') {
                i2++;
                i3 = 1;
            }
            i++;
            i3++;
        }
        sb.append("pos ");
        sb.append(this.f89bp);
        sb.append(", line ");
        sb.append(i2);
        sb.append(", column ");
        sb.append(i3);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        int i2;
        char cCharAt;
        int i3 = this.f89bp;
        char c = this.f90ch;
        while (isWhitespace(this.f90ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.f89bp + cArr.length;
            int i4 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i4);
                i4++;
            }
            if (cCharAt2 == ':') {
                i2 = i4 + 1;
                cCharAt = this.text.charAt(i4);
                while (isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i2);
                    i2++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.f89bp + 1;
            cCharAt = this.f90ch;
        }
        if (cCharAt == '[') {
            this.f89bp = i2;
            this.f90ch = this.text.charAt(this.f89bp);
            String[] strArr = i >= 0 ? new String[i] : new String[4];
            int i5 = 0;
            while (true) {
                if (isWhitespace(this.f90ch)) {
                    next();
                } else {
                    if (this.f90ch != '\"') {
                        this.f89bp = i3;
                        this.f90ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, '\"');
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = strScanSymbol;
                    while (isWhitespace(this.f90ch)) {
                        next();
                    }
                    if (this.f90ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (isWhitespace(this.f90ch)) {
                            next();
                        }
                        if (this.f90ch == ']') {
                            next();
                            return strArr;
                        }
                        this.f89bp = i3;
                        this.f90ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.f89bp + 1)) {
                this.f89bp += 4;
                this.f90ch = this.text.charAt(this.f89bp);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (isWhitespace(this.f90ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.f89bp + cArr.length;
        int i = length + 1;
        char cCharAt = this.text.charAt(length);
        while (isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i);
            i++;
        }
        if (cCharAt == ':') {
            this.f89bp = i;
            this.f90ch = charAt(this.f89bp);
            return true;
        }
        this.matchStat = -2;
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i = this.f89bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.f90ch = cCharAt;
                    this.f89bp = i;
                    throw new JSONException("illegal str, " + info());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '{') {
                if (cCharAt == '}' && !z2 && i2 - 1 == -1) {
                    this.f89bp = i + 1;
                    int i3 = this.f89bp;
                    int length = this.text.length();
                    char cCharAt2 = JSONLexer.EOI;
                    if (i3 == length) {
                        this.f90ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    this.f90ch = this.text.charAt(this.f89bp);
                    if (this.f90ch == ',') {
                        this.token = 16;
                        int i4 = this.f89bp + 1;
                        this.f89bp = i4;
                        if (i4 < this.text.length()) {
                            cCharAt2 = this.text.charAt(i4);
                        }
                        this.f90ch = cCharAt2;
                        return;
                    }
                    if (this.f90ch == '}') {
                        this.token = 13;
                        next();
                        return;
                    } else if (this.f90ch == ']') {
                        this.token = 15;
                        next();
                        return;
                    } else {
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        for (int i5 = 0; i5 < this.f89bp; i5++) {
            if (i5 < this.text.length() && this.text.charAt(i5) == ' ') {
                i++;
            }
        }
        if (i != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    public final void skipArray(boolean z) {
        int i = this.f89bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.f90ch = cCharAt;
                    this.f89bp = i;
                    throw new JSONException("illegal str, " + info());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '[') {
                char cCharAt2 = JSONLexer.EOI;
                if (cCharAt == '{' && z) {
                    int i3 = this.f89bp + 1;
                    this.f89bp = i3;
                    if (i3 < this.text.length()) {
                        cCharAt2 = this.text.charAt(i3);
                    }
                    this.f90ch = cCharAt2;
                    skipObject(z);
                } else if (cCharAt == ']' && !z2 && i2 - 1 == -1) {
                    this.f89bp = i + 1;
                    if (this.f89bp == this.text.length()) {
                        this.f90ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    } else {
                        this.f90ch = this.text.charAt(this.f89bp);
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        if (i != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    public final void skipString() {
        if (this.f90ch == '\"') {
            int i = this.f89bp;
            while (true) {
                i++;
                if (i < this.text.length()) {
                    char cCharAt = this.text.charAt(i);
                    if (cCharAt == '\\') {
                        if (i < this.len - 1) {
                            i++;
                        }
                    } else if (cCharAt == '\"') {
                        String str = this.text;
                        int i2 = i + 1;
                        this.f89bp = i2;
                        this.f90ch = str.charAt(i2);
                        return;
                    }
                } else {
                    throw new JSONException("unclosed str");
                }
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("index must > 0, but " + i);
        }
        if (this.token == 20) {
            return false;
        }
        if (this.token != 14) {
            throw new UnsupportedOperationException();
        }
        for (int i2 = 0; i2 < i; i2++) {
            skipWhitespace();
            if (this.f90ch == '\"' || this.f90ch == '\'') {
                skipString();
                if (this.f90ch == ',') {
                    next();
                } else {
                    if (this.f90ch == ']') {
                        next();
                        nextToken(16);
                        return false;
                    }
                    throw new JSONException("illegal json.");
                }
            } else {
                if (this.f90ch == '{') {
                    next();
                    this.token = 12;
                    skipObject(false);
                } else if (this.f90ch == '[') {
                    next();
                    this.token = 14;
                    skipArray(false);
                } else {
                    for (int i3 = this.f89bp + 1; i3 < this.text.length(); i3++) {
                        char cCharAt = this.text.charAt(i3);
                        if (cCharAt == ',') {
                            this.f89bp = i3 + 1;
                            this.f90ch = charAt(this.f89bp);
                        } else {
                            if (cCharAt == ']') {
                                this.f89bp = i3 + 1;
                                this.f90ch = charAt(this.f89bp);
                                nextToken();
                                return false;
                            }
                        }
                    }
                    throw new JSONException("illegal json.");
                }
                if (this.token != 16) {
                    if (this.token == 15) {
                        return false;
                    }
                    throw new UnsupportedOperationException();
                }
            }
        }
        nextToken();
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z) {
        int i = -1;
        if (this.token == 20) {
            return -1;
        }
        if (this.token != 13) {
            int i2 = 15;
            if (this.token != 15) {
                int i3 = 16;
                if (this.token != 12 && this.token != 16) {
                    throw new UnsupportedOperationException(JSONToken.name(this.token));
                }
                while (this.f90ch != '}') {
                    if (this.f90ch == 26) {
                        return i;
                    }
                    if (this.f90ch != '\"') {
                        skipWhitespace();
                    }
                    if (this.f90ch == '\"') {
                        int i4 = this.f89bp + 1;
                        long j2 = TypeUtils.fnv1a_64_magic_hashcode;
                        while (true) {
                            if (i4 >= this.text.length()) {
                                break;
                            }
                            char cCharAt = this.text.charAt(i4);
                            if (cCharAt == '\\') {
                                i4++;
                                if (i4 == this.text.length()) {
                                    throw new JSONException("unclosed str, " + info());
                                }
                                cCharAt = this.text.charAt(i4);
                            }
                            if (cCharAt == '\"') {
                                this.f89bp = i4 + 1;
                                this.f90ch = this.f89bp >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.f89bp);
                            } else {
                                j2 = (j2 ^ cCharAt) * TypeUtils.fnv1a_64_magic_prime;
                                i4++;
                            }
                        }
                        if (j2 == j) {
                            if (this.f90ch != ':') {
                                skipWhitespace();
                            }
                            if (this.f90ch != ':') {
                                return 3;
                            }
                            int i5 = this.f89bp + 1;
                            this.f89bp = i5;
                            this.f90ch = i5 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i5);
                            if (this.f90ch == ',') {
                                int i6 = this.f89bp + 1;
                                this.f89bp = i6;
                                this.f90ch = i6 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i6);
                                this.token = i3;
                                return 3;
                            }
                            if (this.f90ch == ']') {
                                int i7 = this.f89bp + 1;
                                this.f89bp = i7;
                                this.f90ch = i7 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i7);
                                this.token = i2;
                                return 3;
                            }
                            if (this.f90ch == '}') {
                                int i8 = this.f89bp + 1;
                                this.f89bp = i8;
                                this.f90ch = i8 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i8);
                                this.token = 13;
                                return 3;
                            }
                            if (this.f90ch >= '0' && this.f90ch <= '9') {
                                this.f92sp = 0;
                                this.pos = this.f89bp;
                                scanNumber();
                                return 3;
                            }
                            nextToken(2);
                            return 3;
                        }
                        if (this.f90ch != ':') {
                            skipWhitespace();
                        }
                        if (this.f90ch == ':') {
                            int i9 = this.f89bp + 1;
                            this.f89bp = i9;
                            this.f90ch = i9 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i9);
                            if (this.f90ch != '\"' && this.f90ch != '\'' && this.f90ch != '{' && this.f90ch != '[' && this.f90ch != '0' && this.f90ch != '1' && this.f90ch != '2' && this.f90ch != '3' && this.f90ch != '4' && this.f90ch != '5' && this.f90ch != '6' && this.f90ch != '7' && this.f90ch != '8' && this.f90ch != '9' && this.f90ch != '+' && this.f90ch != '-') {
                                skipWhitespace();
                            }
                            if (this.f90ch == '-' || this.f90ch == '+' || (this.f90ch >= '0' && this.f90ch <= '9')) {
                                next();
                                while (this.f90ch >= '0' && this.f90ch <= '9') {
                                    next();
                                }
                                if (this.f90ch == '.') {
                                    next();
                                    while (this.f90ch >= '0' && this.f90ch <= '9') {
                                        next();
                                    }
                                }
                                if (this.f90ch == 'E' || this.f90ch == 'e') {
                                    next();
                                    if (this.f90ch == '-' || this.f90ch == '+') {
                                        next();
                                    }
                                    while (this.f90ch >= '0' && this.f90ch <= '9') {
                                        next();
                                    }
                                }
                                if (this.f90ch != ',') {
                                    skipWhitespace();
                                }
                                if (this.f90ch == ',') {
                                    next();
                                }
                            } else if (this.f90ch == '\"') {
                                skipString();
                                if (this.f90ch != ',' && this.f90ch != '}') {
                                    skipWhitespace();
                                }
                                if (this.f90ch == ',') {
                                    next();
                                }
                            } else if (this.f90ch == 't') {
                                next();
                                if (this.f90ch == 'r') {
                                    next();
                                    if (this.f90ch == 'u') {
                                        next();
                                        if (this.f90ch == 'e') {
                                            next();
                                        }
                                    }
                                }
                                if (this.f90ch != ',' && this.f90ch != '}') {
                                    skipWhitespace();
                                }
                                if (this.f90ch == ',') {
                                    next();
                                }
                            } else if (this.f90ch == 'n') {
                                next();
                                if (this.f90ch == 'u') {
                                    next();
                                    if (this.f90ch == 'l') {
                                        next();
                                        if (this.f90ch == 'l') {
                                            next();
                                        }
                                    }
                                }
                                if (this.f90ch != ',' && this.f90ch != '}') {
                                    skipWhitespace();
                                }
                                if (this.f90ch == ',') {
                                    next();
                                }
                            } else if (this.f90ch == 'f') {
                                next();
                                if (this.f90ch == 'a') {
                                    next();
                                    if (this.f90ch == 'l') {
                                        next();
                                        if (this.f90ch == 's') {
                                            next();
                                            if (this.f90ch == 'e') {
                                                next();
                                            }
                                        }
                                    }
                                }
                                if (this.f90ch != ',' && this.f90ch != '}') {
                                    skipWhitespace();
                                }
                                if (this.f90ch == ',') {
                                    next();
                                }
                            } else if (this.f90ch == '{') {
                                int i10 = this.f89bp + 1;
                                this.f89bp = i10;
                                this.f90ch = i10 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i10);
                                if (z) {
                                    this.token = 12;
                                    return 1;
                                }
                                skipObject(false);
                                if (this.token == 13) {
                                    return -1;
                                }
                            } else if (this.f90ch == '[') {
                                next();
                                if (z) {
                                    this.token = 14;
                                    return 2;
                                }
                                skipArray(false);
                                if (this.token == 13) {
                                    return -1;
                                }
                            } else {
                                throw new UnsupportedOperationException();
                            }
                            i = -1;
                            i2 = 15;
                            i3 = 16;
                        } else {
                            throw new JSONException("illegal json, " + info());
                        }
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
                next();
                nextToken();
                return i;
            }
        }
        nextToken();
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0198, code lost:
    
        if (r14.f90ch == '{') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x019c, code lost:
    
        if (r14.f90ch == '[') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a0, code lost:
    
        if (r14.f90ch == '0') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a6, code lost:
    
        if (r14.f90ch == '1') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ac, code lost:
    
        if (r14.f90ch == '2') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01b2, code lost:
    
        if (r14.f90ch == '3') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b8, code lost:
    
        if (r14.f90ch == '4') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01be, code lost:
    
        if (r14.f90ch == '5') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c4, code lost:
    
        if (r14.f90ch == '6') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01ca, code lost:
    
        if (r14.f90ch == '7') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01d0, code lost:
    
        if (r14.f90ch == '8') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01d4, code lost:
    
        if (r14.f90ch == '9') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d8, code lost:
    
        if (r14.f90ch == '+') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01dc, code lost:
    
        if (r14.f90ch == '-') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01de, code lost:
    
        skipWhitespace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01e3, code lost:
    
        if (r14.f90ch == '-') goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01e7, code lost:
    
        if (r14.f90ch == '+') goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01eb, code lost:
    
        if (r14.f90ch < '0') goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01ef, code lost:
    
        if (r14.f90ch > '9') goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01f4, code lost:
    
        if (r14.f90ch != '\"') goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01f6, code lost:
    
        skipString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01fb, code lost:
    
        if (r14.f90ch == ',') goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01ff, code lost:
    
        if (r14.f90ch == '}') goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0201, code lost:
    
        skipWhitespace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0206, code lost:
    
        if (r14.f90ch != ',') goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0208, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x020f, code lost:
    
        if (r14.f90ch != '{') goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0211, code lost:
    
        r1 = r14.f89bp + 1;
        r14.f89bp = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x021d, code lost:
    
        if (r1 < r14.text.length()) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0220, code lost:
    
        r4 = r14.text.charAt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0226, code lost:
    
        r14.f90ch = r4;
        skipObject(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x022f, code lost:
    
        if (r14.f90ch != '[') goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0231, code lost:
    
        next();
        skipArray(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x023e, code lost:
    
        throw new java.lang.UnsupportedOperationException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x023f, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0244, code lost:
    
        if (r14.f90ch < '0') goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0248, code lost:
    
        if (r14.f90ch > '9') goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x024a, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0252, code lost:
    
        if (r14.f90ch != '.') goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0254, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0259, code lost:
    
        if (r14.f90ch < '0') goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x025d, code lost:
    
        if (r14.f90ch > '9') goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x025f, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0267, code lost:
    
        if (r14.f90ch == 'E') goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x026d, code lost:
    
        if (r14.f90ch != 'e') goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x026f, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0274, code lost:
    
        if (r14.f90ch == '-') goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0278, code lost:
    
        if (r14.f90ch != '+') goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x027a, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x027f, code lost:
    
        if (r14.f90ch < '0') goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0283, code lost:
    
        if (r14.f90ch > '9') goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0285, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x028b, code lost:
    
        if (r14.f90ch == ',') goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x028d, code lost:
    
        skipWhitespace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0292, code lost:
    
        if (r14.f90ch != ',') goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0294, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02b0, code lost:
    
        throw new com.alibaba.fastjson.JSONException("illegal json, " + info());
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ab, code lost:
    
        if (r8 >= r15.length) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b1, code lost:
    
        if (r6 != r15[r8]) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b7, code lost:
    
        r8 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c0, code lost:
    
        if (r8 == (-1)) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        if (r14.f90ch == ':') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c6, code lost:
    
        skipWhitespace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cb, code lost:
    
        if (r14.f90ch != ':') goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cd, code lost:
    
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d9, code lost:
    
        if (r15 < r14.text.length()) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00db, code lost:
    
        r15 = com.alibaba.fastjson.parser.JSONLexer.EOI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00de, code lost:
    
        r15 = r14.text.charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e4, code lost:
    
        r14.f90ch = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e8, code lost:
    
        if (r14.f90ch != ',') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ea, code lost:
    
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f6, code lost:
    
        if (r15 < r14.text.length()) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f9, code lost:
    
        r4 = r14.text.charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ff, code lost:
    
        r14.f90ch = r4;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0108, code lost:
    
        if (r14.f90ch != ']') goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010a, code lost:
    
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0116, code lost:
    
        if (r15 < r14.text.length()) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0119, code lost:
    
        r4 = r14.text.charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x011f, code lost:
    
        r14.f90ch = r4;
        r14.token = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0128, code lost:
    
        if (r14.f90ch != '}') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x012a, code lost:
    
        r15 = r14.f89bp + 1;
        r14.f89bp = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0136, code lost:
    
        if (r15 < r14.text.length()) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0139, code lost:
    
        r4 = r14.text.charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x013f, code lost:
    
        r14.f90ch = r4;
        r14.token = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0148, code lost:
    
        if (r14.f90ch < '0') goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014c, code lost:
    
        if (r14.f90ch > '9') goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014e, code lost:
    
        r14.f92sp = 0;
        r14.pos = r14.f89bp;
        scanNumber();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0158, code lost:
    
        nextToken(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x015c, code lost:
    
        r14.matchStat = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015f, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0162, code lost:
    
        if (r14.f90ch == ':') goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0164, code lost:
    
        skipWhitespace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0169, code lost:
    
        if (r14.f90ch != ':') goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x016b, code lost:
    
        r3 = r14.f89bp + 1;
        r14.f89bp = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0177, code lost:
    
        if (r3 < r14.text.length()) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0179, code lost:
    
        r3 = com.alibaba.fastjson.parser.JSONLexer.EOI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x017c, code lost:
    
        r3 = r14.text.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0182, code lost:
    
        r14.f90ch = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018e, code lost:
    
        if (r14.f90ch == '\"') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0194, code lost:
    
        if (r14.f90ch == '\'') goto L129;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int seekObjectToField(long[] jArr) {
        if (this.token != 12 && this.token != 16) {
            throw new UnsupportedOperationException();
        }
        while (this.f90ch != '}') {
            char c = this.f90ch;
            char cCharAt = JSONLexer.EOI;
            if (c == 26) {
                this.matchStat = -1;
                return -1;
            }
            if (this.f90ch != '\"') {
                skipWhitespace();
            }
            if (this.f90ch == '\"') {
                int i = this.f89bp + 1;
                long j = TypeUtils.fnv1a_64_magic_hashcode;
                while (true) {
                    if (i >= this.text.length()) {
                        break;
                    }
                    char cCharAt2 = this.text.charAt(i);
                    if (cCharAt2 == '\\') {
                        i++;
                        if (i == this.text.length()) {
                            throw new JSONException("unclosed str, " + info());
                        }
                        cCharAt2 = this.text.charAt(i);
                    }
                    if (cCharAt2 == '\"') {
                        this.f89bp = i + 1;
                        this.f90ch = this.f89bp >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.f89bp);
                    } else {
                        j = (j ^ cCharAt2) * TypeUtils.fnv1a_64_magic_prime;
                        i++;
                    }
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        next();
        nextToken();
        this.matchStat = -1;
        return -1;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int iIndexOf;
        if (!this.text.startsWith("\"@type\":\"", this.f89bp) || (iIndexOf = this.text.indexOf(34, this.f89bp + 9)) == -1) {
            return null;
        }
        this.f89bp += 9;
        int iCharAt = 0;
        for (int i = this.f89bp; i < iIndexOf; i++) {
            iCharAt = (iCharAt * 31) + this.text.charAt(i);
        }
        String strAddSymbol = addSymbol(this.f89bp, iIndexOf - this.f89bp, iCharAt, symbolTable);
        char cCharAt = this.text.charAt(iIndexOf + 1);
        if (cCharAt != ',' && cCharAt != ']') {
            return null;
        }
        this.f89bp = iIndexOf + 2;
        this.f90ch = this.text.charAt(this.f89bp);
        return strAddSymbol;
    }
}
