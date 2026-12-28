package androidx.databinding;

import androidx.databinding.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements g {

    /* renamed from: a, reason: collision with root package name */
    private transient m f6366a;

    @Override // androidx.databinding.g
    public void i(g.a aVar) {
        synchronized (this) {
            try {
                if (this.f6366a == null) {
                    this.f6366a = new m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6366a.a(aVar);
    }

    @Override // androidx.databinding.g
    public void l(g.a aVar) {
        synchronized (this) {
            try {
                m mVar = this.f6366a;
                if (mVar == null) {
                    return;
                }
                mVar.k(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i5) {
        synchronized (this) {
            try {
                m mVar = this.f6366a;
                if (mVar == null) {
                    return;
                }
                mVar.d(this, i5, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
