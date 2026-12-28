package com.beetalk.sdk;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class N {

    /* renamed from: a, reason: collision with root package name */
    protected int f10083a = 0;

    /* renamed from: b, reason: collision with root package name */
    protected String f10084b = "";

    /* renamed from: c, reason: collision with root package name */
    protected int f10085c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected byte[] f10086d = null;

    /* renamed from: e, reason: collision with root package name */
    protected int f10087e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected String f10088f = "";

    /* renamed from: g, reason: collision with root package name */
    protected String f10089g = "";

    /* renamed from: h, reason: collision with root package name */
    protected String f10090h;

    public String a() {
        return this.f10090h;
    }

    public int b() {
        return this.f10085c;
    }

    public byte[] c() {
        return this.f10086d;
    }

    public String d() {
        return this.f10084b;
    }

    public String e() {
        return this.f10088f;
    }

    public int f() {
        return this.f10083a;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final N f10091a;

        public a(int i5, byte[] bArr, int i6) {
            N n5 = new N();
            this.f10091a = n5;
            n5.f10083a = i5;
            n5.f10086d = bArr;
            n5.f10085c = i6;
            n5.f10087e = bArr.length;
        }

        public N a() {
            return this.f10091a;
        }

        public a b(String str) {
            this.f10091a.f10084b = str;
            return this;
        }

        public a c(String str) {
            this.f10091a.f10088f = str;
            return this;
        }

        public a d(String str) {
            this.f10091a.f10089g = str;
            return this;
        }

        public a(int i5, String str, int i6) {
            N n5 = new N();
            this.f10091a = n5;
            n5.f10083a = i5;
            n5.f10090h = str;
            n5.f10085c = i6;
        }
    }
}
