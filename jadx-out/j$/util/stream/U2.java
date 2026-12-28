package j$.util.stream;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISTINCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class U2 {
    public static final j$.util.stream.U2 DISTINCT;
    public static final j$.util.stream.U2 ORDERED;
    public static final j$.util.stream.U2 SHORT_CIRCUIT;
    public static final j$.util.stream.U2 SIZED;
    public static final j$.util.stream.U2 SORTED;

    /* renamed from: f, reason: collision with root package name */
    public static final int f25637f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f25638g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f25639h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f25640i;

    /* renamed from: j, reason: collision with root package name */
    public static final int f25641j;

    /* renamed from: k, reason: collision with root package name */
    public static final int f25642k;

    /* renamed from: l, reason: collision with root package name */
    public static final int f25643l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f25644m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f25645n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f25646o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f25647p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f25648q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f25649r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f25650s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f25651t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f25652u;

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ j$.util.stream.U2[] f25653v;

    /* renamed from: a, reason: collision with root package name */
    public final java.util.EnumMap f25654a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25655b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25656c;

    /* renamed from: d, reason: collision with root package name */
    public final int f25657d;

    /* renamed from: e, reason: collision with root package name */
    public final int f25658e;

    public static j$.util.stream.U2 valueOf(java.lang.String str) {
        return (j$.util.stream.U2) java.lang.Enum.valueOf(j$.util.stream.U2.class, str);
    }

    public static j$.util.stream.U2[] values() {
        return (j$.util.stream.U2[]) f25653v.clone();
    }

    static {
        j$.util.stream.T2 t22 = j$.util.stream.T2.SPLITERATOR;
        j$.util.C2150o s9 = s(t22);
        j$.util.stream.T2 t23 = j$.util.stream.T2.STREAM;
        s9.b(t23);
        j$.util.stream.T2 t24 = j$.util.stream.T2.OP;
        ((java.util.EnumMap) s9.f25458b).put((java.util.EnumMap) t24, (j$.util.stream.T2) 3);
        j$.util.stream.U2 u22 = new j$.util.stream.U2("DISTINCT", 0, 0, s9);
        DISTINCT = u22;
        j$.util.C2150o s10 = s(t22);
        s10.b(t23);
        ((java.util.EnumMap) s10.f25458b).put((java.util.EnumMap) t24, (j$.util.stream.T2) 3);
        j$.util.stream.U2 u23 = new j$.util.stream.U2("SORTED", 1, 1, s10);
        SORTED = u23;
        j$.util.C2150o s11 = s(t22);
        s11.b(t23);
        java.util.EnumMap enumMap = (java.util.EnumMap) s11.f25458b;
        enumMap.put((java.util.EnumMap) t24, (j$.util.stream.T2) 3);
        j$.util.stream.T2 t25 = j$.util.stream.T2.TERMINAL_OP;
        enumMap.put((java.util.EnumMap) t25, (j$.util.stream.T2) 2);
        j$.util.stream.T2 t26 = j$.util.stream.T2.UPSTREAM_TERMINAL_OP;
        enumMap.put((java.util.EnumMap) t26, (j$.util.stream.T2) 2);
        j$.util.stream.U2 u24 = new j$.util.stream.U2("ORDERED", 2, 2, s11);
        ORDERED = u24;
        j$.util.C2150o s12 = s(t22);
        s12.b(t23);
        ((java.util.EnumMap) s12.f25458b).put((java.util.EnumMap) t24, (j$.util.stream.T2) 2);
        j$.util.stream.U2 u25 = new j$.util.stream.U2("SIZED", 3, 3, s12);
        SIZED = u25;
        j$.util.C2150o s13 = s(t24);
        s13.b(t25);
        int i9 = 0;
        j$.util.stream.U2 u26 = new j$.util.stream.U2("SHORT_CIRCUIT", 4, 12, s13);
        SHORT_CIRCUIT = u26;
        f25653v = new j$.util.stream.U2[]{u22, u23, u24, u25, u26};
        f25637f = o(t22);
        f25638g = o(t23);
        f25639h = o(t24);
        o(t25);
        o(t26);
        for (j$.util.stream.U2 u27 : values()) {
            i9 |= u27.f25658e;
        }
        f25640i = i9;
        int i10 = f25638g;
        f25641j = i10;
        int i11 = i10 << 1;
        f25642k = i11;
        f25643l = i10 | i11;
        j$.util.stream.U2 u28 = DISTINCT;
        f25644m = u28.f25656c;
        f25645n = u28.f25657d;
        j$.util.stream.U2 u29 = SORTED;
        f25646o = u29.f25656c;
        f25647p = u29.f25657d;
        j$.util.stream.U2 u210 = ORDERED;
        f25648q = u210.f25656c;
        f25649r = u210.f25657d;
        j$.util.stream.U2 u211 = SIZED;
        f25650s = u211.f25656c;
        f25651t = u211.f25657d;
        f25652u = SHORT_CIRCUIT.f25656c;
    }

    public static j$.util.C2150o s(j$.util.stream.T2 t22) {
        j$.util.C2150o c2150o = new j$.util.C2150o(9, new java.util.EnumMap(j$.util.stream.T2.class));
        c2150o.b(t22);
        return c2150o;
    }

    public U2(java.lang.String str, int i9, int i10, j$.util.C2150o c2150o) {
        j$.util.stream.T2[] values = j$.util.stream.T2.values();
        int length = values.length;
        int i11 = 0;
        while (true) {
            java.util.EnumMap enumMap = (java.util.EnumMap) c2150o.f25458b;
            if (i11 < length) {
                j$.com.android.tools.r8.a.a0(enumMap, values[i11], 0);
                i11++;
            } else {
                this.f25654a = enumMap;
                int i12 = i10 * 2;
                this.f25655b = i12;
                this.f25656c = 1 << i12;
                this.f25657d = 2 << i12;
                this.f25658e = 3 << i12;
                return;
            }
        }
    }

    public final boolean r(int i9) {
        return (i9 & this.f25658e) == this.f25656c;
    }

    public static int o(j$.util.stream.T2 t22) {
        int i9 = 0;
        for (j$.util.stream.U2 u22 : values()) {
            i9 |= ((java.lang.Integer) u22.f25654a.get(t22)).intValue() << u22.f25655b;
        }
        return i9;
    }

    public static int m(int i9, int i10) {
        int i11;
        if (i9 == 0) {
            i11 = f25640i;
        } else {
            i11 = ~(((f25641j & i9) << 1) | i9 | ((f25642k & i9) >> 1));
        }
        return i9 | (i10 & i11);
    }

    public static int p(j$.util.Spliterator spliterator) {
        int characteristics = spliterator.characteristics();
        int i9 = characteristics & 4;
        int i10 = f25637f;
        return (i9 == 0 || spliterator.getComparator() == null) ? characteristics & i10 : characteristics & i10 & (-5);
    }
}
