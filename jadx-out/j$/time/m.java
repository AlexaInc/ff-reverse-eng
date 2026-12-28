package j$.time;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class m implements j$.time.temporal.TemporalAccessor, j$.time.temporal.n {
    public static final j$.time.m APRIL;
    public static final j$.time.m AUGUST;
    public static final j$.time.m DECEMBER;
    public static final j$.time.m FEBRUARY;
    public static final j$.time.m JANUARY;
    public static final j$.time.m JULY;
    public static final j$.time.m JUNE;
    public static final j$.time.m MARCH;
    public static final j$.time.m MAY;
    public static final j$.time.m NOVEMBER;
    public static final j$.time.m OCTOBER;
    public static final j$.time.m SEPTEMBER;

    /* renamed from: a, reason: collision with root package name */
    public static final j$.time.m[] f25176a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j$.time.m[] f25177b;

    public static j$.time.m valueOf(java.lang.String str) {
        return (j$.time.m) java.lang.Enum.valueOf(j$.time.m.class, str);
    }

    public static j$.time.m[] values() {
        return (j$.time.m[]) f25177b.clone();
    }

    static {
        j$.time.m mVar = new j$.time.m("JANUARY", 0);
        JANUARY = mVar;
        j$.time.m mVar2 = new j$.time.m("FEBRUARY", 1);
        FEBRUARY = mVar2;
        j$.time.m mVar3 = new j$.time.m("MARCH", 2);
        MARCH = mVar3;
        j$.time.m mVar4 = new j$.time.m("APRIL", 3);
        APRIL = mVar4;
        j$.time.m mVar5 = new j$.time.m("MAY", 4);
        MAY = mVar5;
        j$.time.m mVar6 = new j$.time.m("JUNE", 5);
        JUNE = mVar6;
        j$.time.m mVar7 = new j$.time.m("JULY", 6);
        JULY = mVar7;
        j$.time.m mVar8 = new j$.time.m("AUGUST", 7);
        AUGUST = mVar8;
        j$.time.m mVar9 = new j$.time.m("SEPTEMBER", 8);
        SEPTEMBER = mVar9;
        j$.time.m mVar10 = new j$.time.m("OCTOBER", 9);
        OCTOBER = mVar10;
        j$.time.m mVar11 = new j$.time.m("NOVEMBER", 10);
        NOVEMBER = mVar11;
        j$.time.m mVar12 = new j$.time.m("DECEMBER", 11);
        DECEMBER = mVar12;
        f25177b = new j$.time.m[]{mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8, mVar9, mVar10, mVar11, mVar12};
        f25176a = values();
    }

    public static j$.time.m U(int i9) {
        if (i9 < 1 || i9 > 12) {
            throw new j$.time.b("Invalid value for MonthOfYear: " + i9);
        }
        return f25176a[i9 - 1];
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean f(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.MONTH_OF_YEAR : qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u s(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return qVar.m();
        }
        return j$.time.temporal.r.d(this, qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int p(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return getValue();
        }
        return j$.time.temporal.r.a(this, qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long w(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return getValue();
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.t(j$.time.c.a("Unsupported field: ", qVar));
        }
        return qVar.o(this);
    }

    public final int S(boolean z9) {
        int i9 = j$.time.l.f25175a[ordinal()];
        return i9 != 1 ? (i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5) ? 30 : 31 : z9 ? 29 : 28;
    }

    public final int T() {
        int i9 = j$.time.l.f25175a[ordinal()];
        if (i9 != 1) {
            return (i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5) ? 30 : 31;
        }
        return 29;
    }

    public final int R(boolean z9) {
        switch (j$.time.l.f25175a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z9 ? 1 : 0) + 91;
            case 3:
                return (z9 ? 1 : 0) + 152;
            case 4:
                return (z9 ? 1 : 0) + 244;
            case 5:
                return (z9 ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z9 ? 1 : 0) + 60;
            case 8:
                return (z9 ? 1 : 0) + 121;
            case 9:
                return (z9 ? 1 : 0) + 182;
            case 10:
                return (z9 ? 1 : 0) + 213;
            case 11:
                return (z9 ? 1 : 0) + 274;
            default:
                return (z9 ? 1 : 0) + 335;
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final java.lang.Object o(j$.time.z zVar) {
        if (zVar == j$.time.temporal.r.f25216b) {
            return j$.time.chrono.t.f25033c;
        }
        if (zVar == j$.time.temporal.r.f25217c) {
            return j$.time.temporal.b.MONTHS;
        }
        return j$.time.temporal.r.c(this, zVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m A(j$.time.temporal.m mVar) {
        if (!j$.com.android.tools.r8.a.M(mVar).equals(j$.time.chrono.t.f25033c)) {
            throw new j$.time.b("Adjustment only supported on ISO date-time");
        }
        return mVar.d(getValue(), j$.time.temporal.a.MONTH_OF_YEAR);
    }
}
