package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Jwts {
    private static final java.lang.Class[] MAP_ARG = {java.util.Map.class};

    private Jwts() {
    }

    public static io.jsonwebtoken.JwtBuilder builder() {
        return (io.jsonwebtoken.JwtBuilder) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultJwtBuilder");
    }

    public static io.jsonwebtoken.Claims claims() {
        return (io.jsonwebtoken.Claims) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultClaims");
    }

    public static io.jsonwebtoken.Header header() {
        return (io.jsonwebtoken.Header) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultHeader");
    }

    public static io.jsonwebtoken.JwsHeader jwsHeader() {
        return (io.jsonwebtoken.JwsHeader) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultJwsHeader");
    }

    @java.lang.Deprecated
    public static io.jsonwebtoken.JwtParser parser() {
        return (io.jsonwebtoken.JwtParser) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultJwtParser");
    }

    public static io.jsonwebtoken.JwtParserBuilder parserBuilder() {
        return (io.jsonwebtoken.JwtParserBuilder) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultJwtParserBuilder");
    }

    public static io.jsonwebtoken.Claims claims(java.util.Map<java.lang.String, java.lang.Object> map) {
        return (io.jsonwebtoken.Claims) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultClaims", MAP_ARG, map);
    }

    public static io.jsonwebtoken.Header header(java.util.Map<java.lang.String, java.lang.Object> map) {
        return (io.jsonwebtoken.Header) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultHeader", MAP_ARG, map);
    }

    public static io.jsonwebtoken.JwsHeader jwsHeader(java.util.Map<java.lang.String, java.lang.Object> map) {
        return (io.jsonwebtoken.JwsHeader) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.DefaultJwsHeader", MAP_ARG, map);
    }
}
