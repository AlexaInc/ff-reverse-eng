package com.google.android.gms.internal.measurement;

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
/* renamed from: com.google.android.gms.internal.measurement.j5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC0992j5 {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0992j5 f14678b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0992j5 f14679c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0992j5 f14680d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0992j5 f14681e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC0992j5 f14682f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC0992j5 f14683g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC0992j5 f14684h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC0992j5 f14685i;

    /* renamed from: j, reason: collision with root package name */
    public static final EnumC0992j5 f14686j;

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC0992j5 f14687k;

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ EnumC0992j5[] f14688l;

    /* renamed from: a, reason: collision with root package name */
    private final Class f14689a;

    static {
        EnumC0992j5 enumC0992j5 = new EnumC0992j5("VOID", 0, Void.class, Void.class, null);
        f14678b = enumC0992j5;
        Class cls = Integer.TYPE;
        EnumC0992j5 enumC0992j52 = new EnumC0992j5("INT", 1, cls, Integer.class, 0);
        f14679c = enumC0992j52;
        EnumC0992j5 enumC0992j53 = new EnumC0992j5("LONG", 2, Long.TYPE, Long.class, 0L);
        f14680d = enumC0992j53;
        EnumC0992j5 enumC0992j54 = new EnumC0992j5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f14681e = enumC0992j54;
        EnumC0992j5 enumC0992j55 = new EnumC0992j5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f14682f = enumC0992j55;
        EnumC0992j5 enumC0992j56 = new EnumC0992j5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f14683g = enumC0992j56;
        EnumC0992j5 enumC0992j57 = new EnumC0992j5("STRING", 6, String.class, String.class, "");
        f14684h = enumC0992j57;
        EnumC0992j5 enumC0992j58 = new EnumC0992j5("BYTE_STRING", 7, E4.class, E4.class, E4.f14257b);
        f14685i = enumC0992j58;
        EnumC0992j5 enumC0992j59 = new EnumC0992j5("ENUM", 8, cls, Integer.class, null);
        f14686j = enumC0992j59;
        EnumC0992j5 enumC0992j510 = new EnumC0992j5("MESSAGE", 9, Object.class, Object.class, null);
        f14687k = enumC0992j510;
        f14688l = new EnumC0992j5[]{enumC0992j5, enumC0992j52, enumC0992j53, enumC0992j54, enumC0992j55, enumC0992j56, enumC0992j57, enumC0992j58, enumC0992j59, enumC0992j510};
    }

    private EnumC0992j5(String str, int i5, Class cls, Class cls2, Object obj) {
        this.f14689a = cls2;
    }

    public static EnumC0992j5[] values() {
        return (EnumC0992j5[]) f14688l.clone();
    }

    public final Class a() {
        return this.f14689a;
    }
}
