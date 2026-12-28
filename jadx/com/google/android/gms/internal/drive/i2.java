package com.google.android.gms.internal.drive;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i2 {

    /* renamed from: W0, reason: collision with root package name */
    public static final i2 f13990W0;

    /* renamed from: X, reason: collision with root package name */
    public static final i2 f13991X;

    /* renamed from: X0, reason: collision with root package name */
    private static final /* synthetic */ i2[] f13992X0;

    /* renamed from: Y, reason: collision with root package name */
    public static final i2 f13993Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final i2 f13994Z;

    /* renamed from: c, reason: collision with root package name */
    public static final i2 f13995c;

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f13996d;

    /* renamed from: e, reason: collision with root package name */
    public static final i2 f13997e;

    /* renamed from: f, reason: collision with root package name */
    public static final i2 f13998f;

    /* renamed from: g, reason: collision with root package name */
    public static final i2 f13999g;

    /* renamed from: h, reason: collision with root package name */
    public static final i2 f14000h;

    /* renamed from: i, reason: collision with root package name */
    public static final i2 f14001i;

    /* renamed from: j, reason: collision with root package name */
    public static final i2 f14002j;

    /* renamed from: k, reason: collision with root package name */
    public static final i2 f14003k;

    /* renamed from: l, reason: collision with root package name */
    public static final i2 f14004l;

    /* renamed from: v, reason: collision with root package name */
    public static final i2 f14005v;

    /* renamed from: w, reason: collision with root package name */
    public static final i2 f14006w;

    /* renamed from: x, reason: collision with root package name */
    public static final i2 f14007x;

    /* renamed from: y, reason: collision with root package name */
    public static final i2 f14008y;

    /* renamed from: a, reason: collision with root package name */
    private final n2 f14009a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14010b;

    static {
        i2 i2Var = new i2("DOUBLE", 0, n2.DOUBLE, 1);
        f13995c = i2Var;
        i2 i2Var2 = new i2("FLOAT", 1, n2.FLOAT, 5);
        f13996d = i2Var2;
        n2 n2Var = n2.LONG;
        final int i5 = 2;
        i2 i2Var3 = new i2("INT64", 2, n2Var, 0);
        f13997e = i2Var3;
        final int i6 = 3;
        i2 i2Var4 = new i2("UINT64", 3, n2Var, 0);
        f13998f = i2Var4;
        n2 n2Var2 = n2.INT;
        i2 i2Var5 = new i2("INT32", 4, n2Var2, 0);
        f13999g = i2Var5;
        i2 i2Var6 = new i2("FIXED64", 5, n2Var, 1);
        f14000h = i2Var6;
        i2 i2Var7 = new i2("FIXED32", 6, n2Var2, 5);
        f14001i = i2Var7;
        i2 i2Var8 = new i2("BOOL", 7, n2.BOOLEAN, 0);
        f14002j = i2Var8;
        final int i7 = 8;
        final n2 n2Var3 = n2.STRING;
        final String str = "STRING";
        i2 i2Var9 = new i2(str, i7, n2Var3, i5) { // from class: com.google.android.gms.internal.drive.j2
            {
                int i8 = 2;
                int i9 = 8;
            }
        };
        f14003k = i2Var9;
        final n2 n2Var4 = n2.MESSAGE;
        final String str2 = "GROUP";
        final int i8 = 9;
        i2 i2Var10 = new i2(str2, i8, n2Var4, i6) { // from class: com.google.android.gms.internal.drive.k2
            {
                int i9 = 3;
                int i10 = 9;
            }
        };
        f14004l = i2Var10;
        final String str3 = "MESSAGE";
        final int i9 = 10;
        final int i10 = 2;
        i2 i2Var11 = new i2(str3, i9, n2Var4, i10) { // from class: com.google.android.gms.internal.drive.l2
            {
                int i11 = 2;
                int i12 = 10;
            }
        };
        f14005v = i2Var11;
        final int i11 = 11;
        final n2 n2Var5 = n2.BYTE_STRING;
        final String str4 = "BYTES";
        i2 i2Var12 = new i2(str4, i11, n2Var5, i10) { // from class: com.google.android.gms.internal.drive.m2
            {
                int i12 = 2;
                int i13 = 11;
            }
        };
        f14006w = i2Var12;
        i2 i2Var13 = new i2("UINT32", 12, n2Var2, 0);
        f14007x = i2Var13;
        i2 i2Var14 = new i2("ENUM", 13, n2.ENUM, 0);
        f14008y = i2Var14;
        i2 i2Var15 = new i2("SFIXED32", 14, n2Var2, 5);
        f13991X = i2Var15;
        i2 i2Var16 = new i2("SFIXED64", 15, n2Var, 1);
        f13993Y = i2Var16;
        i2 i2Var17 = new i2("SINT32", 16, n2Var2, 0);
        f13994Z = i2Var17;
        i2 i2Var18 = new i2("SINT64", 17, n2Var, 0);
        f13990W0 = i2Var18;
        f13992X0 = new i2[]{i2Var, i2Var2, i2Var3, i2Var4, i2Var5, i2Var6, i2Var7, i2Var8, i2Var9, i2Var10, i2Var11, i2Var12, i2Var13, i2Var14, i2Var15, i2Var16, i2Var17, i2Var18};
    }

    private i2(String str, int i5, n2 n2Var, int i6) {
        this.f14009a = n2Var;
        this.f14010b = i6;
    }

    public static i2[] values() {
        return (i2[]) f13992X0.clone();
    }

    public final n2 a() {
        return this.f14009a;
    }
}
