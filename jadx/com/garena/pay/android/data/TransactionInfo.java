package com.garena.pay.android.data;

import java.io.Serializable;
import java.util.Map;
import k1.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TransactionInfo implements Serializable {
    private static final long serialVersionUID = -6266356721114414679L;
    private int appPoints;
    private final int errorCode;
    private Map<String, String> extra;
    private String icon;
    private String name;
    private GGPayment paymentRequest;
    private e.a resultCode;
    private String transactionError;
    private String transactionId;
    private TransactionStatus transactionStatus;
    private long rebateId = 0;
    private int remainingDays = 0;
    private int quantity = 0;

    public TransactionInfo(String str, TransactionStatus transactionStatus, Integer num, e.a aVar, Map<String, String> map, GGPayment gGPayment) {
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

    public Map c() {
        return this.extra;
    }

    public String d() {
        return this.icon;
    }

    public String e() {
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

    public e.a i() {
        return this.resultCode;
    }

    public String j() {
        return this.transactionError;
    }

    public String k() {
        return this.transactionId;
    }

    public TransactionStatus l() {
        return this.transactionStatus;
    }

    public void m(int i5) {
        this.appPoints = i5;
    }

    public void n(String str) {
        this.icon = str;
    }

    public void o(String str) {
        this.name = str;
    }

    public void p(int i5) {
        this.quantity = i5;
    }

    public void q(Long l5) {
        this.rebateId = l5.longValue();
    }

    public void r(int i5) {
        this.remainingDays = i5;
    }

    public void s(String str) {
        this.transactionId = str;
    }
}
