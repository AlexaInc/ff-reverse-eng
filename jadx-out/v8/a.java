package v8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    static final java.util.Hashtable f31157a = new java.util.Hashtable();

    /* renamed from: b, reason: collision with root package name */
    static final java.util.Hashtable f31158b = new java.util.Hashtable();

    static {
        a("B-571", w8.b.f32057F);
        a("B-409", w8.b.f32055D);
        a("B-283", w8.b.f32090n);
        a("B-233", w8.b.f32096t);
        a("B-163", w8.b.f32088l);
        a("K-571", w8.b.f32056E);
        a("K-409", w8.b.f32054C);
        a("K-283", w8.b.f32089m);
        a("K-233", w8.b.f32095s);
        a("K-163", w8.b.f32078b);
        a("P-521", w8.b.f32053B);
        a("P-384", w8.b.f32052A);
        a("P-256", w8.b.f32059H);
        a("P-224", w8.b.f32102z);
        a("P-192", w8.b.f32058G);
    }

    static void a(java.lang.String str, s8.f fVar) {
        f31157a.put(str, fVar);
        f31158b.put(fVar, str);
    }

    public static y8.d b(java.lang.String str) {
        s8.f fVar = (s8.f) f31157a.get(J8.e.d(str));
        if (fVar != null) {
            return c(fVar);
        }
        return null;
    }

    public static y8.d c(s8.f fVar) {
        return w8.a.i(fVar);
    }
}
