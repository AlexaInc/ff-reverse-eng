package com.google.android.datatransport.cct;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements b3.g {

    /* renamed from: c, reason: collision with root package name */
    static final java.lang.String f15475c;

    /* renamed from: d, reason: collision with root package name */
    static final java.lang.String f15476d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String f15477e;

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.Set f15478f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.android.datatransport.cct.a f15479g;

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.android.datatransport.cct.a f15480h;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15481a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15482b;

    static {
        java.lang.String a9 = com.google.android.datatransport.cct.e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f15475c = a9;
        java.lang.String a10 = com.google.android.datatransport.cct.e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f15476d = a10;
        java.lang.String a11 = com.google.android.datatransport.cct.e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f15477e = a11;
        f15478f = j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList(Z2.c.b("proto"), Z2.c.b("json"))));
        f15479g = new com.google.android.datatransport.cct.a(a9, null);
        f15480h = new com.google.android.datatransport.cct.a(a10, a11);
    }

    public a(java.lang.String str, java.lang.String str2) {
        this.f15481a = str;
        this.f15482b = str2;
    }

    public static com.google.android.datatransport.cct.a c(byte[] bArr) {
        java.lang.String str = new java.lang.String(bArr, java.nio.charset.Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new java.lang.IllegalArgumentException("Version marker missing from extras");
        }
        java.lang.String[] split = str.substring(2).split(java.util.regex.Pattern.quote("\\"), 2);
        if (split.length != 2) {
            throw new java.lang.IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        java.lang.String str2 = split[0];
        if (str2.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        java.lang.String str3 = split[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new com.google.android.datatransport.cct.a(str2, str3);
    }

    @Override // b3.g
    public java.util.Set a() {
        return f15478f;
    }

    public byte[] b() {
        java.lang.String str = this.f15482b;
        if (str == null && this.f15481a == null) {
            return null;
        }
        java.lang.String str2 = this.f15481a;
        if (str == null) {
            str = "";
        }
        return java.lang.String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(java.nio.charset.Charset.forName("UTF-8"));
    }

    public java.lang.String d() {
        return this.f15482b;
    }

    public java.lang.String e() {
        return this.f15481a;
    }

    @Override // b3.f
    public byte[] getExtras() {
        return b();
    }

    @Override // b3.f
    public java.lang.String getName() {
        return "cct";
    }
}
