package com.beetalk.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class N {

    /* renamed from: a, reason: collision with root package name */
    protected int f13166a = 0;

    /* renamed from: b, reason: collision with root package name */
    protected java.lang.String f13167b = "";

    /* renamed from: c, reason: collision with root package name */
    protected int f13168c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected byte[] f13169d = null;

    /* renamed from: e, reason: collision with root package name */
    protected int f13170e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected java.lang.String f13171f = "";

    /* renamed from: g, reason: collision with root package name */
    protected java.lang.String f13172g = "";

    /* renamed from: h, reason: collision with root package name */
    protected java.lang.String f13173h;

    public java.lang.String a() {
        return this.f13173h;
    }

    public int b() {
        return this.f13168c;
    }

    public byte[] c() {
        return this.f13169d;
    }

    public java.lang.String d() {
        return this.f13167b;
    }

    public java.lang.String e() {
        return this.f13171f;
    }

    public int f() {
        return this.f13166a;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final com.beetalk.sdk.N f13174a;

        public a(int i9, byte[] bArr, int i10) {
            com.beetalk.sdk.N n9 = new com.beetalk.sdk.N();
            this.f13174a = n9;
            n9.f13166a = i9;
            n9.f13169d = bArr;
            n9.f13168c = i10;
            n9.f13170e = bArr.length;
        }

        public com.beetalk.sdk.N a() {
            return this.f13174a;
        }

        public com.beetalk.sdk.N.a b(java.lang.String str) {
            this.f13174a.f13167b = str;
            return this;
        }

        public com.beetalk.sdk.N.a c(java.lang.String str) {
            this.f13174a.f13171f = str;
            return this;
        }

        public com.beetalk.sdk.N.a d(java.lang.String str) {
            this.f13174a.f13172g = str;
            return this;
        }

        public a(int i9, java.lang.String str, int i10) {
            com.beetalk.sdk.N n9 = new com.beetalk.sdk.N();
            this.f13174a = n9;
            n9.f13166a = i9;
            n9.f13173h = str;
            n9.f13168c = i10;
        }
    }
}
