package Y0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Y0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0413a {

    /* renamed from: a, reason: collision with root package name */
    private final String f3421a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3422b;

    public C0413a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "workSpecId");
        Intrinsics.checkNotNullParameter(str2, "prerequisiteId");
        this.f3421a = str;
        this.f3422b = str2;
    }

    public final String a() {
        return this.f3422b;
    }

    public final String b() {
        return this.f3421a;
    }
}
