package k0;

/* renamed from: k0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2375a {

    /* renamed from: a, reason: collision with root package name */
    private final k0.AbstractC2375a f26146a;

    AbstractC2375a(k0.AbstractC2375a abstractC2375a) {
        this.f26146a = abstractC2375a;
    }

    public static k0.AbstractC2375a b(android.content.Context context, android.net.Uri uri) {
        java.lang.String c9 = S.c.c(uri);
        if (S.c.d(context, uri)) {
            c9 = S.c.b(uri);
        }
        if (c9 == null) {
            throw new java.lang.IllegalArgumentException("Could not get document ID from Uri: " + uri);
        }
        android.net.Uri a9 = S.c.a(uri, c9);
        if (a9 != null) {
            return new k0.C2377c(null, context, a9);
        }
        throw new java.lang.NullPointerException("Failed to build documentUri from a tree: " + uri);
    }

    public abstract k0.AbstractC2375a a(java.lang.String str, java.lang.String str2);

    public abstract java.lang.String c();

    public abstract android.net.Uri d();

    public abstract boolean e();

    public abstract k0.AbstractC2375a[] f();
}
