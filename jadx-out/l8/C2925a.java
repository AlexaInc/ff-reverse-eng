package l8;

/* renamed from: l8.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2925a extends java.net.ProxySelector {

    /* renamed from: a, reason: collision with root package name */
    public static final l8.C2925a f28753a = new l8.C2925a();

    private C2925a() {
    }

    @Override // java.net.ProxySelector
    public java.util.List select(java.net.URI uri) {
        if (uri != null) {
            return kotlin.collections.CollectionsKt.e(java.net.Proxy.NO_PROXY);
        }
        throw new java.lang.IllegalArgumentException("uri must not be null");
    }

    @Override // java.net.ProxySelector
    public void connectFailed(java.net.URI uri, java.net.SocketAddress socketAddress, java.io.IOException iOException) {
    }
}
