package f0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l extends v {

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f18673b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Throwable th) {
        super(Integer.MAX_VALUE, null);
        Intrinsics.checkNotNullParameter(th, "finalException");
        this.f18673b = th;
    }

    public final Throwable b() {
        return this.f18673b;
    }
}
