package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.AbstractActivityC0504h;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import t3.C2389n;

@KeepName
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SignInHubActivity extends AbstractActivityC0504h {

    /* renamed from: j1, reason: collision with root package name */
    private static boolean f12608j1;

    /* renamed from: e1, reason: collision with root package name */
    private boolean f12609e1 = false;

    /* renamed from: f1, reason: collision with root package name */
    private SignInConfiguration f12610f1;

    /* renamed from: g1, reason: collision with root package name */
    private boolean f12611g1;

    /* renamed from: h1, reason: collision with root package name */
    private int f12612h1;

    /* renamed from: i1, reason: collision with root package name */
    private Intent f12613i1;

    private final void p0() {
        h0().c(0, null, new b(this, null));
        f12608j1 = false;
    }

    private final void q0(int i5) {
        Status status = new Status(i5);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f12608j1 = false;
    }

    private final void r0(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.f12610f1);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f12609e1 = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            q0(17);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, g.AbstractActivityC1498j, android.app.Activity
    protected final void onActivityResult(int i5, int i6, Intent intent) {
        if (this.f12609e1) {
            return;
        }
        setResult(0);
        if (i5 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.I2() != null) {
                GoogleSignInAccount I22 = signInAccount.I2();
                if (I22 == null) {
                    Log.e("AuthSignInClient", "Google account is null");
                    q0(12500);
                    return;
                }
                C2389n.b(this).d(this.f12610f1.I2(), I22);
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", I22);
                this.f12611g1 = true;
                this.f12612h1 = i6;
                this.f12613i1 = intent;
                p0();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                q0(intExtra);
                return;
            }
        }
        q0(8);
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            q0(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            q0(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f12610f1 = signInConfiguration;
        if (bundle == null) {
            if (f12608j1) {
                setResult(0);
                q0(12502);
                return;
            } else {
                f12608j1 = true;
                r0(action);
                return;
            }
        }
        boolean z5 = bundle.getBoolean("signingInGoogleApiClients");
        this.f12611g1 = z5;
        if (z5) {
            this.f12612h1 = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            if (intent2 != null) {
                this.f12613i1 = intent2;
                p0();
            } else {
                Log.e("AuthSignInClient", "Sign in result data cannot be null");
                setResult(0);
                finish();
            }
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f12608j1 = false;
    }

    @Override // g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f12611g1);
        if (this.f12611g1) {
            bundle.putInt("signInResultCode", this.f12612h1);
            bundle.putParcelable("signInResultData", this.f12613i1);
        }
    }
}
