package p024dc.squareup.okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import p024dc.squareup.okhttp3.internal.Util;
import p024dc.squareup.okio.BufferedSink;
import p024dc.squareup.okio.ByteString;
import p024dc.squareup.okio.Okio;
import p024dc.squareup.okio.Source;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class RequestBody {
    public static RequestBody create(MediaType mediaType, String str) {
        Charset charset;
        Charset charset2 = Util.UTF_8;
        if (mediaType != null && (charset = mediaType.charset()) != null) {
            charset2 = charset;
        }
        return create(mediaType, str.getBytes(charset2));
    }

    public static RequestBody createWithBytes(MediaType mediaType, byte[] bArr) {
        return create(mediaType, bArr);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    public abstract MediaType contentType();

    public abstract void writeTo(BufferedSink bufferedSink) throws IOException;

    public static RequestBody create(final MediaType mediaType, final ByteString byteString) {
        return new RequestBody() { // from class: dc.squareup.okhttp3.RequestBody.1
            @Override // p024dc.squareup.okhttp3.RequestBody
            public long contentLength() throws IOException {
                return byteString.size();
            }

            @Override // p024dc.squareup.okhttp3.RequestBody
            public MediaType contentType() {
                return mediaType;
            }

            @Override // p024dc.squareup.okhttp3.RequestBody
            public void writeTo(BufferedSink bufferedSink) throws IOException {
                bufferedSink.write(byteString);
            }
        };
    }

    public static RequestBody create(MediaType mediaType, byte[] bArr) {
        return create(mediaType, bArr, 0, bArr.length);
    }

    public static RequestBody create(final MediaType mediaType, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            Util.checkOffsetAndCount(bArr.length, i, i2);
            return new RequestBody() { // from class: dc.squareup.okhttp3.RequestBody.2
                @Override // p024dc.squareup.okhttp3.RequestBody
                public long contentLength() {
                    return i2;
                }

                @Override // p024dc.squareup.okhttp3.RequestBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // p024dc.squareup.okhttp3.RequestBody
                public void writeTo(BufferedSink bufferedSink) throws IOException {
                    bufferedSink.write(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    public static RequestBody create(final MediaType mediaType, final File file) {
        if (file != null) {
            return new RequestBody() { // from class: dc.squareup.okhttp3.RequestBody.3
                @Override // p024dc.squareup.okhttp3.RequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // p024dc.squareup.okhttp3.RequestBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // p024dc.squareup.okhttp3.RequestBody
                public void writeTo(BufferedSink bufferedSink) throws IOException {
                    Source source = null;
                    try {
                        source = Okio.source(file);
                        bufferedSink.writeAll(source);
                    } finally {
                        Util.closeQuietly(source);
                    }
                }
            };
        }
        throw new NullPointerException("file == null");
    }
}
