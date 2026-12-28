package t6;

/* renamed from: t6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC3296a {

    /* renamed from: a, reason: collision with root package name */
    private static final long f30824a = java.util.concurrent.TimeUnit.DAYS.toSeconds(10000);

    private static com.linecorp.linesdk.LineIdToken.Address a(io.jsonwebtoken.Claims claims) {
        java.util.Map map = (java.util.Map) claims.get("address", java.util.Map.class);
        if (map == null) {
            return null;
        }
        return new com.linecorp.linesdk.LineIdToken.Address.b().k((java.lang.String) map.get("street_address")).h((java.lang.String) map.get("locality")).j((java.lang.String) map.get("region")).i((java.lang.String) map.get("postal_code")).g((java.lang.String) map.get(com.appsflyer.AdRevenueScheme.COUNTRY)).f();
    }

    private static com.linecorp.linesdk.LineIdToken b(java.lang.String str, io.jsonwebtoken.Claims claims) {
        return new com.linecorp.linesdk.LineIdToken.b().P(str).J(claims.getIssuer()).Q(claims.getSubject()).x(claims.getAudience()).C(claims.getExpiration()).I(claims.getIssuedAt()).y((java.util.Date) claims.get("auth_time", java.util.Date.class)).M((java.lang.String) claims.get("nonce", java.lang.String.class)).w((java.util.List) claims.get("amr", java.util.List.class)).L((java.lang.String) claims.get("name", java.lang.String.class)).O((java.lang.String) claims.get("picture", java.lang.String.class)).N((java.lang.String) claims.get("phone_number", java.lang.String.class)).B((java.lang.String) claims.get("email", java.lang.String.class)).F((java.lang.String) claims.get("gender", java.lang.String.class)).z((java.lang.String) claims.get("birthdate", java.lang.String.class)).v(a(claims)).G((java.lang.String) claims.get("given_name", java.lang.String.class)).H((java.lang.String) claims.get("given_name_pronunciation", java.lang.String.class)).K((java.lang.String) claims.get("middle_name", java.lang.String.class)).D((java.lang.String) claims.get("family_name", java.lang.String.class)).E((java.lang.String) claims.get("family_name_pronunciation", java.lang.String.class)).A();
    }

    public static com.linecorp.linesdk.LineIdToken c(java.lang.String str, io.jsonwebtoken.SigningKeyResolver signingKeyResolver) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b(str, io.jsonwebtoken.Jwts.parser().setAllowedClockSkewSeconds(f30824a).setSigningKeyResolver(signingKeyResolver).parseClaimsJws(str).getBody());
        } catch (java.lang.Exception e9) {
            android.util.Log.e("IdTokenParser", "failed to parse IdToken: " + str, e9);
            throw e9;
        }
    }
}
