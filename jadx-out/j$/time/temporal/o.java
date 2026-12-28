package j$.time.temporal;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class o implements j$.time.temporal.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25214b;

    public /* synthetic */ o(int i9, int i10) {
        this.f25213a = i10;
        this.f25214b = i9;
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m A(j$.time.temporal.m mVar) {
        switch (this.f25213a) {
            case 0:
                int p9 = mVar.p(j$.time.temporal.a.DAY_OF_WEEK);
                int i9 = this.f25214b;
                if (p9 == i9) {
                    return mVar;
                }
                return mVar.e(p9 - i9 >= 0 ? 7 - r0 : -r0, j$.time.temporal.b.DAYS);
            default:
                int p10 = mVar.p(j$.time.temporal.a.DAY_OF_WEEK);
                int i10 = this.f25214b;
                if (p10 == i10) {
                    return mVar;
                }
                return mVar.m(i10 - p10 >= 0 ? 7 - r1 : -r1, j$.time.temporal.b.DAYS);
        }
    }
}
