package com.beetalk.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j0 extends AbstractC0699g {

    /* renamed from: c, reason: collision with root package name */
    private static String f10331c;

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.gms.auth.api.signin.b f10332b;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f10333a;

        /* renamed from: b, reason: collision with root package name */
        int f10334b;

        /* renamed from: c, reason: collision with root package name */
        String f10335c;

        /* renamed from: d, reason: collision with root package name */
        String f10336d;

        /* renamed from: e, reason: collision with root package name */
        String f10337e;

        /* renamed from: f, reason: collision with root package name */
        String f10338f;

        private static void a(JSONObject jSONObject, String str, String str2) {
            Object obj = str2;
            if (str2 == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put(str, obj);
        }

        String b() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("hasStatusCode", this.f10333a);
                jSONObject.put("statusCode", this.f10334b);
                a(jSONObject, "statusMessage", this.f10335c);
                a(jSONObject, "exceptionMessage", this.f10336d);
                a(jSONObject, "exceptionClass", this.f10337e);
                a(jSONObject, "exceptionStackTrace", this.f10338f);
            } catch (Exception e5) {
                C0713k.l("build Google auth native info failed: " + e5.getMessage(), new Object[0]);
            }
            return jSONObject.toString();
        }

        private a() {
        }
    }

    j0(C0693d c0693d) {
        super(c0693d);
    }

    public static /* synthetic */ Object d(j0 j0Var, c1.i iVar) {
        j0Var.getClass();
        j0Var.o((C0693d.e) iVar.v());
        return null;
    }

    private String f(C2438a c2438a) {
        a aVar = new a();
        if (c2438a != null) {
            Status a5 = c2438a.a();
            if (a5 != null) {
                aVar.f10333a = true;
                aVar.f10334b = a5.K2();
                aVar.f10335c = a5.L2();
            }
            aVar.f10336d = c2438a.getMessage();
            aVar.f10337e = c2438a.getClass().getName();
            aVar.f10338f = l(c2438a);
        }
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0693d.e g(String str, C0693d.c cVar) {
        C0693d.e n5 = com.beetalk.sdk.networking.service.j.n(str, cVar.a(), cVar.b(), C0755s.Y(cVar), cVar.e());
        C0713k.a("Google login exchange token, result: ", n5);
        if (n5.f10205d == com.garena.pay.android.l.ACCESS_TOKEN_INVALID_GRANT.b().intValue()) {
            this.f10332b.y();
        }
        return n5;
    }

    private static String h(Context context) {
        String str = f10331c;
        if (str != null && str.length() > 0) {
            return f10331c;
        }
        try {
            return com.beetalk.sdk.helper.t.d();
        } catch (Exception e5) {
            C0713k.b(e5);
            return "";
        }
    }

    public static com.google.android.gms.auth.api.signin.b i(Context context) {
        String h5 = h(context);
        if (!TextUtils.isEmpty(h5)) {
            return com.google.android.gms.auth.api.signin.a.a(context, new GoogleSignInOptions.a(GoogleSignInOptions.f12573l).d(h5).b().a());
        }
        C0713k.c("Google client ID is not configured.", new Object[0]);
        return null;
    }

    private C2438a j(Task task) {
        if (task == null) {
            return null;
        }
        try {
            task.getResult(C2438a.class);
        } catch (C2438a e5) {
            return e5;
        } catch (Exception e6) {
            C0713k.l("get Google sign in exception failed: " + e6.getMessage(), new Object[0]);
        }
        return null;
    }

    private Task k(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            return com.google.android.gms.auth.api.signin.a.c(intent);
        } catch (Exception e5) {
            C0713k.l("get Google sign in task failed: " + e5.getMessage(), new Object[0]);
            return null;
        }
    }

    private String l(Exception exc) {
        StackTraceElement[] stackTrace = exc.getStackTrace();
        if (stackTrace == null || stackTrace.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < stackTrace.length; i5++) {
            if (i5 > 0) {
                sb.append('\n');
            }
            sb.append(stackTrace[i5].toString());
        }
        return sb.toString();
    }

    private void m(com.garena.pay.android.l lVar, String str) {
        this.f10253a.l(C0693d.e.b(lVar.b().intValue(), str));
    }

    private void n(C2438a c2438a) {
        com.garena.pay.android.l lVar = com.garena.pay.android.l.USER_CANCELLED;
        if (c2438a != null && c2438a.b() != 12501) {
            lVar = com.garena.pay.android.l.ERROR;
        }
        m(lVar, f(c2438a));
    }

    private void o(C0693d.e eVar) {
        if (eVar != null && eVar.f10203b != null) {
            C0755s Z4 = C0755s.Z(this.f10253a.j().f(), C0755s.w());
            if (Z4 != null) {
                Z4.t().l(eVar.f10203b);
            }
        }
        this.f10253a.l(eVar);
    }

    private void p(final String str) {
        C0713k.i("Starting Token Exchange for Google", new Object[0]);
        if (!TextUtils.isEmpty(str)) {
            c1.i.f(new Callable() { // from class: com.beetalk.sdk.h0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C0693d.e g5;
                    g5 = r0.g(str, j0.this.f10253a.j());
                    return g5;
                }
            }).l(new c1.g() { // from class: com.beetalk.sdk.i0
                @Override // c1.g
                public final Object a(c1.i iVar) {
                    return j0.d(j0.this, iVar);
                }
            }, c1.i.f9285k);
        } else {
            this.f10253a.l(C0693d.e.a(com.garena.pay.android.l.SESSION_NOT_INITIALIZED.b().intValue()));
        }
    }

    public static void q(String str) {
        f10331c = str;
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean b(int i5, int i6, Intent intent, C0693d.c cVar) {
        if (i5 != 29554) {
            return false;
        }
        Task k5 = k(intent);
        if (i6 != -1 || k5 == null) {
            n(j(k5));
            return true;
        }
        try {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) k5.getResult(C2438a.class);
            if (googleSignInAccount == null || googleSignInAccount.S2()) {
                C0713k.c("Google login failed", new Object[0]);
                m(com.garena.pay.android.l.LOGIN_FAILED, f(null));
            } else {
                C0713k.a("Google login success", new Object[0]);
                p(googleSignInAccount.O2());
            }
            return true;
        } catch (C2438a e5) {
            C0713k.l("signInResult:failed code=" + e5.b(), new Object[0]);
            n(e5);
            return true;
        }
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean c(C0693d.c cVar) {
        String str;
        C0713k.a("start Google Auth", new Object[0]);
        if (cVar == null) {
            return false;
        }
        com.google.android.gms.auth.api.signin.b i5 = i(this.f10253a.g());
        this.f10332b = i5;
        if (i5 == null) {
            return false;
        }
        GoogleSignInAccount b5 = com.google.android.gms.auth.api.signin.a.b(this.f10253a.g());
        if (b5 == null || b5.S2()) {
            str = null;
        } else {
            str = b5.O2();
            if (str != null) {
                C0713k.a("already login", new Object[0]);
                p(str);
            } else {
                C0713k.a("got token failed", new Object[0]);
            }
        }
        if (str != null) {
            return true;
        }
        C0713k.a("starting google sign in page", new Object[0]);
        this.f10253a.f().startActivityForResult(this.f10332b.w(), 29554);
        return true;
    }
}
