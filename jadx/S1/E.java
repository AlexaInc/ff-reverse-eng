package S1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    private int f2369a;

    /* renamed from: b, reason: collision with root package name */
    private D f2370b = D.f2363a;

    public final int a() {
        return this.f2369a;
    }

    public final D b() {
        return this.f2370b;
    }

    public final void c(int i5) {
        this.f2369a = i5;
    }

    public final void d(D d5) {
        Intrinsics.checkNotNullParameter(d5, "<set-?>");
        this.f2370b = d5;
    }
}
