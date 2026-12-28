package com.garena.pay.android;

import com.garena.pay.android.data.GGPayment;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class p implements Serializable {
    private static final long serialVersionUID = 6883380672083499970L;

    /* renamed from: a, reason: collision with root package name */
    private GGPayment f12149a;

    /* renamed from: c, reason: collision with root package name */
    private List f12151c;

    /* renamed from: e, reason: collision with root package name */
    private int f12153e;

    /* renamed from: f, reason: collision with root package name */
    private String f12154f;

    /* renamed from: b, reason: collision with root package name */
    private String f12150b = "";

    /* renamed from: d, reason: collision with root package name */
    private GGPayment.Denomination f12152d = null;

    /* renamed from: g, reason: collision with root package name */
    private HashMap f12155g = null;

    public String a() {
        return this.f12150b;
    }

    public GGPayment.Denomination b() {
        return this.f12152d;
    }

    public GGPayment c() {
        return this.f12149a;
    }

    public List d() {
        return this.f12151c;
    }

    public String e() {
        return this.f12154f;
    }

    public HashMap f() {
        return this.f12155g;
    }

    public int g() {
        return this.f12153e;
    }

    public String h() {
        GGPayment gGPayment = this.f12149a;
        if (gGPayment == null) {
            return null;
        }
        return gGPayment.s();
    }

    public void i(String str) {
        this.f12150b = str;
    }

    public void j(GGPayment.Denomination denomination) {
        this.f12152d = denomination;
    }

    public void k(GGPayment gGPayment) {
        this.f12149a = gGPayment;
    }

    public void l(List list) {
        this.f12151c = list;
    }

    public void m(String str) {
        this.f12154f = str;
    }

    public void n(String str, String str2) {
        if (this.f12155g == null) {
            this.f12155g = new HashMap();
        }
        this.f12155g.put(str, str2);
    }

    public void o(int i5) {
        this.f12153e = i5;
    }
}
