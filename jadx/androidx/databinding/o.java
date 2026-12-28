package androidx.databinding;

import androidx.lifecycle.r;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class o extends WeakReference {

    /* renamed from: a, reason: collision with root package name */
    private final k f6411a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f6412b;

    /* renamed from: c, reason: collision with root package name */
    private Object f6413c;

    public o(n nVar, int i5, k kVar, ReferenceQueue referenceQueue) {
        super(nVar, referenceQueue);
        this.f6412b = i5;
        this.f6411a = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected n a() {
        n nVar = (n) get();
        if (nVar == null) {
            e();
        }
        return nVar;
    }

    public Object b() {
        return this.f6413c;
    }

    public void c(r rVar) {
        this.f6411a.a(rVar);
    }

    public void d(Object obj) {
        e();
        this.f6413c = obj;
        if (obj != null) {
            this.f6411a.c(obj);
        }
    }

    public boolean e() {
        boolean z5;
        Object obj = this.f6413c;
        if (obj != null) {
            this.f6411a.b(obj);
            z5 = true;
        } else {
            z5 = false;
        }
        this.f6413c = null;
        return z5;
    }
}
