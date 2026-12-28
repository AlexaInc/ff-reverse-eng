package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
class o extends java.lang.ref.WeakReference {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.databinding.k f9377a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f9378b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object f9379c;

    public o(androidx.databinding.n nVar, int i9, androidx.databinding.k kVar, java.lang.ref.ReferenceQueue referenceQueue) {
        super(nVar, referenceQueue);
        this.f9378b = i9;
        this.f9377a = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected androidx.databinding.n a() {
        androidx.databinding.n nVar = (androidx.databinding.n) get();
        if (nVar == null) {
            e();
        }
        return nVar;
    }

    public java.lang.Object b() {
        return this.f9379c;
    }

    public void c(androidx.lifecycle.r rVar) {
        this.f9377a.a(rVar);
    }

    public void d(java.lang.Object obj) {
        e();
        this.f9379c = obj;
        if (obj != null) {
            this.f9377a.c(obj);
        }
    }

    public boolean e() {
        boolean z9;
        java.lang.Object obj = this.f9379c;
        if (obj != null) {
            this.f9377a.b(obj);
            z9 = true;
        } else {
            z9 = false;
        }
        this.f9379c = null;
        return z9;
    }
}
