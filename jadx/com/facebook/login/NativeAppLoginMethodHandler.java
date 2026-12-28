package com.facebook.login;

import R1.EnumC0328c;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.Fragment;
import com.facebook.FacebookRequestError;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.C2213N;
import n2.W;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: d, reason: collision with root package name */
    private final EnumC0328c f11295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f11295d = EnumC0328c.f2231c;
    }

    private final void F(LoginClient.Result result) {
        if (result != null) {
            n().q(result);
        } else {
            n().W();
        }
    }

    private final boolean R(Intent intent) {
        Intrinsics.checkNotNullExpressionValue(com.facebook.e.l().getPackageManager().queryIntentActivities(intent, 65536), "queryIntentActivities(...)");
        return !r3.isEmpty();
    }

    private final void T(final LoginClient.Request request, final Bundle bundle) {
        if (!bundle.containsKey("code") || W.d0(bundle.getString("code"))) {
            P(request, bundle);
        } else {
            com.facebook.e.t().execute(new Runnable() { // from class: com.facebook.login.A
                @Override // java.lang.Runnable
                public final void run() {
                    NativeAppLoginMethodHandler.U(NativeAppLoginMethodHandler.this, request, bundle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(NativeAppLoginMethodHandler nativeAppLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nativeAppLoginMethodHandler, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(bundle, "$extras");
        try {
            nativeAppLoginMethodHandler.P(request, nativeAppLoginMethodHandler.y(request, bundle));
        } catch (R1.w e5) {
            FacebookRequestError c5 = e5.c();
            nativeAppLoginMethodHandler.N(request, c5.n(), c5.m(), String.valueOf(c5.l()));
        } catch (R1.j e6) {
            nativeAppLoginMethodHandler.N(request, null, e6.getMessage(), null);
        }
    }

    protected String H(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("error")) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_type");
        }
        return null;
    }

    protected String I(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("error_message")) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_description");
        }
        return null;
    }

    public EnumC0328c J() {
        return this.f11295d;
    }

    protected void K(LoginClient.Request request, Intent intent) {
        Object obj;
        Intrinsics.checkNotNullParameter(intent, "data");
        Bundle extras = intent.getExtras();
        String H5 = H(extras);
        String obj2 = (extras == null || (obj = extras.get("error_code")) == null) ? null : obj.toString();
        if (Intrinsics.a(C2213N.c(), obj2)) {
            F(LoginClient.Result.f11277i.c(request, H5, I(extras), obj2));
        } else {
            F(LoginClient.Result.f11277i.a(request, H5));
        }
    }

    protected void N(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && Intrinsics.a(str, "logged_out")) {
            CustomTabLoginMethodHandler.f11200l = true;
            F(null);
        } else if (CollectionsKt.F(C2213N.d(), str)) {
            F(null);
        } else if (CollectionsKt.F(C2213N.e(), str)) {
            F(LoginClient.Result.f11277i.a(request, null));
        } else {
            F(LoginClient.Result.f11277i.c(request, str, str2, str3));
        }
    }

    protected void P(LoginClient.Request request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(bundle, "extras");
        try {
            LoginMethodHandler.a aVar = LoginMethodHandler.f11292c;
            F(LoginClient.Result.f11277i.b(request, aVar.b(request.B(), bundle, J(), request.O()), aVar.d(bundle, request.z())));
        } catch (R1.j e5) {
            F(LoginClient.Result.c.d(LoginClient.Result.f11277i, request, null, e5.getMessage(), null, 8, null));
        }
    }

    protected boolean W(Intent intent, int i5) {
        ActivityResultLauncher O12;
        if (intent == null || !R(intent)) {
            return false;
        }
        Fragment y5 = n().y();
        Unit unit = null;
        r rVar = y5 instanceof r ? (r) y5 : null;
        if (rVar != null && (O12 = rVar.O1()) != null) {
            O12.a(intent);
            unit = Unit.a;
        }
        return unit != null;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean w(int i5, int i6, Intent intent) {
        LoginClient.Request D5 = n().D();
        if (intent == null) {
            F(LoginClient.Result.f11277i.a(D5, "Operation canceled"));
        } else if (i6 == 0) {
            K(D5, intent);
        } else if (i6 != -1) {
            F(LoginClient.Result.c.d(LoginClient.Result.f11277i, D5, "Unexpected resultCode from authorization.", null, null, 8, null));
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                F(LoginClient.Result.c.d(LoginClient.Result.f11277i, D5, "Unexpected null from returned authorization data.", null, null, 8, null));
                return true;
            }
            String H5 = H(extras);
            Object obj = extras.get("error_code");
            String obj2 = obj != null ? obj.toString() : null;
            String I5 = I(extras);
            String string = extras.getString("e2e");
            if (!W.d0(string)) {
                r(string);
            }
            if (H5 == null && obj2 == null && I5 == null && D5 != null) {
                T(D5, extras);
            } else {
                N(D5, H5, I5, obj2);
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "source");
        this.f11295d = EnumC0328c.f2231c;
    }
}
