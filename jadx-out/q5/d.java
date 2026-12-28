package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract /* synthetic */ class d {
    public static java.lang.Object a(q5.e eVar, java.lang.Class cls) {
        return eVar.f(q5.t.b(cls));
    }

    public static java.lang.Object b(q5.e eVar, q5.t tVar) {
        com.google.firebase.inject.Provider g9 = eVar.g(tVar);
        if (g9 == null) {
            return null;
        }
        return g9.get();
    }

    public static com.google.firebase.inject.Deferred c(q5.e eVar, java.lang.Class cls) {
        return eVar.b(q5.t.b(cls));
    }

    public static com.google.firebase.inject.Provider d(q5.e eVar, java.lang.Class cls) {
        return eVar.g(q5.t.b(cls));
    }

    public static java.util.Set e(q5.e eVar, java.lang.Class cls) {
        return eVar.c(q5.t.b(cls));
    }

    public static java.util.Set f(q5.e eVar, q5.t tVar) {
        return (java.util.Set) eVar.e(tVar).get();
    }
}
