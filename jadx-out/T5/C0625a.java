package T5;

/* renamed from: T5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0625a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4461a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4462b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f4463c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f4464d;

    /* renamed from: e, reason: collision with root package name */
    private final T5.s f4465e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f4466f;

    public C0625a(java.lang.String packageName, java.lang.String versionName, java.lang.String appBuildVersion, java.lang.String deviceManufacturer, T5.s currentProcessDetails, java.util.List appProcessDetails) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(versionName, "versionName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f4461a = packageName;
        this.f4462b = versionName;
        this.f4463c = appBuildVersion;
        this.f4464d = deviceManufacturer;
        this.f4465e = currentProcessDetails;
        this.f4466f = appProcessDetails;
    }

    public final java.lang.String a() {
        return this.f4463c;
    }

    public final java.util.List b() {
        return this.f4466f;
    }

    public final T5.s c() {
        return this.f4465e;
    }

    public final java.lang.String d() {
        return this.f4464d;
    }

    public final java.lang.String e() {
        return this.f4461a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.C0625a)) {
            return false;
        }
        T5.C0625a c0625a = (T5.C0625a) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f4461a, c0625a.f4461a) && kotlin.jvm.internal.Intrinsics.a(this.f4462b, c0625a.f4462b) && kotlin.jvm.internal.Intrinsics.a(this.f4463c, c0625a.f4463c) && kotlin.jvm.internal.Intrinsics.a(this.f4464d, c0625a.f4464d) && kotlin.jvm.internal.Intrinsics.a(this.f4465e, c0625a.f4465e) && kotlin.jvm.internal.Intrinsics.a(this.f4466f, c0625a.f4466f);
    }

    public final java.lang.String f() {
        return this.f4462b;
    }

    public int hashCode() {
        return (((((((((this.f4461a.hashCode() * 31) + this.f4462b.hashCode()) * 31) + this.f4463c.hashCode()) * 31) + this.f4464d.hashCode()) * 31) + this.f4465e.hashCode()) * 31) + this.f4466f.hashCode();
    }

    public java.lang.String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f4461a + ", versionName=" + this.f4462b + ", appBuildVersion=" + this.f4463c + ", deviceManufacturer=" + this.f4464d + ", currentProcessDetails=" + this.f4465e + ", appProcessDetails=" + this.f4466f + ')';
    }
}
