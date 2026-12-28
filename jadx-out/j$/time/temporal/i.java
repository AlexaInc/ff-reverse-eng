package j$.time.temporal;

/* loaded from: /home/user/ff_apk/classes2.dex */
public enum i implements j$.time.temporal.s {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f25203a;

    static {
        j$.time.e eVar = j$.time.e.f25049c;
    }

    i(java.lang.String str) {
        this.f25203a = str;
    }

    @Override // j$.time.temporal.s
    public final j$.time.temporal.m m(j$.time.temporal.m mVar, long j9) {
        int i9 = j$.time.temporal.c.f25199a[ordinal()];
        if (i9 == 1) {
            return mVar.d(j$.com.android.tools.r8.a.P(mVar.p(r0), j9), j$.time.temporal.j.f25206c);
        }
        if (i9 == 2) {
            return mVar.e(j9 / 4, j$.time.temporal.b.YEARS).e((j9 % 4) * 3, j$.time.temporal.b.MONTHS);
        }
        throw new java.lang.IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        return this.f25203a;
    }
}
