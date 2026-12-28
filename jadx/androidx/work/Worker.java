package androidx.work;

import G7.n;
import P0.C0289j;
import P0.V;
import Y4.d;
import android.content.Context;
import androidx.work.c;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Worker extends c {

    static final class a extends n implements Function0 {
        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final C0289j invoke() {
            return Worker.this.o();
        }
    }

    static final class b extends n implements Function0 {
        b() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c.a invoke() {
            return Worker.this.n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
    }

    @Override // androidx.work.c
    public d c() {
        d e5;
        Executor b5 = b();
        Intrinsics.checkNotNullExpressionValue(b5, "backgroundExecutor");
        e5 = V.e(b5, new a());
        return e5;
    }

    @Override // androidx.work.c
    public final d l() {
        d e5;
        Executor b5 = b();
        Intrinsics.checkNotNullExpressionValue(b5, "backgroundExecutor");
        e5 = V.e(b5, new b());
        return e5;
    }

    public abstract c.a n();

    public C0289j o() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
