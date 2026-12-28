package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e implements H7.a, java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f32834a;

    /* renamed from: b, reason: collision with root package name */
    private int f32835b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f32836c;

    public e(int i9) {
        this.f32834a = i9;
    }

    protected abstract java.lang.Object a(int i9);

    protected abstract void b(int i9);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f32835b < this.f32834a;
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        java.lang.Object a9 = a(this.f32835b);
        this.f32835b++;
        this.f32836c = true;
        return a9;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f32836c) {
            z.AbstractC3493d.b("Call next() before removing an element.");
        }
        int i9 = this.f32835b - 1;
        this.f32835b = i9;
        b(i9);
        this.f32834a--;
        this.f32836c = false;
    }
}
