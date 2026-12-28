package y;

import java.util.Iterator;
import java.util.NoSuchElementException;
import z.AbstractC2520d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e implements H7.a, Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f24037a;

    /* renamed from: b, reason: collision with root package name */
    private int f24038b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f24039c;

    public e(int i5) {
        this.f24037a = i5;
    }

    protected abstract Object a(int i5);

    protected abstract void b(int i5);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f24038b < this.f24037a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a5 = a(this.f24038b);
        this.f24038b++;
        this.f24039c = true;
        return a5;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f24039c) {
            AbstractC2520d.b("Call next() before removing an element.");
        }
        int i5 = this.f24038b - 1;
        this.f24038b = i5;
        b(i5);
        this.f24037a--;
        this.f24039c = false;
    }
}
