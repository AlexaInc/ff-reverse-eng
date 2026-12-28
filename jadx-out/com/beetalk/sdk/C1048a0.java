package com.beetalk.sdk;

/* renamed from: com.beetalk.sdk.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1048a0 {

    /* renamed from: a, reason: collision with root package name */
    protected int f13207a = 0;

    /* renamed from: b, reason: collision with root package name */
    protected java.lang.String f13208b = "";

    /* renamed from: c, reason: collision with root package name */
    protected int f13209c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected byte[] f13210d = null;

    /* renamed from: e, reason: collision with root package name */
    protected int f13211e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected java.lang.String f13212f;

    /* renamed from: g, reason: collision with root package name */
    protected java.lang.String f13213g;

    /* renamed from: h, reason: collision with root package name */
    protected java.lang.String f13214h;

    /* renamed from: i, reason: collision with root package name */
    protected java.lang.String f13215i;

    public java.lang.String a() {
        return this.f13214h;
    }

    public int b() {
        return this.f13209c;
    }

    public java.lang.String c() {
        return this.f13208b;
    }

    public int d() {
        return this.f13207a;
    }

    public int e() {
        return this.f13211e;
    }

    public byte[] f() {
        return this.f13210d;
    }

    public java.lang.String g() {
        return this.f13215i;
    }

    public java.lang.String h() {
        return this.f13212f;
    }

    /* renamed from: com.beetalk.sdk.a0$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final com.beetalk.sdk.C1048a0 f13216a;

        public a(int i9) {
            com.beetalk.sdk.C1048a0 c1048a0 = new com.beetalk.sdk.C1048a0();
            this.f13216a = c1048a0;
            c1048a0.f13207a = 0;
            c1048a0.f13209c = i9;
            c1048a0.f13213g = "";
        }

        public com.beetalk.sdk.C1048a0 a() {
            return this.f13216a;
        }

        public com.beetalk.sdk.C1048a0.a b(java.lang.String str) {
            this.f13216a.f13213g = str;
            return this;
        }

        public com.beetalk.sdk.C1048a0.a c(java.lang.String str) {
            this.f13216a.f13214h = str;
            return this;
        }

        public com.beetalk.sdk.C1048a0.a d(java.lang.String str) {
            this.f13216a.f13208b = str;
            return this;
        }

        public com.beetalk.sdk.C1048a0.a e(java.lang.Integer num) {
            this.f13216a.f13207a = num.intValue();
            return this;
        }

        public com.beetalk.sdk.C1048a0.a f(java.lang.String str) {
            this.f13216a.f13215i = str;
            return this;
        }

        public com.beetalk.sdk.C1048a0.a g(java.lang.String str) {
            this.f13216a.f13212f = str;
            return this;
        }

        public a(byte[] bArr, int i9) {
            com.beetalk.sdk.C1048a0 c1048a0 = new com.beetalk.sdk.C1048a0();
            this.f13216a = c1048a0;
            c1048a0.f13207a = 0;
            c1048a0.f13210d = bArr;
            c1048a0.f13209c = i9;
            c1048a0.f13211e = bArr.length;
            c1048a0.f13213g = "";
        }
    }
}
