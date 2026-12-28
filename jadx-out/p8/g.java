package p8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g extends o8.AbstractC3073m {

    /* renamed from: b, reason: collision with root package name */
    private final long f30186b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f30187c;

    /* renamed from: d, reason: collision with root package name */
    private long f30188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o8.Z delegate, long j9, boolean z9) {
        super(delegate);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30186b = j9;
        this.f30187c = z9;
    }

    private final void b(o8.C3065e c3065e, long j9) {
        o8.C3065e c3065e2 = new o8.C3065e();
        c3065e2.j2(c3065e);
        c3065e.q0(c3065e2, j9);
        c3065e2.a();
    }

    @Override // o8.AbstractC3073m, o8.Z
    public long d2(o8.C3065e sink, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = this.f30188d;
        long j11 = this.f30186b;
        if (j10 > j11) {
            j9 = 0;
        } else if (this.f30187c) {
            long j12 = j11 - j10;
            if (j12 == 0) {
                return -1L;
            }
            j9 = java.lang.Math.min(j9, j12);
        }
        long d22 = super.d2(sink, j9);
        if (d22 != -1) {
            this.f30188d += d22;
        }
        long j13 = this.f30188d;
        long j14 = this.f30186b;
        if ((j13 >= j14 || d22 != -1) && j13 <= j14) {
            return d22;
        }
        if (d22 > 0 && j13 > j14) {
            b(sink, sink.O() - (this.f30188d - this.f30186b));
        }
        throw new java.io.IOException("expected " + this.f30186b + " bytes but got " + this.f30188d);
    }
}
