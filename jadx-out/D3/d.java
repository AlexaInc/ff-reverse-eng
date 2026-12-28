package D3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f546a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.Executor f547b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f548a = new java.util.ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private java.util.concurrent.Executor f549b;

        public D3.d.a a(w3.InterfaceC3363d interfaceC3363d) {
            this.f548a.add(interfaceC3363d);
            return this;
        }

        public D3.d b() {
            return new D3.d(this.f548a, null, this.f549b, true, null);
        }
    }

    /* synthetic */ d(java.util.List list, D3.a aVar, java.util.concurrent.Executor executor, boolean z9, D3.g gVar) {
        z3.AbstractC3519k.m(list, "APIs must not be null.");
        z3.AbstractC3519k.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            z3.AbstractC3519k.m(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f546a = list;
        this.f547b = executor;
    }

    public static D3.d.a d() {
        return new D3.d.a();
    }

    public java.util.List a() {
        return this.f546a;
    }

    public D3.a b() {
        return null;
    }

    public java.util.concurrent.Executor c() {
        return this.f547b;
    }
}
