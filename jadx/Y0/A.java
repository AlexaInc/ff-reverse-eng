package Y0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    private final String f3409a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3410b;

    public A(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "workSpecId");
        this.f3409a = str;
        this.f3410b = str2;
    }

    public final String a() {
        return this.f3409a;
    }

    public final String b() {
        return this.f3410b;
    }
}
