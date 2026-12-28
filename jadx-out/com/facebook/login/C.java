package com.facebook.login;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final com.facebook.login.C f14281a = new com.facebook.login.C();

    private C() {
    }

    public static final com.facebook.GraphRequest a(java.lang.String authorizationCode, java.lang.String redirectUri, java.lang.String codeVerifier) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("code", authorizationCode);
        bundle.putString("client_id", com.facebook.e.m());
        bundle.putString("redirect_uri", redirectUri);
        bundle.putString("code_verifier", codeVerifier);
        com.facebook.GraphRequest x9 = com.facebook.GraphRequest.f14128n.x(null, "oauth/access_token", null);
        x9.G(R1.A.f3725a);
        x9.H(bundle);
        return x9;
    }

    public static final java.lang.String b(java.lang.String codeVerifier, com.facebook.login.EnumC1141a codeChallengeMethod) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        if (!d(codeVerifier)) {
            throw new R1.j("Invalid Code Verifier.");
        }
        if (codeChallengeMethod == com.facebook.login.EnumC1141a.f14397b) {
            return codeVerifier;
        }
        try {
            byte[] bytes = codeVerifier.getBytes(kotlin.text.Charsets.f27396e);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            java.lang.String encodeToString = android.util.Base64.encodeToString(messageDigest.digest(), 11);
            kotlin.jvm.internal.Intrinsics.c(encodeToString);
            return encodeToString;
        } catch (java.lang.Exception e9) {
            throw new R1.j(e9);
        }
    }

    public static final java.lang.String c() {
        int i9 = kotlin.ranges.d.i(new kotlin.ranges.IntRange(43, 128), kotlin.random.c.f27373a);
        java.util.List b02 = kotlin.collections.CollectionsKt.b0(kotlin.collections.CollectionsKt.b0(kotlin.collections.CollectionsKt.b0(kotlin.collections.CollectionsKt.b0(kotlin.collections.CollectionsKt.a0(kotlin.collections.CollectionsKt.Z(new kotlin.ranges.b('a', 'z'), new kotlin.ranges.b('A', 'Z')), new kotlin.ranges.b('0', '9')), '-'), java.lang.Character.valueOf(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR)), '_'), '~');
        java.util.ArrayList arrayList = new java.util.ArrayList(i9);
        for (int i10 = 0; i10 < i9; i10++) {
            java.lang.Character ch = (java.lang.Character) kotlin.collections.CollectionsKt.c0(b02, kotlin.random.c.f27373a);
            ch.charValue();
            arrayList.add(ch);
        }
        return kotlin.collections.CollectionsKt.V(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public static final boolean d(java.lang.String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new kotlin.text.Regex("^[-._~A-Za-z0-9]+$").h(str);
    }
}
