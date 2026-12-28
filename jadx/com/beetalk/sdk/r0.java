package com.beetalk.sdk;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.AbstractActivityC0442c;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import com.linecorp.linesdk.LineCredential;
import com.linecorp.linesdk.auth.LineAuthenticationParams;
import com.linecorp.linesdk.auth.LineLoginResult;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class r0 extends AbstractC0699g {

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            r0.this.f10253a.l(C0693d.e.a(com.garena.pay.android.l.USER_CANCELLED.b().intValue()));
        }
    }

    class b implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Dialog f10612a;

        b(Dialog dialog) {
            this.f10612a = dialog;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            try {
                this.f10612a.dismiss();
            } catch (Exception unused) {
            }
            if (!iVar.z()) {
                r0.this.f10253a.l((C0693d.e) iVar.v());
                return null;
            }
            C0713k.b(iVar.u());
            r0.this.f10253a.l(C0693d.e.c("error", iVar.u().getMessage(), com.garena.pay.android.l.LOGIN_FAILED.b().intValue()));
            return null;
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10614a;

        static {
            int[] iArr = new int[o6.d.values().length];
            f10614a = iArr;
            try {
                iArr[o6.d.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10614a[o6.d.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10614a[o6.d.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public r0(C0693d c0693d) {
        super(c0693d);
    }

    public static /* synthetic */ C0693d.e d(r0 r0Var, C0693d.c cVar, String str) {
        r0Var.getClass();
        C0693d.e o5 = com.beetalk.sdk.networking.service.j.o(str, cVar.a(), C0755s.Y(cVar), cVar.e());
        C0713k.a("response: %s", o5);
        if (o5.f10205d == com.garena.pay.android.l.ACCESS_TOKEN_INVALID_GRANT.b().intValue()) {
            o1.c.b(r0Var.f10253a.g());
        }
        return o5;
    }

    private c1.i e(final String str) {
        final C0693d.c j5 = this.f10253a.j();
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.q0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r0.d(r0.this, j5, str);
            }
        });
    }

    private void f(String str) {
        Dialog dialog = new Dialog(this.f10253a.g(), Q2.g.f2145a);
        dialog.setContentView(Q2.e.f2132e);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setOnCancelListener(new a());
        try {
            dialog.show();
        } catch (Exception unused) {
        }
        e(str).l(new b(dialog), c1.i.f9285k);
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean b(int i5, int i6, Intent intent, C0693d.c cVar) {
        if (i5 != 33058) {
            return false;
        }
        LineLoginResult d5 = com.linecorp.linesdk.auth.a.d(intent);
        int i7 = c.f10614a[d5.y().ordinal()];
        if (i7 == 1) {
            LineCredential q5 = d5.q();
            if (q5 != null) {
                String i8 = q5.i().i();
                if (!TextUtils.isEmpty(i8)) {
                    C0713k.a("line login success, token: %s", i8);
                    f(i8);
                    return true;
                }
            }
            C0713k.c("line access token is null", new Object[0]);
            this.f10253a.l(C0693d.e.a(com.garena.pay.android.l.LOGIN_FAILED.b().intValue()));
        } else if (i7 == 2 || i7 == 3) {
            C0713k.a("line login canceled", new Object[0]);
            this.f10253a.l(C0693d.e.a(com.garena.pay.android.l.USER_CANCELLED.b().intValue()));
        } else {
            String lineApiError = d5.o().toString();
            C0713k.a("line login failed: %s", lineApiError);
            this.f10253a.l(C0693d.e.c("error", lineApiError, com.garena.pay.android.l.LOGIN_FAILED.b().intValue()));
        }
        return true;
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean c(C0693d.c cVar) {
        List a5;
        C0713k.a("start Line Auth", new Object[0]);
        if (cVar == null) {
            return false;
        }
        int c5 = o1.c.c(this.f10253a.g());
        try {
            AbstractActivityC0442c e5 = this.f10253a.e();
            String valueOf = String.valueOf(c5);
            LineAuthenticationParams.c cVar2 = new LineAuthenticationParams.c();
            a5 = M.g.a(new Object[]{o6.m.c});
            this.f10253a.f().startActivityForResult(com.linecorp.linesdk.auth.a.b(e5, valueOf, cVar2.f(a5).e()), 33058);
            return true;
        } catch (Exception e6) {
            C0713k.b(e6);
            return false;
        }
    }
}
