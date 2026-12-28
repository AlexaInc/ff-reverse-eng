package W0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e extends W0.h {

    /* renamed from: f, reason: collision with root package name */
    private final android.content.BroadcastReceiver f5347f;

    public static final class a extends android.content.BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
            W0.e.this.k(intent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(android.content.Context context, a1.c taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f5347f = new W0.e.a();
    }

    @Override // W0.h
    public void h() {
        java.lang.String str;
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        str = W0.f.f5349a;
        e9.a(str, getClass().getSimpleName() + ": registering receiver");
        d().registerReceiver(this.f5347f, j());
    }

    @Override // W0.h
    public void i() {
        java.lang.String str;
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        str = W0.f.f5349a;
        e9.a(str, getClass().getSimpleName() + ": unregistering receiver");
        d().unregisterReceiver(this.f5347f);
    }

    public abstract android.content.IntentFilter j();

    public abstract void k(android.content.Intent intent);
}
