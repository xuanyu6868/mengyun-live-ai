package io.dcloud.feature.weex.config;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.weex.WXSDKInstance;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URI;
import java.util.HashSet;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes2.dex */
public class MimeInfoParser {
    HashSet<String> registerFileTypeSet = new HashSet<>();
    HashSet<String> registerFileFormatSet = new HashSet<>();
    HashSet<String> registerEncodeFormatSet = new HashSet<>();
    final String DATA_FLAG = "data:";
    final String FILE_TYPE_FLAG = "/";
    final String FILE_FORMAT_FLAG = ";";
    final String ENCODE_FORMAT_FLAG = ",";

    /* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
    public static class MimeInfo {
        private String dataContent;
        private String encodeFormat;
        private String fileFormat;
        private String fileType;

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isValid(MimeInfoParser mimeInfoParser) {
            return (TextUtils.isEmpty(this.fileType) || TextUtils.isEmpty(this.fileFormat) || TextUtils.isEmpty(this.encodeFormat) || TextUtils.isEmpty(this.dataContent) || !mimeInfoParser.registerFileTypeSet.contains(this.fileType) || !mimeInfoParser.registerFileFormatSet.contains(this.fileFormat) || !mimeInfoParser.registerEncodeFormatSet.contains(this.encodeFormat)) ? false : true;
        }

        public InputStream getDataBytes(WXSDKInstance wXSDKInstance) {
            if ("base64".equals(this.encodeFormat)) {
                return new ByteArrayInputStream(Base64.decode(this.dataContent, 2));
            }
            if ("text".equals(this.encodeFormat)) {
                return new ByteArrayInputStream(this.dataContent.getBytes());
            }
            if ("filepath".equals(this.encodeFormat) && wXSDKInstance != null) {
                try {
                    return new FileInputStream(new File(new URI(wXSDKInstance.getURIAdapter().rewrite(wXSDKInstance, "file", Uri.parse(this.dataContent)).toString())));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return null;
        }

        public String getDataContent() {
            return this.dataContent;
        }

        public String getEncodeFormat() {
            return this.encodeFormat;
        }

        public String getFileFormat() {
            return this.fileFormat;
        }

        public String getFileType() {
            return this.fileType;
        }

        public void setDataContent(String str) {
            this.dataContent = str;
        }

        public void setEncodeFormat(String str) {
            this.encodeFormat = str;
        }

        public void setFileFormat(String str) {
            this.fileFormat = str;
        }

        public void setFileType(String str) {
            this.fileType = str;
        }
    }

    private MimeInfoParser() {
        this.registerFileTypeSet.add("keystore");
        this.registerFileTypeSet.add("cert");
        this.registerFileFormatSet.add("p12");
        this.registerFileFormatSet.add("pem");
        this.registerEncodeFormatSet.add("filepath");
        this.registerEncodeFormatSet.add("base64");
        this.registerEncodeFormatSet.add("text");
    }

    public static InputStream getFilePathStream(WXSDKInstance wXSDKInstance, String str) {
        if (wXSDKInstance != null) {
            try {
                File file = new File(new URI(wXSDKInstance.getURIAdapter().rewrite(wXSDKInstance, "file", Uri.parse(str)).toString()));
                if (file.exists()) {
                    return new FileInputStream(file);
                }
                File file2 = new File(UniPathParser.getAndroidPath(str));
                if (file2.exists()) {
                    return new FileInputStream(file2);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static MimeInfoParser getInstance() {
        return new MimeInfoParser();
    }

    private MimeInfo parseMimeInfo(String str) {
        MimeInfo mimeInfo = new MimeInfo();
        if (!str.startsWith("data:") || !str.contains("/") || !str.contains(";") || !str.contains(",")) {
            return null;
        }
        String strSubstring = str.substring(5);
        String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf("/"));
        mimeInfo.fileType = strSubstring2;
        String strSubstring3 = strSubstring.substring((strSubstring2 + "/").length());
        String strSubstring4 = strSubstring3.substring(0, strSubstring3.indexOf(";"));
        mimeInfo.fileFormat = strSubstring4;
        String strSubstring5 = strSubstring3.substring((strSubstring4 + ";").length());
        String strSubstring6 = strSubstring5.substring(0, strSubstring5.indexOf(","));
        mimeInfo.encodeFormat = strSubstring6;
        mimeInfo.dataContent = strSubstring5.substring((strSubstring6 + ",").length());
        return mimeInfo;
    }

    public MimeInfo obtainMimeInfo(String str) {
        MimeInfo mimeInfo = parseMimeInfo(str);
        if (mimeInfo == null || mimeInfo.isValid(this)) {
            return mimeInfo;
        }
        return null;
    }
}
