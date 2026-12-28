package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TransactionInfo implements java.io.Serializable {
    private static final long serialVersionUID = -6266356721114414679L;
    private int appPoints;
    private final int errorCode;
    private java.util.Map<java.lang.String, java.lang.String> extra;
    private java.lang.String icon;
    private java.lang.String name;
    private com.garena.pay.android.data.GGPayment paymentRequest;
    private k1.e.a resultCode;
    private java.lang.String transactionError;
    private java.lang.String transactionId;
    private com.garena.pay.android.data.TransactionStatus transactionStatus;
    private long rebateId = 0;
    private int remainingDays = 0;
    private int quantity = 0;

    public TransactionInfo(java.lang.String str, com.garena.pay.android.data.TransactionStatus transactionStatus, java.lang.Integer num, k1.e.a aVar, java.util.Map<java.lang.String, java.lang.String> map, com.garena.pay.android.data.GGPayment gGPayment) {
        this.transactionError = str;
        this.transactionStatus = transactionStatus;
        this.resultCode = aVar;
        this.paymentRequest = gGPayment;
        this.errorCode = num.intValue();
        this.extra = map;
    }

    public int a() {
        return this.appPoints;
    }

    public int b() {
        return this.errorCode;
    }

    public java.util.Map c() {
        return this.extra;
    }

    public java.lang.String d() {
        return this.icon;
    }

    public java.lang.String e() {
        return this.name;
    }

    public int f() {
        return this.quantity;
    }

    public long g() {
        return this.rebateId;
    }

    public int h() {
        return this.remainingDays;
    }

    public k1.e.a i() {
        return this.resultCode;
    }

    public java.lang.String j() {
        return this.transactionError;
    }

    public java.lang.String k() {
        return this.transactionId;
    }

    public com.garena.pay.android.data.TransactionStatus l() {
        return this.transactionStatus;
    }

    public void m(int i9) {
        this.appPoints = i9;
    }

    public void n(java.lang.String str) {
        this.icon = str;
    }

    public void o(java.lang.String str) {
        this.name = str;
    }

    public void p(int i9) {
        this.quantity = i9;
    }

    public void q(java.lang.Long l9) {
        this.rebateId = l9.longValue();
    }

    public void r(int i9) {
        this.remainingDays = i9;
    }

    public void s(java.lang.String str) {
        this.transactionId = str;
    }
}
