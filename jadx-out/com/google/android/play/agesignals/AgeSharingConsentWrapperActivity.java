package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AgeSharingConsentWrapperActivity extends android.app.Activity {

    /* renamed from: a, reason: collision with root package name */
    private android.os.ResultReceiver f21212a;

    private final void a() {
        android.os.ResultReceiver resultReceiver = this.f21212a;
        if (resultReceiver != null) {
            resultReceiver.send(3, new android.os.Bundle());
        }
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i9, int i10, android.content.Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i9 == 0 && this.f21212a != null) {
            if (i10 == -1 && intent != null && intent.getExtras().getBoolean("AGE_SHARING_USER_ACTION")) {
                this.f21212a.send(1, new android.os.Bundle());
            } else {
                this.f21212a.send(2, new android.os.Bundle());
            }
        }
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(android.os.Bundle bundle) {
        android.content.Intent intent;
        int intExtra = getIntent().getIntExtra("window_flags", 0);
        if (intExtra != 0) {
            getWindow().getDecorView().setSystemUiVisibility(intExtra);
            android.content.Intent intent2 = new android.content.Intent();
            intent2.putExtra("window_flags", intExtra);
            intent = intent2;
        } else {
            intent = null;
        }
        super.onCreate(bundle);
        if (bundle != null) {
            this.f21212a = (android.os.ResultReceiver) bundle.getParcelable("result_receiver");
            return;
        }
        this.f21212a = (android.os.ResultReceiver) getIntent().getParcelableExtra("result_receiver");
        android.os.Bundle extras = getIntent().getExtras();
        android.app.PendingIntent pendingIntent = extras != null ? (android.app.PendingIntent) extras.get("confirmation_intent") : null;
        if (extras == null || pendingIntent == null) {
            a();
            finish();
        } else {
            try {
                try {
                    startIntentSenderForResult(pendingIntent.getIntentSender(), 0, intent, 0, 0, 0);
                } catch (android.content.IntentSender.SendIntentException unused) {
                    a();
                    finish();
                }
            } catch (android.content.IntentSender.SendIntentException unused2) {
            }
        }
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(android.os.Bundle bundle) {
        bundle.putParcelable("result_receiver", this.f21212a);
    }
}
