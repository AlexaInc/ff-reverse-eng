package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.N2;
import g.AbstractActivityC1498j;
import i.InterfaceC1588a;
import j.C1603d;

@UsedByReflection("PlatformActivityProxy")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ProxyBillingActivityV2 extends AbstractActivityC1498j {

    /* renamed from: Z0, reason: collision with root package name */
    private ActivityResultLauncher f9568Z0;

    /* renamed from: a1, reason: collision with root package name */
    private ActivityResultLauncher f9569a1;

    /* renamed from: b1, reason: collision with root package name */
    private ActivityResultLauncher f9570b1;

    /* renamed from: c1, reason: collision with root package name */
    private ResultReceiver f9571c1;

    /* renamed from: d1, reason: collision with root package name */
    private ResultReceiver f9572d1;

    /* renamed from: e1, reason: collision with root package name */
    private ResultReceiver f9573e1;

    final void b0(ActivityResult activityResult) {
        Intent i5 = activityResult.i();
        int c5 = com.google.android.gms.internal.play_billing.Q.g(i5, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f9571c1;
        if (resultReceiver != null) {
            resultReceiver.send(c5, i5 == null ? null : i5.getExtras());
        }
        if (activityResult.l() != -1 || c5 != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + activityResult.l() + " and billing's responseCode: " + c5);
        }
        finish();
    }

    final void c0(ActivityResult activityResult) {
        Intent i5 = activityResult.i();
        int c5 = com.google.android.gms.internal.play_billing.Q.g(i5, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f9572d1;
        if (resultReceiver != null) {
            resultReceiver.send(c5, i5 == null ? null : i5.getExtras());
        }
        if (activityResult.l() != -1 || c5 != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(activityResult.l()), Integer.valueOf(c5)));
        }
        finish();
    }

    final void d0(ActivityResult activityResult) {
        Intent i5 = activityResult.i();
        Bundle extras = i5 == null ? null : i5.getExtras();
        if (activityResult.l() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(activityResult.l())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", N2.ERROR_IN_ACTIVITY_RESULT.a());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(activityResult.l())));
        }
        int c5 = com.google.android.gms.internal.play_billing.Q.g(i5, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f9573e1;
        if (resultReceiver != null) {
            resultReceiver.send(c5, extras);
        } else {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (c5 != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(c5)));
        }
        finish();
    }

    @Override // g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9568Z0 = Y(new C1603d(), new InterfaceC1588a() { // from class: com.android.billingclient.api.u0
            @Override // i.InterfaceC1588a
            public final void a(Object obj) {
                ProxyBillingActivityV2.this.b0((ActivityResult) obj);
            }
        });
        this.f9569a1 = Y(new C1603d(), new InterfaceC1588a() { // from class: com.android.billingclient.api.v0
            @Override // i.InterfaceC1588a
            public final void a(Object obj) {
                ProxyBillingActivityV2.this.c0((ActivityResult) obj);
            }
        });
        this.f9570b1 = Y(new C1603d(), new InterfaceC1588a() { // from class: com.android.billingclient.api.w0
            @Override // i.InterfaceC1588a
            public final void a(Object obj) {
                ProxyBillingActivityV2.this.d0((ActivityResult) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f9571c1 = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f9572d1 = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f9573e1 = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.Q.l("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f9571c1 = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f9568Z0.a(new IntentSenderRequest.a(pendingIntent).a());
        } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f9572d1 = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.f9569a1.a(new IntentSenderRequest.a(pendingIntent2).a());
        } else if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f9573e1 = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.f9570b1.a(new IntentSenderRequest.a(pendingIntent3).a());
        }
    }

    @Override // g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f9571c1;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f9572d1;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f9573e1;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }
}
