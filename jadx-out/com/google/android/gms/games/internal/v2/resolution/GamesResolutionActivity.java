package com.google.android.gms.games.internal.v2.resolution;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class GamesResolutionActivity extends android.app.Activity {

    /* renamed from: a, reason: collision with root package name */
    private android.os.ResultReceiver f16699a;

    private final void a(int i9, android.content.Intent intent) {
        android.os.Bundle bundle;
        android.os.ResultReceiver resultReceiver = this.f16699a;
        if (resultReceiver == null) {
            return;
        }
        if (intent == null) {
            bundle = new android.os.Bundle();
        } else {
            android.os.Bundle bundle2 = new android.os.Bundle();
            bundle2.putParcelable("resultData", intent);
            bundle = bundle2;
        }
        resultReceiver.send(i9, bundle);
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i9, int i10, android.content.Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i9 == 0) {
            a(i10, intent);
            finish();
            return;
        }
        h4.AbstractC2073v0.c("ResultActivity", "Unexpected request code: " + i9);
        a(0, intent);
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f16699a = (android.os.ResultReceiver) z3.AbstractC3519k.l((android.os.ResultReceiver) bundle.getParcelable("resultReceiver"));
            return;
        }
        this.f16699a = (android.os.ResultReceiver) z3.AbstractC3519k.l((android.os.ResultReceiver) getIntent().getParcelableExtra("resultReceiver"));
        try {
            try {
                startIntentSenderForResult(((android.app.PendingIntent) z3.AbstractC3519k.l((android.app.PendingIntent) getIntent().getParcelableExtra("pendingIntent"))).getIntentSender(), 0, null, 0, 0, 0);
            } catch (android.content.IntentSender.SendIntentException e9) {
                e = e9;
                h4.AbstractC2073v0.d("ResultActivity", "Failed to launch", e);
                a(0, null);
                finish();
            }
        } catch (android.content.IntentSender.SendIntentException e10) {
            e = e10;
        }
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("resultReceiver", this.f16699a);
    }
}
