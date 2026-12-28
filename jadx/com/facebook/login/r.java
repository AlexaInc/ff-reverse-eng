package com.facebook.login;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.AbstractActivityC0504h;
import androidx.fragment.app.Fragment;
import com.facebook.login.LoginClient;
import i.InterfaceC1588a;
import j.C1602c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class r extends Fragment {

    /* renamed from: L1, reason: collision with root package name */
    public static final a f11369L1 = new a(null);

    /* renamed from: G1, reason: collision with root package name */
    private String f11370G1;

    /* renamed from: H1, reason: collision with root package name */
    private LoginClient.Request f11371H1;

    /* renamed from: I1, reason: collision with root package name */
    private LoginClient f11372I1;

    /* renamed from: J1, reason: collision with root package name */
    private ActivityResultLauncher f11373J1;

    /* renamed from: K1, reason: collision with root package name */
    private View f11374K1;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends G7.n implements Function1 {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC0504h f11376c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractActivityC0504h abstractActivityC0504h) {
            super(1);
            this.f11376c = abstractActivityC0504h;
        }

        public final void a(ActivityResult activityResult) {
            Intrinsics.checkNotNullParameter(activityResult, "result");
            if (activityResult.l() == -1) {
                r.this.Q1().K(LoginClient.f11245v.b(), activityResult.l(), activityResult.i());
            } else {
                this.f11376c.finish();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ActivityResult) obj);
            return Unit.a;
        }
    }

    public static final class c implements LoginClient.a {
        c() {
        }

        @Override // com.facebook.login.LoginClient.a
        public void a() {
            r.this.Z1();
        }

        @Override // com.facebook.login.LoginClient.a
        public void b() {
            r.this.S1();
        }
    }

    private final Function1 R1(AbstractActivityC0504h abstractActivityC0504h) {
        return new b(abstractActivityC0504h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S1() {
        View view = this.f11374K1;
        if (view == null) {
            Intrinsics.q("progressBar");
            view = null;
        }
        view.setVisibility(8);
        X1();
    }

    private final void T1(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.f11370G1 = callingActivity.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(r rVar, LoginClient.Result result) {
        Intrinsics.checkNotNullParameter(rVar, "this$0");
        Intrinsics.checkNotNullParameter(result, "outcome");
        rVar.W1(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V1(Function1 function1, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(activityResult);
    }

    private final void W1(LoginClient.Result result) {
        this.f11371H1 = null;
        int i5 = result.f11278a == LoginClient.Result.a.f11287c ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        AbstractActivityC0504h n5 = n();
        if (!b0() || n5 == null) {
            return;
        }
        n5.setResult(i5, intent);
        n5.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z1() {
        View view = this.f11374K1;
        if (view == null) {
            Intrinsics.q("progressBar");
            view = null;
        }
        view.setVisibility(0);
        Y1();
    }

    @Override // androidx.fragment.app.Fragment
    public void G0() {
        super.G0();
        View W5 = W();
        View findViewById = W5 != null ? W5.findViewById(h2.c.f19056d) : null;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void L0() {
        super.L0();
        if (this.f11370G1 != null) {
            Q1().T(this.f11371H1);
            return;
        }
        Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
        AbstractActivityC0504h n5 = n();
        if (n5 != null) {
            n5.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.M0(bundle);
        bundle.putParcelable("loginClient", Q1());
    }

    protected LoginClient N1() {
        return new LoginClient(this);
    }

    public final ActivityResultLauncher O1() {
        ActivityResultLauncher activityResultLauncher = this.f11373J1;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.q("launcher");
        return null;
    }

    protected int P1() {
        return h2.d.f19061c;
    }

    public final LoginClient Q1() {
        LoginClient loginClient = this.f11372I1;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.q("loginClient");
        return null;
    }

    protected void X1() {
    }

    protected void Y1() {
    }

    @Override // androidx.fragment.app.Fragment
    public void l0(int i5, int i6, Intent intent) {
        super.l0(i5, i6, intent);
        Q1().K(i5, i6, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        Bundle bundleExtra;
        super.q0(bundle);
        LoginClient loginClient = bundle != null ? (LoginClient) bundle.getParcelable("loginClient") : null;
        if (loginClient != null) {
            loginClient.P(this);
        } else {
            loginClient = N1();
        }
        this.f11372I1 = loginClient;
        Q1().R(new LoginClient.d() { // from class: com.facebook.login.p
            @Override // com.facebook.login.LoginClient.d
            public final void a(LoginClient.Result result) {
                r.U1(r.this, result);
            }
        });
        AbstractActivityC0504h n5 = n();
        if (n5 == null) {
            return;
        }
        T1(n5);
        Intent intent = n5.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f11371H1 = (LoginClient.Request) bundleExtra.getParcelable("request");
        }
        C1602c c1602c = new C1602c();
        final Function1 R12 = R1(n5);
        ActivityResultLauncher q12 = q1(c1602c, new InterfaceC1588a() { // from class: com.facebook.login.q
            @Override // i.InterfaceC1588a
            public final void a(Object obj) {
                r.V1(R12, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(q12, "registerForActivityResult(...)");
        this.f11373J1 = q12;
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(P1(), viewGroup, false);
        View findViewById = inflate.findViewById(h2.c.f19056d);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f11374K1 = findViewById;
        Q1().N(new c());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void v0() {
        Q1().m();
        super.v0();
    }
}
