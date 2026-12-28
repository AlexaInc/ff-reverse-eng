package j$.time.temporal;

/* loaded from: /home/user/ff_apk/classes2.dex */
public enum a implements j$.time.temporal.q {
    NANO_OF_SECOND("NanoOfSecond", j$.time.temporal.u.f(0, 999999999)),
    NANO_OF_DAY("NanoOfDay", j$.time.temporal.u.f(0, 86399999999999L)),
    MICRO_OF_SECOND("MicroOfSecond", j$.time.temporal.u.f(0, 999999)),
    MICRO_OF_DAY("MicroOfDay", j$.time.temporal.u.f(0, 86399999999L)),
    MILLI_OF_SECOND("MilliOfSecond", j$.time.temporal.u.f(0, 999)),
    MILLI_OF_DAY("MilliOfDay", j$.time.temporal.u.f(0, 86399999)),
    SECOND_OF_MINUTE("SecondOfMinute", j$.time.temporal.u.f(0, 59), 0),
    SECOND_OF_DAY("SecondOfDay", j$.time.temporal.u.f(0, 86399)),
    MINUTE_OF_HOUR("MinuteOfHour", j$.time.temporal.u.f(0, 59), 0),
    MINUTE_OF_DAY("MinuteOfDay", j$.time.temporal.u.f(0, 1439)),
    HOUR_OF_AMPM("HourOfAmPm", j$.time.temporal.u.f(0, 11)),
    CLOCK_HOUR_OF_AMPM("ClockHourOfAmPm", j$.time.temporal.u.f(1, 12)),
    HOUR_OF_DAY("HourOfDay", j$.time.temporal.u.f(0, 23), 0),
    CLOCK_HOUR_OF_DAY("ClockHourOfDay", j$.time.temporal.u.f(1, 24)),
    AMPM_OF_DAY("AmPmOfDay", j$.time.temporal.u.f(0, 1), 0),
    DAY_OF_WEEK("DayOfWeek", j$.time.temporal.u.f(1, 7), 0),
    ALIGNED_DAY_OF_WEEK_IN_MONTH("AlignedDayOfWeekInMonth", j$.time.temporal.u.f(1, 7)),
    ALIGNED_DAY_OF_WEEK_IN_YEAR("AlignedDayOfWeekInYear", j$.time.temporal.u.f(1, 7)),
    DAY_OF_MONTH("DayOfMonth", j$.time.temporal.u.g(1, 28, 31), 0),
    DAY_OF_YEAR("DayOfYear", j$.time.temporal.u.g(1, 365, 366)),
    EPOCH_DAY("EpochDay", j$.time.temporal.u.f(-365243219162L, 365241780471L)),
    ALIGNED_WEEK_OF_MONTH("AlignedWeekOfMonth", j$.time.temporal.u.g(1, 4, 5)),
    ALIGNED_WEEK_OF_YEAR("AlignedWeekOfYear", j$.time.temporal.u.f(1, 53)),
    MONTH_OF_YEAR("MonthOfYear", j$.time.temporal.u.f(1, 12), 0),
    PROLEPTIC_MONTH("ProlepticMonth", j$.time.temporal.u.f(-11999999988L, 11999999999L)),
    YEAR_OF_ERA("YearOfEra", j$.time.temporal.u.g(1, 999999999, 1000000000)),
    YEAR("Year", j$.time.temporal.u.f(-999999999, 999999999), 0),
    ERA("Era", j$.time.temporal.u.f(0, 1), 0),
    INSTANT_SECONDS("InstantSeconds", j$.time.temporal.u.f(Long.MIN_VALUE, Long.MAX_VALUE)),
    OFFSET_SECONDS("OffsetSeconds", j$.time.temporal.u.f(-64800, 64800));


    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f25195a;

    /* renamed from: b, reason: collision with root package name */
    public final j$.time.temporal.u f25196b;

    @Override // j$.time.temporal.q
    public final /* synthetic */ j$.time.temporal.TemporalAccessor p(java.util.HashMap hashMap, j$.time.format.D d9, j$.time.format.E e9) {
        return null;
    }

    static {
        j$.time.temporal.b bVar = j$.time.temporal.b.NANOS;
    }

    a(java.lang.String str, j$.time.temporal.u uVar) {
        this.f25195a = str;
        this.f25196b = uVar;
    }

    a(java.lang.String str, j$.time.temporal.u uVar, int i9) {
        this.f25195a = str;
        this.f25196b = uVar;
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.u m() {
        return this.f25196b;
    }

    @Override // j$.time.temporal.q
    public final boolean A() {
        return ordinal() >= DAY_OF_WEEK.ordinal() && ordinal() <= ERA.ordinal();
    }

    public final boolean S() {
        return ordinal() < DAY_OF_WEEK.ordinal();
    }

    public final void R(long j9) {
        this.f25196b.b(j9, this);
    }

    @Override // j$.time.temporal.q
    public final boolean r(j$.time.temporal.TemporalAccessor temporalAccessor) {
        return temporalAccessor.f(this);
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.u w(j$.time.temporal.TemporalAccessor temporalAccessor) {
        return temporalAccessor.s(this);
    }

    @Override // j$.time.temporal.q
    public final long o(j$.time.temporal.TemporalAccessor temporalAccessor) {
        return temporalAccessor.w(this);
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.m s(j$.time.temporal.m mVar, long j9) {
        return mVar.d(j9, this);
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        return this.f25195a;
    }
}
