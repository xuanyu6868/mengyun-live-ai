package p024dc.squareup.okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import p024dc.squareup.okhttp3.Address;
import p024dc.squareup.okhttp3.Call;
import p024dc.squareup.okhttp3.ConnectionPool;
import p024dc.squareup.okhttp3.ConnectionSpec;
import p024dc.squareup.okhttp3.Headers;
import p024dc.squareup.okhttp3.OkHttpClient;
import p024dc.squareup.okhttp3.Request;
import p024dc.squareup.okhttp3.Response;
import p024dc.squareup.okhttp3.Route;
import p024dc.squareup.okhttp3.internal.cache.InternalCache;
import p024dc.squareup.okhttp3.internal.connection.RealConnection;
import p024dc.squareup.okhttp3.internal.connection.RouteDatabase;
import p024dc.squareup.okhttp3.internal.connection.StreamAllocation;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class Internal {
    public static Internal instance;

    public static void initializeInstanceForTests() {
        new OkHttpClient();
    }

    public abstract void addLenient(Headers.Builder builder, String str);

    public abstract void addLenient(Headers.Builder builder, String str, String str2);

    public abstract void apply(ConnectionSpec connectionSpec, SSLSocket sSLSocket, boolean z);

    public abstract int code(Response.Builder builder);

    public abstract boolean connectionBecameIdle(ConnectionPool connectionPool, RealConnection realConnection);

    public abstract Socket deduplicate(ConnectionPool connectionPool, Address address, StreamAllocation streamAllocation);

    public abstract boolean equalsNonHost(Address address, Address address2);

    public abstract RealConnection get(ConnectionPool connectionPool, Address address, StreamAllocation streamAllocation, Route route);

    public abstract boolean isInvalidHttpUrlHost(IllegalArgumentException illegalArgumentException);

    public abstract Call newWebSocketCall(OkHttpClient okHttpClient, Request request);

    public abstract void put(ConnectionPool connectionPool, RealConnection realConnection);

    public abstract RouteDatabase routeDatabase(ConnectionPool connectionPool);

    public abstract void setCache(OkHttpClient.Builder builder, InternalCache internalCache);

    public abstract StreamAllocation streamAllocation(Call call);

    public abstract IOException timeoutExit(Call call, IOException iOException);
}
