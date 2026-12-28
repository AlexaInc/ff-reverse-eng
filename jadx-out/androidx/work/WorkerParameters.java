package androidx.work;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class WorkerParameters {

    /* renamed from: a, reason: collision with root package name */
    private java.util.UUID f11641a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.work.b f11642b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.Set f11643c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.work.WorkerParameters.a f11644d;

    /* renamed from: e, reason: collision with root package name */
    private int f11645e;

    /* renamed from: f, reason: collision with root package name */
    private java.util.concurrent.Executor f11646f;

    /* renamed from: g, reason: collision with root package name */
    private kotlin.coroutines.CoroutineContext f11647g;

    /* renamed from: h, reason: collision with root package name */
    private a1.c f11648h;

    /* renamed from: i, reason: collision with root package name */
    private P0.P f11649i;

    /* renamed from: j, reason: collision with root package name */
    private P0.E f11650j;

    /* renamed from: k, reason: collision with root package name */
    private P0.InterfaceC0572k f11651k;

    /* renamed from: l, reason: collision with root package name */
    private int f11652l;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public java.util.List f11653a;

        /* renamed from: b, reason: collision with root package name */
        public java.util.List f11654b;

        /* renamed from: c, reason: collision with root package name */
        public android.net.Network f11655c;

        public a() {
            java.util.List list = java.util.Collections.EMPTY_LIST;
            this.f11653a = list;
            this.f11654b = list;
        }
    }

    public WorkerParameters(java.util.UUID uuid, androidx.work.b bVar, java.util.Collection collection, androidx.work.WorkerParameters.a aVar, int i9, int i10, java.util.concurrent.Executor executor, kotlin.coroutines.CoroutineContext coroutineContext, a1.c cVar, P0.P p9, P0.E e9, P0.InterfaceC0572k interfaceC0572k) {
        this.f11641a = uuid;
        this.f11642b = bVar;
        this.f11643c = new java.util.HashSet(collection);
        this.f11644d = aVar;
        this.f11645e = i9;
        this.f11652l = i10;
        this.f11646f = executor;
        this.f11647g = coroutineContext;
        this.f11648h = cVar;
        this.f11649i = p9;
        this.f11650j = e9;
        this.f11651k = interfaceC0572k;
    }

    public java.util.concurrent.Executor a() {
        return this.f11646f;
    }

    public P0.InterfaceC0572k b() {
        return this.f11651k;
    }

    public java.util.UUID c() {
        return this.f11641a;
    }

    public androidx.work.b d() {
        return this.f11642b;
    }

    public a1.c e() {
        return this.f11648h;
    }

    public kotlin.coroutines.CoroutineContext f() {
        return this.f11647g;
    }

    public P0.P g() {
        return this.f11649i;
    }
}
