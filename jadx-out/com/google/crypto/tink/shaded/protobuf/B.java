package com.google.crypto.tink.shaded.protobuf;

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
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class B {

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21503d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21504e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21505f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21506g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21507h;

    /* renamed from: i, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21508i;

    /* renamed from: j, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21509j;

    /* renamed from: k, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21510k;

    /* renamed from: l, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21511l;

    /* renamed from: v, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.B f21512v;

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ com.google.crypto.tink.shaded.protobuf.B[] f21513w;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f21514a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f21515b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f21516c;

    static {
        com.google.crypto.tink.shaded.protobuf.B b9 = new com.google.crypto.tink.shaded.protobuf.B("VOID", 0, java.lang.Void.class, java.lang.Void.class, null);
        f21503d = b9;
        java.lang.Class cls = java.lang.Integer.TYPE;
        com.google.crypto.tink.shaded.protobuf.B b10 = new com.google.crypto.tink.shaded.protobuf.B("INT", 1, cls, java.lang.Integer.class, 0);
        f21504e = b10;
        com.google.crypto.tink.shaded.protobuf.B b11 = new com.google.crypto.tink.shaded.protobuf.B("LONG", 2, java.lang.Long.TYPE, java.lang.Long.class, 0L);
        f21505f = b11;
        com.google.crypto.tink.shaded.protobuf.B b12 = new com.google.crypto.tink.shaded.protobuf.B("FLOAT", 3, java.lang.Float.TYPE, java.lang.Float.class, java.lang.Float.valueOf(0.0f));
        f21506g = b12;
        com.google.crypto.tink.shaded.protobuf.B b13 = new com.google.crypto.tink.shaded.protobuf.B("DOUBLE", 4, java.lang.Double.TYPE, java.lang.Double.class, java.lang.Double.valueOf(0.0d));
        f21507h = b13;
        com.google.crypto.tink.shaded.protobuf.B b14 = new com.google.crypto.tink.shaded.protobuf.B("BOOLEAN", 5, java.lang.Boolean.TYPE, java.lang.Boolean.class, java.lang.Boolean.FALSE);
        f21508i = b14;
        com.google.crypto.tink.shaded.protobuf.B b15 = new com.google.crypto.tink.shaded.protobuf.B("STRING", 6, java.lang.String.class, java.lang.String.class, "");
        f21509j = b15;
        com.google.crypto.tink.shaded.protobuf.B b16 = new com.google.crypto.tink.shaded.protobuf.B("BYTE_STRING", 7, com.google.crypto.tink.shaded.protobuf.AbstractC1818h.class, com.google.crypto.tink.shaded.protobuf.AbstractC1818h.class, com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f21582b);
        f21510k = b16;
        com.google.crypto.tink.shaded.protobuf.B b17 = new com.google.crypto.tink.shaded.protobuf.B("ENUM", 8, cls, java.lang.Integer.class, null);
        f21511l = b17;
        com.google.crypto.tink.shaded.protobuf.B b18 = new com.google.crypto.tink.shaded.protobuf.B("MESSAGE", 9, java.lang.Object.class, java.lang.Object.class, null);
        f21512v = b18;
        f21513w = new com.google.crypto.tink.shaded.protobuf.B[]{b9, b10, b11, b12, b13, b14, b15, b16, b17, b18};
    }

    private B(java.lang.String str, int i9, java.lang.Class cls, java.lang.Class cls2, java.lang.Object obj) {
        this.f21514a = cls;
        this.f21515b = cls2;
        this.f21516c = obj;
    }

    public static com.google.crypto.tink.shaded.protobuf.B valueOf(java.lang.String str) {
        return (com.google.crypto.tink.shaded.protobuf.B) java.lang.Enum.valueOf(com.google.crypto.tink.shaded.protobuf.B.class, str);
    }

    public static com.google.crypto.tink.shaded.protobuf.B[] values() {
        return (com.google.crypto.tink.shaded.protobuf.B[]) f21513w.clone();
    }

    public java.lang.Class a() {
        return this.f21515b;
    }
}
