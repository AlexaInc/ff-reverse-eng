package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final U1.o f4913b = new U1.o("URL", 0, "endpoint");

    /* renamed from: c, reason: collision with root package name */
    public static final U1.o f4914c = new U1.o("ENABLED", 1, "is_enabled");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.o f4915d = new U1.o("DATASETID", 2, "dataset_id");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.o f4916e = new U1.o("ACCESSKEY", 3, "access_key");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ U1.o[] f4917f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4918g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4919a;

    static {
        U1.o[] a9 = a();
        f4917f = a9;
        f4918g = y7.AbstractC3489b.a(a9);
    }

    private o(java.lang.String str, int i9, java.lang.String str2) {
        this.f4919a = str2;
    }

    private static final /* synthetic */ U1.o[] a() {
        return new U1.o[]{f4913b, f4914c, f4915d, f4916e};
    }

    public static U1.o valueOf(java.lang.String str) {
        return (U1.o) java.lang.Enum.valueOf(U1.o.class, str);
    }

    public static U1.o[] values() {
        return (U1.o[]) f4917f.clone();
    }

    public final java.lang.String b() {
        return this.f4919a;
    }
}
