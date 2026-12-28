package com.beetalk.sdk;

/* renamed from: com.beetalk.sdk.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0688a0 {

    /* renamed from: a, reason: collision with root package name */
    protected int f10124a = 0;

    /* renamed from: b, reason: collision with root package name */
    protected String f10125b = "";

    /* renamed from: c, reason: collision with root package name */
    protected int f10126c = 0;

    /* renamed from: d, reason: collision with root package name */
    protected byte[] f10127d = null;

    /* renamed from: e, reason: collision with root package name */
    protected int f10128e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected String f10129f;

    /* renamed from: g, reason: collision with root package name */
    protected String f10130g;

    /* renamed from: h, reason: collision with root package name */
    protected String f10131h;

    /* renamed from: i, reason: collision with root package name */
    protected String f10132i;

    public String a() {
        return this.f10131h;
    }

    public int b() {
        return this.f10126c;
    }

    public String c() {
        return this.f10125b;
    }

    public int d() {
        return this.f10124a;
    }

    public int e() {
        return this.f10128e;
    }

    public byte[] f() {
        return this.f10127d;
    }

    public String g() {
        return this.f10132i;
    }

    public String h() {
        return this.f10129f;
    }

    /* renamed from: com.beetalk.sdk.a0$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final C0688a0 f10133a;

        public a(int i5) {
            C0688a0 c0688a0 = new C0688a0();
            this.f10133a = c0688a0;
            c0688a0.f10124a = 0;
            c0688a0.f10126c = i5;
            c0688a0.f10130g = "";
        }

        public C0688a0 a() {
            return this.f10133a;
        }

        public a b(String str) {
            this.f10133a.f10130g = str;
            return this;
        }

        public a c(String str) {
            this.f10133a.f10131h = str;
            return this;
        }

        public a d(String str) {
            this.f10133a.f10125b = str;
            return this;
        }

        public a e(Integer num) {
            this.f10133a.f10124a = num.intValue();
            return this;
        }

        public a f(String str) {
            this.f10133a.f10132i = str;
            return this;
        }

        public a g(String str) {
            this.f10133a.f10129f = str;
            return this;
        }

        public a(byte[] bArr, int i5) {
            C0688a0 c0688a0 = new C0688a0();
            this.f10133a = c0688a0;
            c0688a0.f10124a = 0;
            c0688a0.f10127d = bArr;
            c0688a0.f10126c = i5;
            c0688a0.f10128e = bArr.length;
            c0688a0.f10130g = "";
        }
    }
}
