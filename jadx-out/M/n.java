package M;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private j$.util.concurrent.ConcurrentHashMap f2345a = new j$.util.concurrent.ConcurrentHashMap();

    class a implements M.n.b {
        a() {
        }

        @Override // M.n.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(S.l.b bVar) {
            return bVar.e();
        }

        @Override // M.n.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(S.l.b bVar) {
            return bVar.f();
        }
    }

    private interface b {
        int a(java.lang.Object obj);

        boolean b(java.lang.Object obj);
    }

    n() {
    }

    private static java.lang.Object f(java.lang.Object[] objArr, int i9, M.n.b bVar) {
        return g(objArr, (i9 & 1) == 0 ? com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME : 700, (i9 & 2) != 0, bVar);
    }

    private static java.lang.Object g(java.lang.Object[] objArr, int i9, boolean z9, M.n.b bVar) {
        java.lang.Object obj = null;
        int i10 = com.google.protobuf.Reader.READ_DONE;
        for (java.lang.Object obj2 : objArr) {
            int abs = (java.lang.Math.abs(bVar.a(obj2) - i9) * 2) + (bVar.b(obj2) == z9 ? 0 : 1);
            if (obj == null || i10 > abs) {
                obj = obj2;
                i10 = abs;
            }
        }
        return obj;
    }

    public abstract android.graphics.Typeface a(android.content.Context context, L.e.c cVar, android.content.res.Resources resources, int i9);

    public abstract android.graphics.Typeface b(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr, int i9);

    public android.graphics.Typeface c(android.content.Context context, android.os.CancellationSignal cancellationSignal, java.util.List list, int i9) {
        throw new java.lang.IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    protected android.graphics.Typeface d(android.content.Context context, java.io.InputStream inputStream) {
        java.io.File e9 = M.o.e(context);
        if (e9 == null) {
            return null;
        }
        try {
            if (M.o.d(e9, inputStream)) {
                return android.graphics.Typeface.createFromFile(e9.getPath());
            }
            return null;
        } catch (java.lang.RuntimeException unused) {
            return null;
        } finally {
            e9.delete();
        }
    }

    public android.graphics.Typeface e(android.content.Context context, android.content.res.Resources resources, int i9, java.lang.String str, int i10) {
        java.io.File e9 = M.o.e(context);
        if (e9 == null) {
            return null;
        }
        try {
            if (M.o.c(e9, resources, i9)) {
                return android.graphics.Typeface.createFromFile(e9.getPath());
            }
            return null;
        } catch (java.lang.RuntimeException unused) {
            return null;
        } finally {
            e9.delete();
        }
    }

    protected S.l.b h(S.l.b[] bVarArr, int i9) {
        return (S.l.b) f(bVarArr, i9, new M.n.a());
    }
}
