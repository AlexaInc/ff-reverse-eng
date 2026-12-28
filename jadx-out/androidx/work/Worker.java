package androidx.work;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Worker extends androidx.work.c {

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final P0.C0571j invoke() {
            return androidx.work.Worker.this.o();
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final androidx.work.c.a invoke() {
            return androidx.work.Worker.this.n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull androidx.work.WorkerParameters workerParams) {
        super(context, workerParams);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    @Override // androidx.work.c
    public Y4.d c() {
        Y4.d e9;
        java.util.concurrent.Executor backgroundExecutor = b();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "backgroundExecutor");
        e9 = P0.V.e(backgroundExecutor, new androidx.work.Worker.a());
        return e9;
    }

    @Override // androidx.work.c
    public final Y4.d l() {
        Y4.d e9;
        java.util.concurrent.Executor backgroundExecutor = b();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "backgroundExecutor");
        e9 = P0.V.e(backgroundExecutor, new androidx.work.Worker.b());
        return e9;
    }

    public abstract androidx.work.c.a n();

    public P0.C0571j o() {
        throw new java.lang.IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
