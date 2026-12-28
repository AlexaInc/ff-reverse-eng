package com.garena.pay.android;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class q implements java.io.Serializable {
    private static final long serialVersionUID = 4225685408229856272L;

    /* renamed from: a, reason: collision with root package name */
    private com.garena.pay.android.data.GGPayment.PaymentChannel f15239a;

    q() {
    }

    java.util.List c() {
        com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel = this.f15239a;
        if (paymentChannel != null) {
            return paymentChannel.d();
        }
        return null;
    }

    public java.lang.String i(android.content.Context context) {
        return null;
    }

    public java.lang.String j() {
        return null;
    }

    public int k() {
        return 0;
    }

    public com.garena.pay.android.data.GGPayment.PaymentChannel l() {
        return this.f15239a;
    }

    boolean m() {
        com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel = this.f15239a;
        return paymentChannel != null && paymentChannel.e();
    }

    abstract void n();

    void o(android.content.Intent intent) {
    }

    void p(com.garena.pay.android.data.GGPayment.PaymentChannel paymentChannel) {
        this.f15239a = paymentChannel;
    }

    abstract c1.i q(android.app.Activity activity, com.garena.pay.android.p pVar, java.lang.String str);
}
