package com.google.android.gms.games.internal.v2.resolution;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import h4.AbstractC1579v0;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GamesResolutionActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private ResultReceiver f13616a;

    private final void a(int i5, Intent intent) {
        Bundle bundle;
        ResultReceiver resultReceiver = this.f13616a;
        if (resultReceiver == null) {
            return;
        }
        if (intent == null) {
            bundle = new Bundle();
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("resultData", intent);
            bundle = bundle2;
        }
        resultReceiver.send(i5, bundle);
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        if (i5 == 0) {
            a(i6, intent);
            finish();
            return;
        }
        AbstractC1579v0.c("ResultActivity", "Unexpected request code: " + i5);
        a(0, intent);
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f13616a = (ResultReceiver) AbstractC2546k.l((ResultReceiver) bundle.getParcelable("resultReceiver"));
            return;
        }
        this.f13616a = (ResultReceiver) AbstractC2546k.l((ResultReceiver) getIntent().getParcelableExtra("resultReceiver"));
        try {
            try {
                startIntentSenderForResult(((PendingIntent) AbstractC2546k.l((PendingIntent) getIntent().getParcelableExtra("pendingIntent"))).getIntentSender(), 0, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException e5) {
                e = e5;
                AbstractC1579v0.d("ResultActivity", "Failed to launch", e);
                a(0, null);
                finish();
            }
        } catch (IntentSender.SendIntentException e6) {
            e = e6;
        }
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("resultReceiver", this.f13616a);
    }
}
