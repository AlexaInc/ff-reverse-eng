package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4664a = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.s.class, java.lang.Object.class, "_cur$volatile");
    private volatile /* synthetic */ java.lang.Object _cur$volatile;

    public s(boolean z9) {
        this._cur$volatile = new T7.t(8, z9);
    }

    public final boolean a(java.lang.Object obj) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4664a;
        while (true) {
            T7.t tVar = (T7.t) atomicReferenceFieldUpdater.get(this);
            int a9 = tVar.a(obj);
            if (a9 == 0) {
                return true;
            }
            if (a9 == 1) {
                androidx.concurrent.futures.b.a(f4664a, this, tVar, tVar.l());
            } else if (a9 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4664a;
        while (true) {
            T7.t tVar = (T7.t) atomicReferenceFieldUpdater.get(this);
            if (tVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.b.a(f4664a, this, tVar, tVar.l());
            }
        }
    }

    public final int c() {
        return ((T7.t) f4664a.get(this)).g();
    }

    public final java.lang.Object e() {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4664a;
        while (true) {
            T7.t tVar = (T7.t) atomicReferenceFieldUpdater.get(this);
            java.lang.Object m9 = tVar.m();
            if (m9 != T7.t.f4668h) {
                return m9;
            }
            androidx.concurrent.futures.b.a(f4664a, this, tVar, tVar.l());
        }
    }
}
