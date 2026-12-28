package w1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: w1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2434a {

    /* renamed from: a, reason: collision with root package name */
    private final String f23263a;

    /* renamed from: b, reason: collision with root package name */
    private final String f23264b;

    /* renamed from: c, reason: collision with root package name */
    private final String f23265c;

    /* renamed from: d, reason: collision with root package name */
    private final String f23266d;

    public C2434a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        Intrinsics.checkNotNullParameter(str2, "firstName");
        Intrinsics.checkNotNullParameter(str3, "lastName");
        Intrinsics.checkNotNullParameter(str4, "screenName");
        this.f23263a = str;
        this.f23264b = str2;
        this.f23265c = str3;
        this.f23266d = str4;
    }

    public final String a() {
        return this.f23263a;
    }

    public final String b() {
        return this.f23264b;
    }

    public final String c() {
        return this.f23265c;
    }

    public final String d() {
        return this.f23266d;
    }
}
