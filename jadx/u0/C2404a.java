package u0;

import O7.H;
import O7.v0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: u0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2404a implements H, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final CoroutineContext f23121a;

    public C2404a(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f23121a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        v0.d(t(), (CancellationException) null, 1, (Object) null);
    }

    public CoroutineContext t() {
        return this.f23121a;
    }
}
