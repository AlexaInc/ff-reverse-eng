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
public final class Y0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Y0 f13925d;

    /* renamed from: e, reason: collision with root package name */
    public static final Y0 f13926e;

    /* renamed from: f, reason: collision with root package name */
    public static final Y0 f13927f;

    /* renamed from: g, reason: collision with root package name */
    public static final Y0 f13928g;

    /* renamed from: h, reason: collision with root package name */
    public static final Y0 f13929h;

    /* renamed from: i, reason: collision with root package name */
    public static final Y0 f13930i;

    /* renamed from: j, reason: collision with root package name */
    public static final Y0 f13931j;

    /* renamed from: k, reason: collision with root package name */
    public static final Y0 f13932k;

    /* renamed from: l, reason: collision with root package name */
    public static final Y0 f13933l;

    /* renamed from: v, reason: collision with root package name */
    public static final Y0 f13934v;

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ Y0[] f13935w;

    /* renamed from: a, reason: collision with root package name */
    private final Class f13936a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f13937b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f13938c;

    static {
        Y0 y02 = new Y0("VOID", 0, Void.class, Void.class, null);
        f13925d = y02;
        Class cls = Integer.TYPE;
        Y0 y03 = new Y0("INT", 1, cls, Integer.class, 0);
        f13926e = y03;
        Y0 y04 = new Y0("LONG", 2, Long.TYPE, Long.class, 0L);
        f13927f = y04;
        Y0 y05 = new Y0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f13928g = y05;
        Y0 y06 = new Y0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f13929h = y06;
        Y0 y07 = new Y0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f13930i = y07;
        Y0 y08 = new Y0("STRING", 6, String.class, String.class, "");
        f13931j = y08;
        Y0 y09 = new Y0("BYTE_STRING", 7, AbstractC0874p0.class, AbstractC0874p0.class, AbstractC0874p0.f14029b);
        f13932k = y09;
        Y0 y010 = new Y0("ENUM", 8, cls, Integer.class, null);
        f13933l = y010;
        Y0 y011 = new Y0("MESSAGE", 9, Object.class, Object.class, null);
        f13934v = y011;
        f13935w = new Y0[]{y02, y03, y04, y05, y06, y07, y08, y09, y010, y011};
    }

    private Y0(String str, int i5, Class cls, Class cls2, Object obj) {
        this.f13936a = cls;
        this.f13937b = cls2;
        this.f13938c = obj;
    }

    public static Y0[] values() {
        return (Y0[]) f13935w.clone();
    }

    public final Class a() {
        return this.f13937b;
    }
}
