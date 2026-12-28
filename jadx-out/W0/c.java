package W0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c extends W0.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(android.content.Context context, a1.c taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
    }

    @Override // W0.e
    public android.content.IntentFilter j() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // W0.e
    public void k(android.content.Intent intent) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getAction() == null) {
            return;
        }
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        str = W0.d.f5346a;
        e9.a(str, "Received " + intent.getAction());
        java.lang.String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode == -1980154005) {
                if (action.equals("android.intent.action.BATTERY_OKAY")) {
                    g(java.lang.Boolean.TRUE);
                }
            } else if (hashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                g(java.lang.Boolean.FALSE);
            }
        }
    }

    @Override // W0.h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public java.lang.Boolean e() {
        java.lang.String str;
        android.content.Intent registerReceiver = d().registerReceiver(null, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str = W0.d.f5346a;
            e9.c(str, "getInitialState - null intent received");
            return java.lang.Boolean.FALSE;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        float intExtra2 = registerReceiver.getIntExtra("level", -1) / registerReceiver.getIntExtra("scale", -1);
        boolean z9 = true;
        if (intExtra != 1 && intExtra2 <= 0.15f) {
            z9 = false;
        }
        return java.lang.Boolean.valueOf(z9);
    }
}
