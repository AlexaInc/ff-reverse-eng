package j$.time.temporal;

/* loaded from: /home/user/ff_apk/classes2.dex */
public enum k implements j$.time.temporal.q {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* renamed from: a, reason: collision with root package name */
    public final transient java.lang.String f25209a;

    /* renamed from: b, reason: collision with root package name */
    public final transient j$.time.temporal.u f25210b;

    /* renamed from: c, reason: collision with root package name */
    public final transient long f25211c;

    @Override // j$.time.temporal.q
    public final boolean A() {
        return true;
    }

    static {
        j$.time.temporal.b bVar = j$.time.temporal.b.NANOS;
    }

    k(java.lang.String str, long j9) {
        this.f25209a = str;
        this.f25210b = j$.time.temporal.u.f((-365243219162L) + j9, 365241780471L + j9);
        this.f25211c = j9;
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.u m() {
        return this.f25210b;
    }

    @Override // j$.time.temporal.q
    public final boolean r(j$.time.temporal.TemporalAccessor temporalAccessor) {
        return temporalAccessor.f(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.u w(j$.time.temporal.TemporalAccessor temporalAccessor) {
        if (temporalAccessor.f(j$.time.temporal.a.EPOCH_DAY)) {
            return this.f25210b;
        }
        throw new j$.time.b("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.q
    public final long o(j$.time.temporal.TemporalAccessor temporalAccessor) {
        return temporalAccessor.w(j$.time.temporal.a.EPOCH_DAY) + this.f25211c;
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.m s(j$.time.temporal.m mVar, long j9) {
        if (!this.f25210b.e(j9)) {
            throw new j$.time.b("Invalid value: " + this.f25209a + " " + j9);
        }
        return mVar.d(j$.com.android.tools.r8.a.W(j9, this.f25211c), j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final j$.time.temporal.TemporalAccessor p(java.util.HashMap hashMap, j$.time.format.D d9, j$.time.format.E e9) {
        long longValue = ((java.lang.Long) hashMap.remove(this)).longValue();
        j$.time.chrono.m M9 = j$.com.android.tools.r8.a.M(d9);
        j$.time.format.E e10 = j$.time.format.E.LENIENT;
        long j9 = this.f25211c;
        if (e9 == e10) {
            return M9.k(j$.com.android.tools.r8.a.W(longValue, j9));
        }
        this.f25210b.b(longValue, this);
        return M9.k(longValue - j9);
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        return this.f25209a;
    }
}
