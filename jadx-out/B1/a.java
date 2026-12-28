package B1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f115a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f116b;

    /* renamed from: c, reason: collision with root package name */
    private final int f117c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f118d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f119e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f120f;

    /* renamed from: g, reason: collision with root package name */
    private final long f121g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f122h;

    public a(@org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull java.lang.String platformUID, int i9, @org.jetbrains.annotations.NotNull java.lang.String icon, @org.jetbrains.annotations.NotNull java.lang.String webUrl, @org.jetbrains.annotations.NotNull java.lang.String deeplink, long j9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(platformUID, "platformUID");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.f115a = name;
        this.f116b = platformUID;
        this.f117c = i9;
        this.f118d = icon;
        this.f119e = webUrl;
        this.f120f = deeplink;
        this.f121g = j9;
        this.f122h = z9;
    }

    public final java.lang.String a() {
        return this.f120f;
    }

    public final java.lang.String b() {
        return this.f118d;
    }

    public final java.lang.String c() {
        return this.f115a;
    }

    public final int d() {
        return this.f117c;
    }

    public final java.lang.String e() {
        return this.f116b;
    }

    public final long f() {
        return this.f121g;
    }

    public final java.lang.String g() {
        return this.f119e;
    }

    public final boolean h() {
        return this.f122h;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@org.jetbrains.annotations.NotNull com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse response) {
        this(response.getName(), response.n(), response.m(), response.l(), response.p(), response.i(), response.o(), response.q());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
    }
}
