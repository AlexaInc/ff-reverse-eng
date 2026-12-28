package com.beetalk.sdk.helper;

import F2.a;
import android.app.Activity;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.model.BaseResp;
import com.beetalk.sdk.networking.model.CommonResponse;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M {
    private M() {
    }

    public static /* synthetic */ Object a(c1.i iVar) {
        Exception u5 = iVar.u();
        if (u5 == null) {
            return null;
        }
        C0713k.b(u5);
        return null;
    }

    public static /* synthetic */ Object b(c1.i iVar, X.e eVar, C0704b c0704b, c1.i iVar2) {
        Object c0017a;
        if (iVar.x()) {
            c0017a = new a.C0017a(com.garena.pay.android.l.USER_CANCELLED, new Exception("Task Cancelled"));
        } else if (iVar.z()) {
            c0017a = f(iVar.u());
        } else {
            Object v5 = iVar2.v();
            c0017a = v5 == null ? new a.C0017a(com.garena.pay.android.l.ERROR, new Exception("Unknown error, no result")) : d(v5);
        }
        eVar.onPluginResult(c0017a);
        c0704b.j();
        return null;
    }

    public static void c(Activity activity, final C0704b c0704b, final c1.i iVar, final X.e eVar) {
        iVar.m(new c1.g() { // from class: com.beetalk.sdk.helper.K
            @Override // c1.g
            public final Object a(c1.i iVar2) {
                return M.b(c1.i.this, eVar, c0704b, iVar2);
            }
        }, c1.i.f9285k, c0704b.c()).k(new c1.g() { // from class: com.beetalk.sdk.helper.L
            @Override // c1.g
            public final Object a(c1.i iVar2) {
                return M.a(iVar2);
            }
        });
    }

    private static F2.a d(Object obj) {
        if (obj instanceof BaseResp) {
            BaseResp baseResp = (BaseResp) obj;
            return baseResp.e() ? new a.C0017a(com.garena.pay.android.l.ERROR, new Exception(baseResp.c())) : new a.b(obj);
        }
        if (!(obj instanceof CommonResponse)) {
            return new a.b(obj);
        }
        CommonResponse commonResponse = (CommonResponse) obj;
        return commonResponse.c() ? new a.b(obj) : new a.C0017a(com.garena.pay.android.l.GOP_ERROR_SERVER, new Exception(commonResponse.b()));
    }

    public static void e(Activity activity, X.e eVar, Callable callable) {
        C0704b i5 = C0704b.i(activity);
        c(activity, i5, c1.i.g(callable, i5.c()), eVar);
    }

    public static F2.a f(Exception exc) {
        if (exc == null) {
            exc = new Exception("request error");
        }
        return exc instanceof W2.b ? new a.C0017a(((W2.b) exc).a(), exc) : new a.C0017a(com.garena.pay.android.l.ERROR, exc);
    }

    public static void g(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, str2);
        }
    }
}
