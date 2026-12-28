package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0822m {

    /* renamed from: b, reason: collision with root package name */
    private static volatile androidx.datastore.preferences.protobuf.C0822m f9587b;

    /* renamed from: c, reason: collision with root package name */
    static final androidx.datastore.preferences.protobuf.C0822m f9588c = new androidx.datastore.preferences.protobuf.C0822m(true);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f9589a = java.util.Collections.EMPTY_MAP;

    /* renamed from: androidx.datastore.preferences.protobuf.m$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Object f9590a;

        /* renamed from: b, reason: collision with root package name */
        private final int f9591b;

        a(java.lang.Object obj, int i9) {
            this.f9590a = obj;
            this.f9591b = i9;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof androidx.datastore.preferences.protobuf.C0822m.a)) {
                return false;
            }
            androidx.datastore.preferences.protobuf.C0822m.a aVar = (androidx.datastore.preferences.protobuf.C0822m.a) obj;
            return this.f9590a == aVar.f9590a && this.f9591b == aVar.f9591b;
        }

        public int hashCode() {
            return (java.lang.System.identityHashCode(this.f9590a) * 65535) + this.f9591b;
        }
    }

    C0822m(boolean z9) {
    }

    public static androidx.datastore.preferences.protobuf.C0822m b() {
        androidx.datastore.preferences.protobuf.C0822m c0822m;
        if (androidx.datastore.preferences.protobuf.U.f9428d) {
            return f9588c;
        }
        androidx.datastore.preferences.protobuf.C0822m c0822m2 = f9587b;
        if (c0822m2 != null) {
            return c0822m2;
        }
        synchronized (androidx.datastore.preferences.protobuf.C0822m.class) {
            try {
                c0822m = f9587b;
                if (c0822m == null) {
                    c0822m = androidx.datastore.preferences.protobuf.AbstractC0821l.a();
                    f9587b = c0822m;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c0822m;
    }

    public androidx.datastore.preferences.protobuf.AbstractC0828t.c a(androidx.datastore.preferences.protobuf.J j9, int i9) {
        android.support.v4.media.session.b.a(this.f9589a.get(new androidx.datastore.preferences.protobuf.C0822m.a(j9, i9)));
        return null;
    }
}
