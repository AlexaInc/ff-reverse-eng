package com.garena.pay.android;

/* loaded from: /home/user/ff_apk/classes.dex */
public class p implements java.io.Serializable {
    private static final long serialVersionUID = 6883380672083499970L;

    /* renamed from: a, reason: collision with root package name */
    private com.garena.pay.android.data.GGPayment f15232a;

    /* renamed from: c, reason: collision with root package name */
    private java.util.List f15234c;

    /* renamed from: e, reason: collision with root package name */
    private int f15236e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.String f15237f;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f15233b = "";

    /* renamed from: d, reason: collision with root package name */
    private com.garena.pay.android.data.GGPayment.Denomination f15235d = null;

    /* renamed from: g, reason: collision with root package name */
    private java.util.HashMap f15238g = null;

    public java.lang.String a() {
        return this.f15233b;
    }

    public com.garena.pay.android.data.GGPayment.Denomination b() {
        return this.f15235d;
    }

    public com.garena.pay.android.data.GGPayment c() {
        return this.f15232a;
    }

    public java.util.List d() {
        return this.f15234c;
    }

    public java.lang.String e() {
        return this.f15237f;
    }

    public java.util.HashMap f() {
        return this.f15238g;
    }

    public int g() {
        return this.f15236e;
    }

    public java.lang.String h() {
        com.garena.pay.android.data.GGPayment gGPayment = this.f15232a;
        if (gGPayment == null) {
            return null;
        }
        return gGPayment.s();
    }

    public void i(java.lang.String str) {
        this.f15233b = str;
    }

    public void j(com.garena.pay.android.data.GGPayment.Denomination denomination) {
        this.f15235d = denomination;
    }

    public void k(com.garena.pay.android.data.GGPayment gGPayment) {
        this.f15232a = gGPayment;
    }

    public void l(java.util.List list) {
        this.f15234c = list;
    }

    public void m(java.lang.String str) {
        this.f15237f = str;
    }

    public void n(java.lang.String str, java.lang.String str2) {
        if (this.f15238g == null) {
            this.f15238g = new java.util.HashMap();
        }
        this.f15238g.put(str, str2);
    }

    public void o(int i9) {
        this.f15236e = i9;
    }
}
