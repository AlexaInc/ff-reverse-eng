package androidx.datastore.preferences.protobuf;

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
/* renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC0493w {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0493w f6721d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0493w f6722e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC0493w f6723f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC0493w f6724g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC0493w f6725h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC0493w f6726i;

    /* renamed from: j, reason: collision with root package name */
    public static final EnumC0493w f6727j;

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC0493w f6728k;

    /* renamed from: l, reason: collision with root package name */
    public static final EnumC0493w f6729l;

    /* renamed from: v, reason: collision with root package name */
    public static final EnumC0493w f6730v;

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumC0493w[] f6731w;

    /* renamed from: a, reason: collision with root package name */
    private final Class f6732a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f6733b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f6734c;

    static {
        EnumC0493w enumC0493w = new EnumC0493w("VOID", 0, Void.class, Void.class, null);
        f6721d = enumC0493w;
        Class cls = Integer.TYPE;
        EnumC0493w enumC0493w2 = new EnumC0493w("INT", 1, cls, Integer.class, 0);
        f6722e = enumC0493w2;
        EnumC0493w enumC0493w3 = new EnumC0493w("LONG", 2, Long.TYPE, Long.class, 0L);
        f6723f = enumC0493w3;
        EnumC0493w enumC0493w4 = new EnumC0493w("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f6724g = enumC0493w4;
        EnumC0493w enumC0493w5 = new EnumC0493w("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f6725h = enumC0493w5;
        EnumC0493w enumC0493w6 = new EnumC0493w("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f6726i = enumC0493w6;
        EnumC0493w enumC0493w7 = new EnumC0493w("STRING", 6, String.class, String.class, "");
        f6727j = enumC0493w7;
        EnumC0493w enumC0493w8 = new EnumC0493w("BYTE_STRING", 7, AbstractC0477f.class, AbstractC0477f.class, AbstractC0477f.f6500b);
        f6728k = enumC0493w8;
        EnumC0493w enumC0493w9 = new EnumC0493w("ENUM", 8, cls, Integer.class, null);
        f6729l = enumC0493w9;
        EnumC0493w enumC0493w10 = new EnumC0493w("MESSAGE", 9, Object.class, Object.class, null);
        f6730v = enumC0493w10;
        f6731w = new EnumC0493w[]{enumC0493w, enumC0493w2, enumC0493w3, enumC0493w4, enumC0493w5, enumC0493w6, enumC0493w7, enumC0493w8, enumC0493w9, enumC0493w10};
    }

    private EnumC0493w(String str, int i5, Class cls, Class cls2, Object obj) {
        this.f6732a = cls;
        this.f6733b = cls2;
        this.f6734c = obj;
    }

    public static EnumC0493w valueOf(String str) {
        return (EnumC0493w) Enum.valueOf(EnumC0493w.class, str);
    }

    public static EnumC0493w[] values() {
        return (EnumC0493w[]) f6731w.clone();
    }

    public Class a() {
        return this.f6733b;
    }
}
