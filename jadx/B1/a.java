package B1;

import com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final String f101a;

    /* renamed from: b, reason: collision with root package name */
    private final String f102b;

    /* renamed from: c, reason: collision with root package name */
    private final int f103c;

    /* renamed from: d, reason: collision with root package name */
    private final String f104d;

    /* renamed from: e, reason: collision with root package name */
    private final String f105e;

    /* renamed from: f, reason: collision with root package name */
    private final String f106f;

    /* renamed from: g, reason: collision with root package name */
    private final long f107g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f108h;

    public a(@NotNull String str, @NotNull String str2, int i5, @NotNull String str3, @NotNull String str4, @NotNull String str5, long j5, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "platformUID");
        Intrinsics.checkNotNullParameter(str3, "icon");
        Intrinsics.checkNotNullParameter(str4, "webUrl");
        Intrinsics.checkNotNullParameter(str5, "deeplink");
        this.f101a = str;
        this.f102b = str2;
        this.f103c = i5;
        this.f104d = str3;
        this.f105e = str4;
        this.f106f = str5;
        this.f107g = j5;
        this.f108h = z5;
    }

    public final String a() {
        return this.f106f;
    }

    public final String b() {
        return this.f104d;
    }

    public final String c() {
        return this.f101a;
    }

    public final int d() {
        return this.f103c;
    }

    public final String e() {
        return this.f102b;
    }

    public final long f() {
        return this.f107g;
    }

    public final String g() {
        return this.f105e;
    }

    public final boolean h() {
        return this.f108h;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull SocialMediaProfileResponse socialMediaProfileResponse) {
        this(socialMediaProfileResponse.getName(), socialMediaProfileResponse.n(), socialMediaProfileResponse.m(), socialMediaProfileResponse.l(), socialMediaProfileResponse.p(), socialMediaProfileResponse.i(), socialMediaProfileResponse.o(), socialMediaProfileResponse.q());
        Intrinsics.checkNotNullParameter(socialMediaProfileResponse, "response");
    }
}
