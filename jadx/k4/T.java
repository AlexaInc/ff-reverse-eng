package k4;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class T implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    int f20234a;

    /* renamed from: b, reason: collision with root package name */
    int f20235b;

    /* renamed from: c, reason: collision with root package name */
    int f20236c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ X f20237d;

    /* synthetic */ T(X x5, S s5) {
        int i5;
        this.f20237d = x5;
        i5 = x5.f20278e;
        this.f20234a = i5;
        this.f20235b = x5.j();
        this.f20236c = -1;
    }

    private final void b() {
        int i5;
        i5 = this.f20237d.f20278e;
        if (i5 != this.f20234a) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object a(int i5);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20235b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f20235b;
        this.f20236c = i5;
        Object a5 = a(i5);
        this.f20235b = this.f20237d.k(this.f20235b);
        return a5;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        r.e(this.f20236c >= 0, "no calls to next() since the last call to remove()");
        this.f20234a += 32;
        int i5 = this.f20236c;
        X x5 = this.f20237d;
        x5.remove(X.l(x5, i5));
        this.f20235b--;
        this.f20236c = -1;
    }
}
