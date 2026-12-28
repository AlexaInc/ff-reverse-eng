package com.twitter.sdk.android.core.internal.oauth;

/* loaded from: /home/user/ff_apk/classes3.dex */
class b {

    /* renamed from: g, reason: collision with root package name */
    private static final java.security.SecureRandom f22782g = new java.security.SecureRandom();

    /* renamed from: a, reason: collision with root package name */
    private final com.twitter.sdk.android.core.TwitterAuthConfig f22783a;

    /* renamed from: b, reason: collision with root package name */
    private final com.twitter.sdk.android.core.TwitterAuthToken f22784b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22785c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f22786d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f22787e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Map f22788f;

    b(com.twitter.sdk.android.core.TwitterAuthConfig twitterAuthConfig, com.twitter.sdk.android.core.TwitterAuthToken twitterAuthToken, java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.Map map) {
        this.f22783a = twitterAuthConfig;
        this.f22784b = twitterAuthToken;
        this.f22785c = str;
        this.f22786d = str2;
        this.f22787e = str3;
        this.f22788f = map;
    }

    private void a(java.lang.StringBuilder sb, java.lang.String str, java.lang.String str2) {
        if (str2 != null) {
            sb.append(' ');
            sb.append(C6.c.c(str));
            sb.append("=\"");
            sb.append(C6.c.c(str2));
            sb.append("\",");
        }
    }

    private java.lang.String f(java.util.TreeMap treeMap) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int size = treeMap.size();
        int i9 = 0;
        for (java.util.Map.Entry entry : treeMap.entrySet()) {
            sb.append(C6.c.c(C6.c.c((java.lang.String) entry.getKey())));
            sb.append("%3D");
            sb.append(C6.c.c(C6.c.c((java.lang.String) entry.getValue())));
            i9++;
            if (i9 < size) {
                sb.append("%26");
            }
        }
        return sb.toString();
    }

    private java.lang.String g() {
        return java.lang.System.nanoTime() + java.lang.String.valueOf(java.lang.Math.abs(f22782g.nextLong()));
    }

    private java.lang.String h() {
        com.twitter.sdk.android.core.TwitterAuthToken twitterAuthToken = this.f22784b;
        return C6.c.e(this.f22783a.l()) + '&' + C6.c.e(twitterAuthToken != null ? twitterAuthToken.secret : null);
    }

    private java.lang.String i() {
        return java.lang.Long.toString(java.lang.System.currentTimeMillis() / 1000);
    }

    java.lang.String b(java.lang.String str) {
        try {
            java.lang.String h9 = h();
            byte[] bytes = str.getBytes("UTF8");
            javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(h9.getBytes("UTF8"), "HmacSHA1");
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            byte[] doFinal = mac.doFinal(bytes);
            return o8.C3068h.x(doFinal, 0, doFinal.length).a();
        } catch (java.io.UnsupportedEncodingException e9) {
            com.twitter.sdk.android.core.l.g().b("Twitter", "Failed to calculate signature", e9);
            return "";
        } catch (java.security.InvalidKeyException e10) {
            com.twitter.sdk.android.core.l.g().b("Twitter", "Failed to calculate signature", e10);
            return "";
        } catch (java.security.NoSuchAlgorithmException e11) {
            com.twitter.sdk.android.core.l.g().b("Twitter", "Failed to calculate signature", e11);
            return "";
        }
    }

    java.lang.String c(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("OAuth");
        a(sb, "oauth_callback", this.f22785c);
        a(sb, "oauth_consumer_key", this.f22783a.i());
        a(sb, "oauth_nonce", str);
        a(sb, "oauth_signature", str3);
        a(sb, "oauth_signature_method", "HMAC-SHA1");
        a(sb, "oauth_timestamp", str2);
        com.twitter.sdk.android.core.TwitterAuthToken twitterAuthToken = this.f22784b;
        a(sb, "oauth_token", twitterAuthToken != null ? twitterAuthToken.token : null);
        a(sb, "oauth_version", com.appsflyer.unity.BuildConfig.VERSION_NAME);
        return sb.substring(0, sb.length() - 1);
    }

    java.lang.String d(java.lang.String str, java.lang.String str2) {
        java.lang.String str3;
        java.net.URI create = java.net.URI.create(this.f22787e);
        java.util.TreeMap b9 = C6.c.b(create, true);
        java.util.Map map = this.f22788f;
        if (map != null) {
            b9.putAll(map);
        }
        java.lang.String str4 = this.f22785c;
        if (str4 != null) {
            b9.put("oauth_callback", str4);
        }
        b9.put("oauth_consumer_key", this.f22783a.i());
        b9.put("oauth_nonce", str);
        b9.put("oauth_signature_method", "HMAC-SHA1");
        b9.put("oauth_timestamp", str2);
        com.twitter.sdk.android.core.TwitterAuthToken twitterAuthToken = this.f22784b;
        if (twitterAuthToken != null && (str3 = twitterAuthToken.token) != null) {
            b9.put("oauth_token", str3);
        }
        b9.put("oauth_version", com.appsflyer.unity.BuildConfig.VERSION_NAME);
        return this.f22786d.toUpperCase(java.util.Locale.ENGLISH) + '&' + C6.c.c(create.getScheme() + "://" + create.getHost() + create.getPath()) + '&' + f(b9);
    }

    public java.lang.String e() {
        java.lang.String g9 = g();
        java.lang.String i9 = i();
        return c(g9, i9, b(d(g9, i9)));
    }
}
