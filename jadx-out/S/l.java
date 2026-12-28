package S;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final android.net.Uri f4010a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4011b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4012c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f4013d;

        /* renamed from: e, reason: collision with root package name */
        private final int f4014e;

        public b(android.net.Uri uri, int i9, int i10, boolean z9, int i11) {
            this.f4010a = (android.net.Uri) V.g.g(uri);
            this.f4011b = i9;
            this.f4012c = i10;
            this.f4013d = z9;
            this.f4014e = i11;
        }

        static S.l.b a(android.net.Uri uri, int i9, int i10, boolean z9, int i11) {
            return new S.l.b(uri, i9, i10, z9, i11);
        }

        public int b() {
            return this.f4014e;
        }

        public int c() {
            return this.f4011b;
        }

        public android.net.Uri d() {
            return this.f4010a;
        }

        public int e() {
            return this.f4012c;
        }

        public boolean f() {
            return this.f4013d;
        }
    }

    public static class c {
        public abstract void a(int i9);

        public abstract void b(android.graphics.Typeface typeface);
    }

    public static android.graphics.Typeface a(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr) {
        return M.h.b(context, cancellationSignal, bVarArr, 0);
    }

    public static S.l.a b(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.j jVar) {
        java.util.List a9;
        a9 = M.g.a(new java.lang.Object[]{jVar});
        return S.f.e(context, a9, cancellationSignal);
    }

    public static android.graphics.Typeface c(android.content.Context context, java.util.List list, int i9, boolean z9, int i10, android.os.Handler handler, S.l.c cVar) {
        S.a aVar = new S.a(cVar, S.m.b(handler));
        if (!z9) {
            return S.k.d(context, list, i9, null, aVar);
        }
        if (list.size() <= 1) {
            return S.k.e(context, (S.j) list.get(0), aVar, i9, i10);
        }
        throw new java.lang.IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f4008a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.List f4009b;

        public a(int i9, S.l.b[] bVarArr) {
            this.f4008a = i9;
            this.f4009b = java.util.Collections.singletonList(bVarArr);
        }

        static S.l.a a(int i9, java.util.List list) {
            return new S.l.a(i9, list);
        }

        static S.l.a b(int i9, S.l.b[] bVarArr) {
            return new S.l.a(i9, bVarArr);
        }

        public S.l.b[] c() {
            return (S.l.b[]) this.f4009b.get(0);
        }

        public java.util.List d() {
            return this.f4009b;
        }

        public int e() {
            return this.f4008a;
        }

        boolean f() {
            return this.f4009b.size() > 1;
        }

        a(int i9, java.util.List list) {
            this.f4008a = i9;
            this.f4009b = list;
        }
    }
}
