package j$.util.stream;

/* renamed from: j$.util.stream.n1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2221n1 extends j$.util.stream.AbstractC2226o1 {

    /* renamed from: h, reason: collision with root package name */
    public final java.lang.Object[] f25787h;

    public C2221n1(j$.util.Spliterator spliterator, j$.util.stream.AbstractC2154a abstractC2154a, java.lang.Object[] objArr) {
        super(spliterator, abstractC2154a, objArr.length);
        this.f25787h = objArr;
    }

    public C2221n1(j$.util.stream.C2221n1 c2221n1, j$.util.Spliterator spliterator, long j9, long j10) {
        super(c2221n1, spliterator, j9, j10, c2221n1.f25787h.length);
        this.f25787h = c2221n1.f25787h;
    }

    @Override // j$.util.stream.AbstractC2226o1
    public final j$.util.stream.AbstractC2226o1 b(j$.util.Spliterator spliterator, long j9, long j10) {
        return new j$.util.stream.C2221n1(this, spliterator, j9, j10);
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        int i9 = this.f25797f;
        if (i9 >= this.f25798g) {
            throw new java.lang.IndexOutOfBoundsException(java.lang.Integer.toString(this.f25797f));
        }
        java.lang.Object[] objArr = this.f25787h;
        this.f25797f = i9 + 1;
        objArr[i9] = obj;
    }
}
