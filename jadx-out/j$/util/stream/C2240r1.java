package j$.util.stream;

/* renamed from: j$.util.stream.r1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public class C2240r1 extends java.util.concurrent.CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.D0 f25821a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25822b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25823c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.Object f25824d;

    public C2240r1(j$.util.stream.D0 d02, java.lang.Object obj, int i9) {
        this.f25823c = i9;
        this.f25821a = d02;
        this.f25822b = 0;
        this.f25824d = obj;
    }

    public C2240r1(j$.util.stream.C2240r1 c2240r1, j$.util.stream.D0 d02, int i9, byte b9) {
        super(c2240r1);
        this.f25821a = d02;
        this.f25822b = i9;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        j$.util.stream.C2240r1 c2240r1 = this;
        while (c2240r1.f25821a.q() != 0) {
            c2240r1.setPendingCount(c2240r1.f25821a.q() - 1);
            int i9 = 0;
            int i10 = 0;
            while (i9 < c2240r1.f25821a.q() - 1) {
                j$.util.stream.C2240r1 a9 = c2240r1.a(i9, c2240r1.f25822b + i10);
                i10 = (int) (a9.f25821a.count() + i10);
                a9.fork();
                i9++;
            }
            c2240r1 = c2240r1.a(i9, c2240r1.f25822b + i10);
        }
        switch (c2240r1.f25823c) {
            case 0:
                ((j$.util.stream.C0) c2240r1.f25821a).r(c2240r1.f25822b, c2240r1.f25824d);
                break;
            default:
                c2240r1.f25821a.i((java.lang.Object[]) c2240r1.f25824d, c2240r1.f25822b);
                break;
        }
        c2240r1.propagateCompletion();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2240r1(j$.util.stream.C2240r1 c2240r1, j$.util.stream.D0 d02, int i9) {
        this(c2240r1, d02, i9, (byte) 0);
        this.f25823c = 1;
        this.f25824d = (java.lang.Object[]) c2240r1.f25824d;
    }

    public final j$.util.stream.C2240r1 a(int i9, int i10) {
        switch (this.f25823c) {
            case 0:
                return new j$.util.stream.C2240r1(this, ((j$.util.stream.C0) this.f25821a).b(i9), i10);
            default:
                return new j$.util.stream.C2240r1(this, this.f25821a.b(i9), i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2240r1(j$.util.stream.C2240r1 c2240r1, j$.util.stream.C0 c02, int i9) {
        this(c2240r1, c02, i9, (byte) 0);
        this.f25823c = 0;
        this.f25824d = c2240r1.f25824d;
    }
}
