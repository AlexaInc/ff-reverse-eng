package j$.time.temporal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class h implements j$.time.temporal.q {
    public static final j$.time.temporal.h DAY_OF_QUARTER;
    public static final j$.time.temporal.h QUARTER_OF_YEAR;
    public static final j$.time.temporal.h WEEK_BASED_YEAR;
    public static final j$.time.temporal.h WEEK_OF_WEEK_BASED_YEAR;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f25200a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j$.time.temporal.h[] f25201b;

    @Override // j$.time.temporal.q
    public final boolean A() {
        return true;
    }

    public /* synthetic */ j$.time.temporal.TemporalAccessor p(java.util.HashMap hashMap, j$.time.format.D d9, j$.time.format.E e9) {
        return null;
    }

    public static j$.time.temporal.h valueOf(java.lang.String str) {
        return (j$.time.temporal.h) java.lang.Enum.valueOf(j$.time.temporal.h.class, str);
    }

    public static j$.time.temporal.h[] values() {
        return (j$.time.temporal.h[]) f25201b.clone();
    }

    static {
        j$.time.temporal.h hVar = new j$.time.temporal.h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final j$.time.temporal.u m() {
                return j$.time.temporal.u.g(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.q
            public final boolean r(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(j$.time.temporal.a.DAY_OF_YEAR) || !temporalAccessor.f(j$.time.temporal.a.MONTH_OF_YEAR) || !temporalAccessor.f(j$.time.temporal.a.YEAR)) {
                    return false;
                }
                j$.time.temporal.h hVar2 = j$.time.temporal.j.f25204a;
                return j$.com.android.tools.r8.a.M(temporalAccessor).equals(j$.time.chrono.t.f25033c);
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.u w(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new j$.time.temporal.t("Unsupported field: DayOfQuarter");
                }
                long w9 = temporalAccessor.w(j$.time.temporal.h.QUARTER_OF_YEAR);
                if (w9 == 1) {
                    return j$.time.chrono.t.f25033c.O(temporalAccessor.w(j$.time.temporal.a.YEAR)) ? j$.time.temporal.u.f(1L, 91L) : j$.time.temporal.u.f(1L, 90L);
                }
                if (w9 == 2) {
                    return j$.time.temporal.u.f(1L, 91L);
                }
                if (w9 == 3 || w9 == 4) {
                    return j$.time.temporal.u.f(1L, 92L);
                }
                return m();
            }

            @Override // j$.time.temporal.q
            public final long o(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new j$.time.temporal.t("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.p(j$.time.temporal.a.DAY_OF_YEAR) - j$.time.temporal.h.f25200a[((temporalAccessor.p(j$.time.temporal.a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.t.f25033c.O(temporalAccessor.w(j$.time.temporal.a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.m s(j$.time.temporal.m mVar, long j9) {
                long o9 = o(mVar);
                m().b(j9, this);
                j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_YEAR;
                return mVar.d((j9 - o9) + mVar.w(aVar), aVar);
            }

            @Override // j$.time.temporal.h, j$.time.temporal.q
            public final j$.time.temporal.TemporalAccessor p(java.util.HashMap hashMap, j$.time.format.D d9, j$.time.format.E e9) {
                j$.time.h hVar2;
                long j9;
                j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
                java.lang.Long l9 = (java.lang.Long) hashMap.get(aVar);
                j$.time.temporal.q qVar = j$.time.temporal.h.QUARTER_OF_YEAR;
                java.lang.Long l10 = (java.lang.Long) hashMap.get(qVar);
                if (l9 == null || l10 == null) {
                    return null;
                }
                int a9 = aVar.f25196b.a(l9.longValue(), aVar);
                long longValue = ((java.lang.Long) hashMap.get(j$.time.temporal.h.DAY_OF_QUARTER)).longValue();
                j$.time.temporal.h hVar3 = j$.time.temporal.j.f25204a;
                if (!j$.com.android.tools.r8.a.M(d9).equals(j$.time.chrono.t.f25033c)) {
                    throw new j$.time.b("Resolve requires IsoChronology");
                }
                if (e9 == j$.time.format.E.LENIENT) {
                    hVar2 = j$.time.h.b0(a9, 1, 1).g0(j$.com.android.tools.r8.a.V(j$.com.android.tools.r8.a.W(l10.longValue(), 1L), 3));
                    j9 = j$.com.android.tools.r8.a.W(longValue, 1L);
                } else {
                    j$.time.h b02 = j$.time.h.b0(a9, ((qVar.m().a(l10.longValue(), qVar) - 1) * 3) + 1, 1);
                    if (longValue < 1 || longValue > 90) {
                        if (e9 == j$.time.format.E.STRICT) {
                            w(b02).b(longValue, this);
                        } else {
                            m().b(longValue, this);
                        }
                    }
                    hVar2 = b02;
                    j9 = longValue - 1;
                }
                hashMap.remove(this);
                hashMap.remove(aVar);
                hashMap.remove(qVar);
                return hVar2.f0(j9);
            }

            @Override // java.lang.Enum
            public final java.lang.String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = hVar;
        j$.time.temporal.h hVar2 = new j$.time.temporal.h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final j$.time.temporal.u m() {
                return j$.time.temporal.u.f(1L, 4L);
            }

            @Override // j$.time.temporal.q
            public final boolean r(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(j$.time.temporal.a.MONTH_OF_YEAR)) {
                    return false;
                }
                j$.time.temporal.h hVar3 = j$.time.temporal.j.f25204a;
                return j$.com.android.tools.r8.a.M(temporalAccessor).equals(j$.time.chrono.t.f25033c);
            }

            @Override // j$.time.temporal.q
            public final long o(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new j$.time.temporal.t("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.w(j$.time.temporal.a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.u w(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new j$.time.temporal.t("Unsupported field: QuarterOfYear");
                }
                return m();
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.m s(j$.time.temporal.m mVar, long j9) {
                long o9 = o(mVar);
                m().b(j9, this);
                j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
                return mVar.d(((j9 - o9) * 3) + mVar.w(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final java.lang.String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = hVar2;
        j$.time.temporal.h hVar3 = new j$.time.temporal.h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final j$.time.temporal.u m() {
                return j$.time.temporal.u.g(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.q
            public final boolean r(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(j$.time.temporal.a.EPOCH_DAY)) {
                    return false;
                }
                j$.time.temporal.h hVar4 = j$.time.temporal.j.f25204a;
                return j$.com.android.tools.r8.a.M(temporalAccessor).equals(j$.time.chrono.t.f25033c);
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.u w(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (r(temporalAccessor)) {
                    return j$.time.temporal.h.U(j$.time.h.T(temporalAccessor));
                }
                throw new j$.time.temporal.t("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final long o(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new j$.time.temporal.t("Unsupported field: WeekOfWeekBasedYear");
                }
                return j$.time.temporal.h.R(j$.time.h.T(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.m s(j$.time.temporal.m mVar, long j9) {
                m().b(j9, this);
                return mVar.e(j$.com.android.tools.r8.a.W(j9, o(mVar)), j$.time.temporal.b.WEEKS);
            }

            @Override // j$.time.temporal.h, j$.time.temporal.q
            public final j$.time.temporal.TemporalAccessor p(java.util.HashMap hashMap, j$.time.format.D d9, j$.time.format.E e9) {
                j$.time.h d10;
                long j9;
                long j10;
                j$.time.temporal.q qVar = j$.time.temporal.h.WEEK_BASED_YEAR;
                java.lang.Long l9 = (java.lang.Long) hashMap.get(qVar);
                j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_WEEK;
                java.lang.Long l10 = (java.lang.Long) hashMap.get(aVar);
                if (l9 == null || l10 == null) {
                    return null;
                }
                int a9 = qVar.m().a(l9.longValue(), qVar);
                long longValue = ((java.lang.Long) hashMap.get(j$.time.temporal.h.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                j$.time.temporal.h hVar4 = j$.time.temporal.j.f25204a;
                if (!j$.com.android.tools.r8.a.M(d9).equals(j$.time.chrono.t.f25033c)) {
                    throw new j$.time.b("Resolve requires IsoChronology");
                }
                j$.time.h b02 = j$.time.h.b0(a9, 1, 4);
                if (e9 == j$.time.format.E.LENIENT) {
                    long longValue2 = l10.longValue();
                    if (longValue2 > 7) {
                        long j11 = longValue2 - 1;
                        j9 = 1;
                        b02 = b02.h0(j11 / 7);
                        j10 = j11 % 7;
                    } else {
                        j9 = 1;
                        if (longValue2 < 1) {
                            b02 = b02.h0(j$.com.android.tools.r8.a.W(longValue2, 7L) / 7);
                            j10 = (longValue2 + 6) % 7;
                        }
                        d10 = b02.h0(j$.com.android.tools.r8.a.W(longValue, j9)).d(longValue2, aVar);
                    }
                    longValue2 = j10 + j9;
                    d10 = b02.h0(j$.com.android.tools.r8.a.W(longValue, j9)).d(longValue2, aVar);
                } else {
                    int a10 = aVar.f25196b.a(l10.longValue(), aVar);
                    if (longValue < 1 || longValue > 52) {
                        if (e9 == j$.time.format.E.STRICT) {
                            j$.time.temporal.h.U(b02).b(longValue, this);
                        } else {
                            m().b(longValue, this);
                        }
                    }
                    d10 = b02.h0(longValue - 1).d(a10, aVar);
                }
                hashMap.remove(this);
                hashMap.remove(qVar);
                hashMap.remove(aVar);
                return d10;
            }

            @Override // java.lang.Enum
            public final java.lang.String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        j$.time.temporal.h hVar4 = new j$.time.temporal.h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.q
            public final j$.time.temporal.u m() {
                return j$.time.temporal.a.YEAR.f25196b;
            }

            @Override // j$.time.temporal.q
            public final boolean r(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.f(j$.time.temporal.a.EPOCH_DAY)) {
                    return false;
                }
                j$.time.temporal.h hVar5 = j$.time.temporal.j.f25204a;
                return j$.com.android.tools.r8.a.M(temporalAccessor).equals(j$.time.chrono.t.f25033c);
            }

            @Override // j$.time.temporal.q
            public final long o(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (r(temporalAccessor)) {
                    return j$.time.temporal.h.S(j$.time.h.T(temporalAccessor));
                }
                throw new j$.time.temporal.t("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.u w(j$.time.temporal.TemporalAccessor temporalAccessor) {
                if (!r(temporalAccessor)) {
                    throw new j$.time.temporal.t("Unsupported field: WeekBasedYear");
                }
                return m();
            }

            @Override // j$.time.temporal.q
            public final j$.time.temporal.m s(j$.time.temporal.m mVar, long j9) {
                if (!r(mVar)) {
                    throw new j$.time.temporal.t("Unsupported field: WeekBasedYear");
                }
                int a9 = j$.time.temporal.a.YEAR.f25196b.a(j9, j$.time.temporal.h.WEEK_BASED_YEAR);
                j$.time.h T8 = j$.time.h.T(mVar);
                int p9 = T8.p(j$.time.temporal.a.DAY_OF_WEEK);
                int R8 = j$.time.temporal.h.R(T8);
                if (R8 == 53 && j$.time.temporal.h.T(a9) == 52) {
                    R8 = 52;
                }
                return mVar.r(j$.time.h.b0(a9, 1, 4).f0(((R8 - 1) * 7) + (p9 - r6.p(r0))));
            }

            @Override // java.lang.Enum
            public final java.lang.String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = hVar4;
        f25201b = new j$.time.temporal.h[]{hVar, hVar2, hVar3, hVar4};
        f25200a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static j$.time.temporal.u U(j$.time.h hVar) {
        return j$.time.temporal.u.f(1L, T(S(hVar)));
    }

    public static int T(int i9) {
        j$.time.h b02 = j$.time.h.b0(i9, 1, 1);
        if (b02.V() != j$.time.d.THURSDAY) {
            return (b02.V() == j$.time.d.WEDNESDAY && b02.G()) ? 53 : 52;
        }
        return 53;
    }

    public static int R(j$.time.h hVar) {
        int ordinal = hVar.V().ordinal();
        int W8 = hVar.W() - 1;
        int i9 = (3 - ordinal) + W8;
        int i10 = i9 - ((i9 / 7) * 7);
        int i11 = i10 - 3;
        if (i11 < -3) {
            i11 = i10 + 4;
        }
        if (W8 >= i11) {
            int i12 = ((W8 - i11) / 7) + 1;
            if (i12 != 53 || i11 == -3 || (i11 == -2 && hVar.G())) {
                return i12;
            }
            return 1;
        }
        if (hVar.W() != 180) {
            hVar = j$.time.h.d0(hVar.f25161a, 180);
        }
        return (int) U(hVar.i0(-1L)).f25225d;
    }

    public static int S(j$.time.h hVar) {
        int i9 = hVar.f25161a;
        int W8 = hVar.W();
        if (W8 <= 3) {
            return W8 - hVar.V().ordinal() < -2 ? i9 - 1 : i9;
        }
        if (W8 >= 363) {
            return ((W8 - 363) - (hVar.G() ? 1 : 0)) - hVar.V().ordinal() >= 0 ? i9 + 1 : i9;
        }
        return i9;
    }
}
