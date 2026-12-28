package com.beetalk.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class z0 extends AbstractC0699g {

    /* renamed from: b, reason: collision with root package name */
    private T3.f f10935b;

    protected z0(C0693d c0693d) {
        super(c0693d);
    }

    public static /* synthetic */ Void e(z0 z0Var, c1.i iVar) {
        z0Var.getClass();
        if (iVar.z()) {
            z0Var.l(C0693d.e.a(com.garena.pay.android.l.GOP_ERROR_SERVER.b().intValue()));
            return null;
        }
        if (iVar.x()) {
            z0Var.l(C0693d.e.a(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue()));
            return null;
        }
        z0Var.l((C0693d.e) iVar.v());
        return null;
    }

    public static /* synthetic */ void f(z0 z0Var, Task task) {
        z0Var.getClass();
        if (task.isSuccessful() && ((T3.c) task.getResult()).a()) {
            z0Var.m();
            return;
        }
        C0713k.b(task.getException());
        z0Var.k("Failed to sign in Play Games, reason: " + z0Var.j(task.getException()));
    }

    public static /* synthetic */ void g(z0 z0Var, Task task) {
        z0Var.getClass();
        if (!task.isSuccessful()) {
            C0713k.b(task.getException());
            z0Var.k("Failed to get Play Games OAuth token, reason: " + z0Var.j(task.getException()));
            return;
        }
        String str = (String) task.getResult();
        C0713k.a("Got google play games token: " + str, new Object[0]);
        z0Var.i(str);
    }

    public static /* synthetic */ void h(z0 z0Var, Task task) {
        z0Var.getClass();
        if (task.isSuccessful() && ((T3.c) task.getResult()).a()) {
            z0Var.m();
        } else {
            z0Var.n();
        }
    }

    private void i(final String str) {
        final C0693d.c j5 = this.f10253a.j();
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.x0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0693d.e p5;
                p5 = com.beetalk.sdk.networking.service.j.p(str, r1.a(), C0755s.Y(r1), j5.e());
                return p5;
            }
        }).k(new c1.g() { // from class: com.beetalk.sdk.y0
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return z0.e(z0.this, iVar);
            }
        });
    }

    private String j(Exception exc) {
        return exc != null ? exc.getMessage() : "Unknown";
    }

    private void k(String str) {
        l(C0693d.e.c("error", str, com.garena.pay.android.l.ERROR.b().intValue()));
    }

    private void l(C0693d.e eVar) {
        if (eVar != null) {
            this.f10253a.l(eVar);
        } else {
            this.f10253a.q();
        }
    }

    private void m() {
        String e5 = com.beetalk.sdk.helper.t.e(this.f10253a.g());
        if (TextUtils.isEmpty(e5)) {
            C0713k.c("Invalid Google Play Games Client ID", new Object[0]);
            k("Failed to get Play Games OAuth token, reason: invalid Google Play Games Client ID");
        } else {
            C0713k.a("Request Play Games OAuth token", new Object[0]);
            this.f10935b.a(e5, false).addOnCompleteListener(new OnCompleteListener() { // from class: com.beetalk.sdk.v0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    z0.g(z0.this, task);
                }
            });
        }
    }

    private void n() {
        C0713k.a("Request Play Games sign in", new Object[0]);
        this.f10935b.c().addOnCompleteListener(new OnCompleteListener() { // from class: com.beetalk.sdk.w0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                z0.f(z0.this, task);
            }
        });
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean b(int i5, int i6, Intent intent, C0693d.c cVar) {
        return true;
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean c(C0693d.c cVar) {
        T3.i.a(this.f10253a.g());
        this.f10935b = T3.h.b(this.f10253a.e());
        C0713k.a("start Google Play Games Auth", new Object[0]);
        if (cVar == null) {
            return false;
        }
        if (com.beetalk.sdk.helper.t.r(this.f10253a.g())) {
            this.f10935b.b().addOnCompleteListener(new OnCompleteListener() { // from class: com.beetalk.sdk.u0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    z0.h(z0.this, task);
                }
            });
            return true;
        }
        C0713k.a("Invalid Google Play Games app id", new Object[0]);
        return false;
    }
}
