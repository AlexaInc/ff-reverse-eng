package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.C0650j;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.N2;
import com.google.android.gms.internal.play_billing.U2;

@UsedByReflection("PlatformActivityProxy")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ProxyBillingActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private ResultReceiver f9562a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9563b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9564c;

    /* renamed from: d, reason: collision with root package name */
    private int f9565d;

    /* renamed from: e, reason: collision with root package name */
    private long f9566e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f9567f;

    private N2 a(int i5) {
        return i5 != -1 ? i5 != 0 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? N2.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : N2.NULL_DATA_WITH_ON_CREATE_RUNTIME_EXCEPTION_RESULT_CODE : N2.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE : N2.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE : N2.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : N2.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
    }

    private Intent b(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    private Intent c(N2 n22, long j5) {
        Intent d5 = d();
        d5.putExtra("RESPONSE_CODE", 6);
        d5.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        C0650j.a d6 = C0650j.d();
        d6.d(6);
        d6.b("An internal error occurred.");
        C0650j a5 = d6.a();
        int i5 = j0.f9692a;
        d5.putExtra("FAILURE_LOGGING_PAYLOAD", j0.b(n22, 2, a5, null, U2.BROADCAST_ACTION_UNSPECIFIED).b());
        d5.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        d5.putExtra("billingClientTransactionId", j5);
        d5.putExtra("wasServiceAutoReconnected", this.f9567f);
        return d5;
    }

    private Intent d() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onActivityResult(int r6, int r7, android.content.Intent r8) {
        /*
            r5 = this;
            super.onActivityResult(r6, r7, r8)
            r0 = 100
            r1 = 110(0x6e, float:1.54E-43)
            java.lang.String r2 = "ProxyBillingActivity"
            if (r6 == r0) goto L42
            if (r6 != r1) goto Le
            goto L42
        Le:
            r7 = 101(0x65, float:1.42E-43)
            if (r6 != r7) goto L27
            int r6 = com.google.android.gms.internal.play_billing.Q.a(r8, r2)
            android.os.ResultReceiver r7 = r5.f9562a
            if (r7 == 0) goto Le6
            if (r8 != 0) goto L1e
            r8 = 0
            goto L22
        L1e:
            android.os.Bundle r8 = r8.getExtras()
        L22:
            r7.send(r6, r8)
            goto Le6
        L27:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Got onActivityResult with wrong requestCode: "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = "; skipping..."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.google.android.gms.internal.play_billing.Q.m(r2, r6)
            goto Le6
        L42:
            com.android.billingclient.api.j r0 = com.google.android.gms.internal.play_billing.Q.g(r8, r2)
            int r0 = r0.c()
            r3 = -1
            if (r7 != r3) goto L50
            if (r0 == 0) goto L6d
            r7 = -1
        L50:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Activity finished with resultCode "
            r3.append(r4)
            r3.append(r7)
            java.lang.String r4 = " and billing's responseCode: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.google.android.gms.internal.play_billing.Q.m(r2, r0)
            r3 = r7
        L6d:
            if (r8 == 0) goto Lb8
            android.os.Bundle r7 = r8.getExtras()
            if (r7 == 0) goto Laa
            android.os.Bundle r7 = r8.getExtras()
            java.lang.String r0 = "ALTERNATIVE_BILLING_USER_CHOICE_DATA"
            java.lang.String r7 = r7.getString(r0)
            java.lang.String r0 = "LAUNCH_BILLING_FLOW"
            java.lang.String r2 = "INTENT_SOURCE"
            if (r7 == 0) goto L8d
            android.content.Intent r7 = r5.b(r7)
            r7.putExtra(r2, r0)
            goto L9b
        L8d:
            android.content.Intent r7 = r5.d()
            android.os.Bundle r8 = r8.getExtras()
            r7.putExtras(r8)
            r7.putExtra(r2, r0)
        L9b:
            long r2 = r5.f9566e
            java.lang.String r8 = "billingClientTransactionId"
            r7.putExtra(r8, r2)
            boolean r8 = r5.f9567f
            java.lang.String r0 = "wasServiceAutoReconnected"
            r7.putExtra(r0, r8)
            goto Ldb
        Laa:
            java.lang.String r7 = "Got null bundle!"
            com.google.android.gms.internal.play_billing.Q.m(r2, r7)
            com.google.android.gms.internal.play_billing.N2 r7 = com.google.android.gms.internal.play_billing.N2.NULL_BUNDLE_IN_ACTIVITY_RESULT
            long r2 = r5.f9566e
            android.content.Intent r7 = r5.c(r7, r2)
            goto Ldb
        Lb8:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Got null data with resultCode "
            r7.append(r8)
            r7.append(r3)
            java.lang.String r8 = "!"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.google.android.gms.internal.play_billing.Q.m(r2, r7)
            com.google.android.gms.internal.play_billing.N2 r7 = r5.a(r3)
            long r2 = r5.f9566e
            android.content.Intent r7 = r5.c(r7, r2)
        Ldb:
            if (r6 != r1) goto Le3
            java.lang.String r6 = "IS_FIRST_PARTY_PURCHASE"
            r8 = 1
            r7.putExtra(r6, r8)
        Le3:
            r5.sendBroadcast(r7)
        Le6:
            r6 = 0
            r5.f9563b = r6
            r5.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.ProxyBillingActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.Q.l("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f9563b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f9562a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f9564c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f9565d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f9566e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f9567f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.Q.l("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f9565d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f9564c = true;
                this.f9565d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f9562a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f9565d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f9566e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f9567f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f9563b = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f9565d, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e5) {
            com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e5);
            ResultReceiver resultReceiver = this.f9562a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent c5 = c(N2.INTENT_SENDER_EXCEPTION, this.f9566e);
                if (this.f9564c) {
                    c5.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(c5);
            }
            this.f9563b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f9563b) {
            Intent d5 = d();
            d5.putExtra("RESPONSE_CODE", 1);
            d5.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f9564c) {
                d5.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i5 = this.f9565d;
            if (i5 == 110 || i5 == 100) {
                d5.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                d5.putExtra("billingClientTransactionId", this.f9566e);
            }
            sendBroadcast(d5);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f9562a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f9563b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f9564c);
        bundle.putInt("activity_code", this.f9565d);
        bundle.putLong("billingClientTransactionId", this.f9566e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f9567f);
    }
}
