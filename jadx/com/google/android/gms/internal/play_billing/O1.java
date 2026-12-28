package com.google.android.gms.internal.play_billing;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O1 {

    /* renamed from: b, reason: collision with root package name */
    public static final O1 f15388b;

    /* renamed from: c, reason: collision with root package name */
    public static final O1 f15389c;

    /* renamed from: d, reason: collision with root package name */
    public static final O1 f15390d;

    /* renamed from: e, reason: collision with root package name */
    public static final O1 f15391e;

    /* renamed from: f, reason: collision with root package name */
    public static final O1 f15392f;

    /* renamed from: g, reason: collision with root package name */
    public static final O1 f15393g;

    /* renamed from: h, reason: collision with root package name */
    public static final O1 f15394h;

    /* renamed from: i, reason: collision with root package name */
    public static final O1 f15395i;

    /* renamed from: j, reason: collision with root package name */
    public static final O1 f15396j;

    /* renamed from: k, reason: collision with root package name */
    public static final O1 f15397k;

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ O1[] f15398l;

    /* renamed from: a, reason: collision with root package name */
    private final Class f15399a;

    static {
        O1 o12 = new O1("VOID", 0, Void.class, Void.class, null);
        f15388b = o12;
        Class cls = Integer.TYPE;
        O1 o13 = new O1("INT", 1, cls, Integer.class, 0);
        f15389c = o13;
        O1 o14 = new O1("LONG", 2, Long.TYPE, Long.class, 0L);
        f15390d = o14;
        O1 o15 = new O1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f15391e = o15;
        O1 o16 = new O1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f15392f = o16;
        O1 o17 = new O1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f15393g = o17;
        O1 o18 = new O1("STRING", 6, String.class, String.class, "");
        f15394h = o18;
        O1 o19 = new O1("BYTE_STRING", 7, AbstractC1178k1.class, AbstractC1178k1.class, AbstractC1178k1.f15514b);
        f15395i = o19;
        O1 o110 = new O1("ENUM", 8, cls, Integer.class, null);
        f15396j = o110;
        O1 o111 = new O1("MESSAGE", 9, Object.class, Object.class, null);
        f15397k = o111;
        f15398l = new O1[]{o12, o13, o14, o15, o16, o17, o18, o19, o110, o111};
    }

    private O1(String str, int i5, Class cls, Class cls2, Object obj) {
        this.f15399a = cls2;
    }

    public static O1[] values() {
        return (O1[]) f15398l.clone();
    }

    public final Class a() {
        return this.f15399a;
    }
}
