package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s extends g4.w {

    /* renamed from: a, reason: collision with root package name */
    boolean f24169a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ java.lang.Object f24170b;

    s(java.lang.Object obj) {
        this.f24170b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f24169a;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        if (this.f24169a) {
            throw new java.util.NoSuchElementException();
        }
        this.f24169a = true;
        return this.f24170b;
    }
}
