package p024dc.squareup.okhttp3.internal.http;

import java.io.IOException;
import p024dc.squareup.okhttp3.Request;
import p024dc.squareup.okhttp3.Response;
import p024dc.squareup.okhttp3.ResponseBody;
import p024dc.squareup.okio.Sink;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public interface HttpCodec {
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;

    void cancel();

    Sink createRequestBody(Request request, long j);

    void finishRequest() throws IOException;

    void flushRequest() throws IOException;

    ResponseBody openResponseBody(Response response) throws IOException;

    Response.Builder readResponseHeaders(boolean z) throws IOException;

    void writeRequestHeaders(Request request) throws IOException;
}
