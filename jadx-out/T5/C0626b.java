package T5;

/* renamed from: T5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0626b {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4467a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4468b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f4469c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f4470d;

    /* renamed from: e, reason: collision with root package name */
    private final T5.r f4471e;

    /* renamed from: f, reason: collision with root package name */
    private final T5.C0625a f4472f;

    public C0626b(java.lang.String appId, java.lang.String deviceModel, java.lang.String sessionSdkVersion, java.lang.String osVersion, T5.r logEnvironment, T5.C0625a androidAppInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appId, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionSdkVersion, "sessionSdkVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f4467a = appId;
        this.f4468b = deviceModel;
        this.f4469c = sessionSdkVersion;
        this.f4470d = osVersion;
        this.f4471e = logEnvironment;
        this.f4472f = androidAppInfo;
    }

    public final T5.C0625a a() {
        return this.f4472f;
    }

    public final java.lang.String b() {
        return this.f4467a;
    }

    public final java.lang.String c() {
        return this.f4468b;
    }

    public final T5.r d() {
        return this.f4471e;
    }

    public final java.lang.String e() {
        return this.f4470d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.C0626b)) {
            return false;
        }
        T5.C0626b c0626b = (T5.C0626b) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f4467a, c0626b.f4467a) && kotlin.jvm.internal.Intrinsics.a(this.f4468b, c0626b.f4468b) && kotlin.jvm.internal.Intrinsics.a(this.f4469c, c0626b.f4469c) && kotlin.jvm.internal.Intrinsics.a(this.f4470d, c0626b.f4470d) && this.f4471e == c0626b.f4471e && kotlin.jvm.internal.Intrinsics.a(this.f4472f, c0626b.f4472f);
    }

    public final java.lang.String f() {
        return this.f4469c;
    }

    public int hashCode() {
        return (((((((((this.f4467a.hashCode() * 31) + this.f4468b.hashCode()) * 31) + this.f4469c.hashCode()) * 31) + this.f4470d.hashCode()) * 31) + this.f4471e.hashCode()) * 31) + this.f4472f.hashCode();
    }

    public java.lang.String toString() {
        return "ApplicationInfo(appId=" + this.f4467a + ", deviceModel=" + this.f4468b + ", sessionSdkVersion=" + this.f4469c + ", osVersion=" + this.f4470d + ", logEnvironment=" + this.f4471e + ", androidAppInfo=" + this.f4472f + ')';
    }
}
