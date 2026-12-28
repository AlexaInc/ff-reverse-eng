package j$.time.temporal;

/* loaded from: /home/user/ff_apk/classes2.dex */
public enum b implements j$.time.temporal.s {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");


    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f25198a;

    static {
        j$.time.e eVar = j$.time.e.f25049c;
        j$.time.e.o(j$.com.android.tools.r8.a.P(Long.MAX_VALUE, j$.com.android.tools.r8.a.U(999999999L, 1000000000L)), (int) j$.com.android.tools.r8.a.T(999999999L, 1000000000L));
    }

    b(java.lang.String str) {
        this.f25198a = str;
    }

    @Override // j$.time.temporal.s
    public final j$.time.temporal.m m(j$.time.temporal.m mVar, long j9) {
        return mVar.e(j9, this);
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        return this.f25198a;
    }
}
