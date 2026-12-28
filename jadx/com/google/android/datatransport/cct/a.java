package com.google.android.datatransport.cct;

import b3.g;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements g {

    /* renamed from: c, reason: collision with root package name */
    static final String f12392c;

    /* renamed from: d, reason: collision with root package name */
    static final String f12393d;

    /* renamed from: e, reason: collision with root package name */
    private static final String f12394e;

    /* renamed from: f, reason: collision with root package name */
    private static final Set f12395f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f12396g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f12397h;

    /* renamed from: a, reason: collision with root package name */
    private final String f12398a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12399b;

    static {
        String a5 = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f12392c = a5;
        String a6 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f12393d = a6;
        String a7 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f12394e = a7;
        f12395f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(Z2.c.b("proto"), Z2.c.b("json"))));
        f12396g = new a(a5, null);
        f12397h = new a(a6, a7);
    }

    public a(String str, String str2) {
        this.f12398a = str;
        this.f12399b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
        if (split.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // b3.g
    public Set a() {
        return f12395f;
    }

    public byte[] b() {
        String str = this.f12399b;
        if (str == null && this.f12398a == null) {
            return null;
        }
        String str2 = this.f12398a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f12399b;
    }

    public String e() {
        return this.f12398a;
    }

    @Override // b3.f
    public byte[] getExtras() {
        return b();
    }

    @Override // b3.f
    public String getName() {
        return "cct";
    }
}
