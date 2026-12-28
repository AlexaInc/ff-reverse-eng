package com.beetalk.sdk.account;

import android.app.Activity;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.M;
import com.beetalk.sdk.networking.model.BoundMobileNumberResponse;
import com.beetalk.sdk.networking.model.GetOTPResponse;
import com.beetalk.sdk.networking.model.UnBindMobileNumberResponse;
import com.beetalk.sdk.networking.model.UpdateMobileNumberResponse;
import com.beetalk.sdk.networking.model.VerifyOTPResponse;
import com.beetalk.sdk.networking.service.G;
import com.garena.pay.android.l;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {
    private h() {
    }

    public static /* synthetic */ UpdateMobileNumberResponse a(String str, String str2) {
        M.g(str, "The \"phoneNum\" cannot be empty");
        M.g(str2, "The \"otpCode\" cannot be empty");
        return G.f(g().H(), str, str2);
    }

    public static /* synthetic */ GetOTPResponse c(String str, String str2) {
        M.g(str, "The \"phoneNum\" param cannot be empty");
        M.g(str2, "The \"region\" param cannot be empty");
        return G.c(g().H(), str, str2.toUpperCase());
    }

    public static /* synthetic */ UnBindMobileNumberResponse d(String str, String str2) {
        M.g(str, "The \"phoneNum\" cannot be empty");
        M.g(str2, "The \"otpCode\" cannot be empty");
        return G.e(g().H(), str, str2);
    }

    public static /* synthetic */ VerifyOTPResponse e(String str, String str2) {
        M.g(str, "The \"phoneNum\" cannot be empty");
        M.g(str2, "The \"otpCode\" cannot be empty");
        return G.g(g().H(), str, str2);
    }

    public static void f(Activity activity, final String str, final String str2, X.e eVar) {
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.account.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h.c(str, str2);
            }
        });
    }

    private static C0755s g() {
        C0755s w5 = C0755s.w();
        if (C0755s.j(w5)) {
            return w5;
        }
        throw new W2.b(l.GOP_ERROR_TOKEN);
    }

    public static void h(Activity activity, final String str, final String str2, X.e eVar) {
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.account.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h.d(str, str2);
            }
        });
    }

    public static void i(Activity activity, X.e eVar) {
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.account.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BoundMobileNumberResponse d5;
                d5 = G.d(h.g().H());
                return d5;
            }
        });
    }

    public static void j(Activity activity, final String str, final String str2, X.e eVar) {
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.account.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h.a(str, str2);
            }
        });
    }

    public static void k(Activity activity, final String str, final String str2, X.e eVar) {
        M.e(activity, eVar, new Callable() { // from class: com.beetalk.sdk.account.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h.e(str, str2);
            }
        });
    }
}
