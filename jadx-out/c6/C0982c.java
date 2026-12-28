package c6;

/* renamed from: c6.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0982c {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f12389a = new java.util.HashMap();

    /* renamed from: c6.c$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f12390a;

        /* renamed from: b, reason: collision with root package name */
        private final com.google.firebase.inject.Provider f12391b;

        public a(java.lang.Class cls, com.google.firebase.inject.Provider provider) {
            this.f12390a = cls;
            this.f12391b = provider;
        }

        final com.google.firebase.inject.Provider a() {
            return this.f12391b;
        }

        final java.lang.Class b() {
            return this.f12390a;
        }
    }

    public C0982c(java.util.Set set) {
        java.util.Iterator it = set.iterator();
        while (it.hasNext()) {
            c6.C0982c.a aVar = (c6.C0982c.a) it.next();
            this.f12389a.put(aVar.b(), aVar.a());
        }
    }
}
