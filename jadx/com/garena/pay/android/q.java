package com.garena.pay.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.garena.pay.android.data.GGPayment;
import java.io.Serializable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class q implements Serializable {
    private static final long serialVersionUID = 4225685408229856272L;

    /* renamed from: a, reason: collision with root package name */
    private GGPayment.PaymentChannel f12156a;

    q() {
    }

    List c() {
        GGPayment.PaymentChannel paymentChannel = this.f12156a;
        if (paymentChannel != null) {
            return paymentChannel.d();
        }
        return null;
    }

    public String i(Context context) {
        return null;
    }

    public String j() {
        return null;
    }

    public int k() {
        return 0;
    }

    public GGPayment.PaymentChannel l() {
        return this.f12156a;
    }

    boolean m() {
        GGPayment.PaymentChannel paymentChannel = this.f12156a;
        return paymentChannel != null && paymentChannel.e();
    }

    abstract void n();

    void o(Intent intent) {
    }

    void p(GGPayment.PaymentChannel paymentChannel) {
        this.f12156a = paymentChannel;
    }

    abstract c1.i q(Activity activity, p pVar, String str);
}
