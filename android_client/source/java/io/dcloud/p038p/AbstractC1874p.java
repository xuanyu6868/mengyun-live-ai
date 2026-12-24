package io.dcloud.p038p;

import android.os.Build;
import android.os.Process;
import android.util.Base64;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import io.dcloud.common.util.AESUtil;
import io.dcloud.common.util.StringUtil;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.p */
/* loaded from: classes2.dex */
abstract class AbstractC1874p {

    /* renamed from: a */
    static final AtomicBoolean f2257a = new AtomicBoolean(false);

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.p$a */
    public static class a {

        /* renamed from: a */
        private final byte[] f2258a;

        /* renamed from: b */
        private final byte[] f2259b;

        /* renamed from: c */
        private final byte[] f2260c;

        public a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            byte[] bArr4 = new byte[bArr.length];
            this.f2258a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
            byte[] bArr5 = new byte[bArr2.length];
            this.f2259b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
            byte[] bArr6 = new byte[bArr3.length];
            this.f2260c = bArr6;
            System.arraycopy(bArr3, 0, bArr6, 0, bArr3.length);
        }

        /* renamed from: a */
        public byte[] m2568a() {
            return this.f2258a;
        }

        /* renamed from: b */
        public byte[] m2569b() {
            return this.f2259b;
        }

        /* renamed from: c */
        public byte[] m2570c() {
            return this.f2260c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return Arrays.equals(this.f2258a, aVar.f2258a) && Arrays.equals(this.f2259b, aVar.f2259b) && Arrays.equals(this.f2260c, aVar.f2260c);
        }

        public int hashCode() {
            return ((((Arrays.hashCode(this.f2258a) + 31) * 31) + Arrays.hashCode(this.f2259b)) * 31) + Arrays.hashCode(this.f2260c);
        }

        public String toString() {
            String strEncodeToString = Base64.encodeToString(this.f2259b, 2);
            String strEncodeToString2 = Base64.encodeToString(this.f2258a, 2);
            return StringUtil.format(strEncodeToString + ":" + Base64.encodeToString(this.f2260c, 2) + ":" + strEncodeToString2, new Object[0]);
        }

        /* renamed from: a */
        public static byte[] m2567a(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
            return bArr3;
        }

        public a(String str) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 3) {
                this.f2259b = Base64.decode(strArrSplit[0], 2);
                this.f2260c = Base64.decode(strArrSplit[1], 2);
                this.f2258a = Base64.decode(strArrSplit[2], 2);
                return;
            }
            throw new IllegalArgumentException("Cannot parse iv:ciphertext:mac");
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.p$b */
    public static final class b {

        /* renamed from: a */
        private static final byte[] f2261a = m2574d();

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.p$b$a */
        public static class a extends SecureRandomSpi {
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.p$b$b, reason: collision with other inner class name */
        private static class C2708b extends Provider {
            public C2708b() {
                super("LinuxPRNG", 1.0d, "A Linux-specific random number provider that uses /dev/urandom");
                put("SecureRandom.SHA1PRNG", a.class.getName());
                put("SecureRandom.SHA1PRNG ImplementedIn", "Software");
            }
        }

        /* renamed from: a */
        public static void m2571a() {
            m2572b();
            m2576f();
        }

        /* renamed from: b */
        private static void m2572b() {
        }

        /* renamed from: c */
        private static byte[] m2573c() throws IOException {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeLong(System.currentTimeMillis());
                dataOutputStream.writeLong(System.nanoTime());
                dataOutputStream.writeInt(Process.myPid());
                dataOutputStream.writeInt(Process.myUid());
                dataOutputStream.write(f2261a);
                dataOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                throw new SecurityException("Failed to generate seed", e);
            }
        }

        /* renamed from: d */
        private static byte[] m2574d() {
            StringBuilder sb = new StringBuilder();
            String str = Build.FINGERPRINT;
            if (str != null) {
                sb.append(str);
            }
            String strM2575e = m2575e();
            if (strM2575e != null) {
                sb.append(strM2575e);
            }
            try {
                return sb.toString().getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                throw new RuntimeException("UTF-8 encoding not supported");
            }
        }

        /* renamed from: e */
        private static String m2575e() {
            return null;
        }

        /* renamed from: f */
        private static void m2576f() {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.p$c */
    public static class c {

        /* renamed from: a */
        private Key f2262a;

        /* renamed from: b */
        private Key f2263b;

        public c(Key key, Key key2) {
            m2578a(key);
            m2580b(key2);
        }

        /* renamed from: a */
        public Key m2577a() {
            return this.f2262a;
        }

        /* renamed from: b */
        public Key m2579b() {
            return this.f2263b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f2263b.equals(cVar.f2263b) && this.f2262a.equals(cVar.f2262a);
        }

        public int hashCode() {
            return ((this.f2262a.hashCode() + 31) * 31) + this.f2263b.hashCode();
        }

        public String toString() {
            return Base64.encodeToString(m2577a().getEncoded(), 2) + ":" + Base64.encodeToString(m2579b().getEncoded(), 2);
        }

        /* renamed from: a */
        public void m2578a(Key key) {
            this.f2262a = key;
        }

        /* renamed from: b */
        public void m2580b(Key key) {
            this.f2263b = key;
        }
    }

    /* renamed from: a */
    public static c m2554a(String str) throws InvalidKeyException {
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Cannot parse aesKey:hmacKey");
        }
        byte[] bArrDecode = Base64.decode(strArrSplit[0], 2);
        if (bArrDecode.length != 16) {
            throw new InvalidKeyException("Base64 decoded key is not 128 bytes");
        }
        byte[] bArrDecode2 = Base64.decode(strArrSplit[1], 2);
        if (bArrDecode2.length == 32) {
            return new c(new SecretKeySpec(bArrDecode, 0, bArrDecode.length, "AES"), new SecretKeySpec(bArrDecode2, m2566d()));
        }
        throw new InvalidKeyException("Base64 decoded key is not 256 bytes");
    }

    /* renamed from: b */
    public static byte[] m2564b() {
        return m2559a(16);
    }

    /* renamed from: c */
    public static c m2565c() throws NoSuchAlgorithmException {
        m2557a();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        return new c(keyGenerator.generateKey(), new SecretKeySpec(m2559a(32), m2566d()));
    }

    /* renamed from: d */
    private static String m2566d() {
        return io.dcloud.common.util.Base64.decodeString("##U1d4Z1lsSkpRRE0wTnc9PSo2YTNkODhmYS00YmEwLTQ3OWYtOTQyMi1lNWFhYmUxNTg5N2I2NQ==", true, 1);
    }

    /* renamed from: b */
    public static String m2563b(a aVar, c cVar) {
        return m2556a(aVar, cVar, "UTF-8");
    }

    /* renamed from: a */
    public static c m2555a(String str, byte[] bArr, int i) {
        m2557a();
        byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(str.toCharArray(), bArr, i, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT)).getEncoded();
        return new c(new SecretKeySpec(m2561a(encoded, 0, 16), "AES"), new SecretKeySpec(m2561a(encoded, 16, 48), m2566d()));
    }

    /* renamed from: a */
    private static byte[] m2559a(int i) {
        m2557a();
        byte[] bArr = new byte[i];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: a */
    public static a m2551a(String str, c cVar) {
        return m2552a(str, cVar, "UTF-8");
    }

    /* renamed from: a */
    public static a m2552a(String str, c cVar, String str2) {
        return m2553a(str.getBytes(str2), cVar);
    }

    /* renamed from: a */
    public static a m2553a(byte[] bArr, c cVar) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrM2564b = m2564b();
        Cipher cipher = Cipher.getInstance(AESUtil.getDefaultTransformation());
        cipher.init(1, cVar.m2577a(), new IvParameterSpec(bArrM2564b));
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        return new a(bArrDoFinal, iv, m2562a(a.m2567a(iv, bArrDoFinal), cVar.m2579b()));
    }

    /* renamed from: a */
    private static void m2557a() {
        AtomicBoolean atomicBoolean = f2257a;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (b.class) {
            if (!atomicBoolean.get()) {
                b.m2571a();
                atomicBoolean.set(true);
            }
        }
    }

    /* renamed from: a */
    public static String m2556a(a aVar, c cVar, String str) {
        return new String(m2560a(aVar, cVar), str);
    }

    /* renamed from: a */
    public static byte[] m2560a(a aVar, c cVar) throws GeneralSecurityException {
        if (m2558a(m2562a(a.m2567a(aVar.m2569b(), aVar.m2568a()), cVar.m2579b()), aVar.m2570c())) {
            Cipher cipher = Cipher.getInstance(AESUtil.getDefaultTransformation());
            cipher.init(2, cVar.m2577a(), new IvParameterSpec(aVar.m2569b()));
            return cipher.doFinal(aVar.m2568a());
        }
        throw new GeneralSecurityException("MAC stored in civ does not match computed MAC.");
    }

    /* renamed from: a */
    public static byte[] m2562a(byte[] bArr, Key key) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(m2566d());
        mac.init(key);
        return mac.doFinal(bArr);
    }

    /* renamed from: a */
    public static boolean m2558a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            i |= bArr[i2] ^ bArr2[i2];
        }
        return i == 0;
    }

    /* renamed from: a */
    private static byte[] m2561a(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return bArr2;
    }
}
