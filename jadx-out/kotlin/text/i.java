package kotlin.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final kotlin.text.i f27435c = new kotlin.text.i("IGNORE_CASE", 0, 2, 0, 2, null);

    /* renamed from: d, reason: collision with root package name */
    public static final kotlin.text.i f27436d = new kotlin.text.i("MULTILINE", 1, 8, 0, 2, null);

    /* renamed from: e, reason: collision with root package name */
    public static final kotlin.text.i f27437e = new kotlin.text.i("LITERAL", 2, 16, 0, 2, null);

    /* renamed from: f, reason: collision with root package name */
    public static final kotlin.text.i f27438f = new kotlin.text.i("UNIX_LINES", 3, 1, 0, 2, null);

    /* renamed from: g, reason: collision with root package name */
    public static final kotlin.text.i f27439g = new kotlin.text.i("COMMENTS", 4, 4, 0, 2, null);

    /* renamed from: h, reason: collision with root package name */
    public static final kotlin.text.i f27440h = new kotlin.text.i("DOT_MATCHES_ALL", 5, 32, 0, 2, null);

    /* renamed from: i, reason: collision with root package name */
    public static final kotlin.text.i f27441i = new kotlin.text.i("CANON_EQ", 6, 128, 0, 2, null);

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ kotlin.text.i[] f27442j;

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f27443k;

    /* renamed from: a, reason: collision with root package name */
    private final int f27444a;

    /* renamed from: b, reason: collision with root package name */
    private final int f27445b;

    static {
        kotlin.text.i[] a9 = a();
        f27442j = a9;
        f27443k = y7.AbstractC3489b.a(a9);
    }

    private i(java.lang.String str, int i9, int i10, int i11) {
        this.f27444a = i10;
        this.f27445b = i11;
    }

    private static final /* synthetic */ kotlin.text.i[] a() {
        return new kotlin.text.i[]{f27435c, f27436d, f27437e, f27438f, f27439g, f27440h, f27441i};
    }

    public static kotlin.text.i valueOf(java.lang.String str) {
        return (kotlin.text.i) java.lang.Enum.valueOf(kotlin.text.i.class, str);
    }

    public static kotlin.text.i[] values() {
        return (kotlin.text.i[]) f27442j.clone();
    }

    public int b() {
        return this.f27444a;
    }

    /* synthetic */ i(java.lang.String str, int i9, int i10, int i11, int i12, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i9, i10, (i12 & 2) != 0 ? i10 : i11);
    }
}
