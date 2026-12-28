package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements androidx.databinding.g {

    /* renamed from: a, reason: collision with root package name */
    private transient androidx.databinding.m f9332a;

    @Override // androidx.databinding.g
    public void i(androidx.databinding.g.a aVar) {
        synchronized (this) {
            try {
                if (this.f9332a == null) {
                    this.f9332a = new androidx.databinding.m();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        this.f9332a.a(aVar);
    }

    @Override // androidx.databinding.g
    public void l(androidx.databinding.g.a aVar) {
        synchronized (this) {
            try {
                androidx.databinding.m mVar = this.f9332a;
                if (mVar == null) {
                    return;
                }
                mVar.k(aVar);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i9) {
        synchronized (this) {
            try {
                androidx.databinding.m mVar = this.f9332a;
                if (mVar == null) {
                    return;
                }
                mVar.d(this, i9, null);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
