package f0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q extends v {

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f18678b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Throwable th, int i5) {
        super(i5, null);
        Intrinsics.checkNotNullParameter(th, "readException");
        this.f18678b = th;
    }

    public final Throwable b() {
        return this.f18678b;
    }
}
