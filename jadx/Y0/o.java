package Y0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final String f3443a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3444b;

    public o(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "workSpecId");
        this.f3443a = str;
        this.f3444b = str2;
    }

    public final String a() {
        return this.f3443a;
    }

    public final String b() {
        return this.f3444b;
    }
}
