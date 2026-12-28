package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class F0 implements j$.util.stream.D0 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.D0 f25521a;

    /* renamed from: b, reason: collision with root package name */
    public final j$.util.stream.D0 f25522b;

    /* renamed from: c, reason: collision with root package name */
    public final long f25523c;

    @Override // j$.util.stream.D0
    public final int q() {
        return 2;
    }

    public F0(j$.util.stream.D0 d02, j$.util.stream.D0 d03) {
        this.f25521a = d02;
        this.f25522b = d03;
        this.f25523c = d03.count() + d02.count();
    }

    @Override // j$.util.stream.D0
    public final j$.util.stream.D0 b(int i9) {
        if (i9 == 0) {
            return this.f25521a;
        }
        if (i9 == 1) {
            return this.f25522b;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.D0
    public final long count() {
        return this.f25523c;
    }

    @Override // j$.util.stream.D0
    public /* bridge */ /* synthetic */ j$.util.stream.C0 b(int i9) {
        return (j$.util.stream.C0) b(i9);
    }
}
