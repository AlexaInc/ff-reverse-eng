package com.beetalk.sdk.networking;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.networking.r f13471a = new com.beetalk.sdk.networking.r();

    private r() {
    }

    public static final com.garena.pay.android.l a(int i9) {
        return i9 == com.beetalk.sdk.networking.s.SUCCESS.b() ? com.garena.pay.android.l.SUCCESS : i9 == com.beetalk.sdk.networking.s.ERR_PARSE.b() ? com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL : i9 == com.beetalk.sdk.networking.s.ERR_PARAMS.b() ? com.garena.pay.android.l.ERROR_IN_PARAMS : i9 == com.beetalk.sdk.networking.s.ERR_TOKEN.b() ? com.garena.pay.android.l.GOP_ERROR_TOKEN : i9 == com.beetalk.sdk.networking.s.ERR_SCOPE.b() ? com.garena.pay.android.l.GOP_ERROR_SCOPE : i9 == com.beetalk.sdk.networking.s.NO_AUTH.b() ? com.garena.pay.android.l.NO_AUTH : i9 == com.beetalk.sdk.networking.s.INVALID_SIGNATURE.b() ? com.garena.pay.android.l.INVALID_SIGNATURE : com.garena.pay.android.l.UNKNOWN_ERROR;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r2.equals("error_unauthenticated") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00ae, code lost:
    
        return com.garena.pay.android.l.INVALID_LOGIN_STATUS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r2.equals("error_params") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
    
        return com.garena.pay.android.l.ERROR_IN_PARAMS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r2.equals("error_invalid_cfg") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        return com.garena.pay.android.l.UNSUPPORTED_API;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r2.equals("error_open_id") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        if (r2.equals("error_not_found") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        if (r2.equals("cpf_limit_reached") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r2.equals("error_permission_denied") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r2.equals("error_token") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        return com.garena.pay.android.l.GOP_ERROR_TOKEN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r2.equals("error_param") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        if (r2.equals("invalid_token") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        if (r2.equals("unauthenticated") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.equals("error_resource_exhausted") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0069, code lost:
    
        return com.garena.pay.android.l.REQUEST_EXCEEDS_LIMIT;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.garena.pay.android.l b(com.beetalk.sdk.networking.b r2) {
        /*
            java.lang.String r0 = "dataResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = r2.b()
            com.garena.pay.android.l r1 = com.garena.pay.android.l.GOP_ERROR_SERVER
            com.garena.pay.android.l r0 = d(r0, r1)
            if (r0 != r1) goto Laf
            java.lang.String r2 = r2.b()
            int r0 = r2.hashCode()
            switch(r0) {
                case -1966938570: goto La3;
                case -1182679558: goto L97;
                case -835880527: goto L8b;
                case -821713002: goto L7f;
                case -817608446: goto L76;
                case -736647788: goto L6a;
                case -623480664: goto L5e;
                case -367534689: goto L55;
                case 138092537: goto L4c;
                case 290665061: goto L43;
                case 296700829: goto L39;
                case 386302298: goto L32;
                case 454295039: goto L28;
                case 497691631: goto L1e;
                default: goto L1c;
            }
        L1c:
            goto Lab
        L1e:
            java.lang.String r0 = "error_resource_exhausted"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L67
            goto Lab
        L28:
            java.lang.String r0 = "error_unauthenticated"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto Lac
            goto Lab
        L32:
            java.lang.String r0 = "error_server"
            r2.equals(r0)
            goto Lab
        L39:
            java.lang.String r0 = "error_params"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L88
            goto Lab
        L43:
            java.lang.String r0 = "error_invalid_cfg"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L73
            goto Lab
        L4c:
            java.lang.String r0 = "error_open_id"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L88
            goto Lab
        L55:
            java.lang.String r0 = "error_not_found"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L73
            goto Lab
        L5e:
            java.lang.String r0 = "cpf_limit_reached"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L67
            goto Lab
        L67:
            com.garena.pay.android.l r2 = com.garena.pay.android.l.REQUEST_EXCEEDS_LIMIT
            return r2
        L6a:
            java.lang.String r0 = "error_permission_denied"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L73
            goto Lab
        L73:
            com.garena.pay.android.l r2 = com.garena.pay.android.l.UNSUPPORTED_API
            return r2
        L76:
            java.lang.String r0 = "error_token"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L94
            goto Lab
        L7f:
            java.lang.String r0 = "error_param"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L88
            goto Lab
        L88:
            com.garena.pay.android.l r2 = com.garena.pay.android.l.ERROR_IN_PARAMS
            return r2
        L8b:
            java.lang.String r0 = "invalid_token"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L94
            goto Lab
        L94:
            com.garena.pay.android.l r2 = com.garena.pay.android.l.GOP_ERROR_TOKEN
            return r2
        L97:
            java.lang.String r0 = "error_no_policy_region"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto La0
            goto Lab
        La0:
            com.garena.pay.android.l r2 = com.garena.pay.android.l.UNSUPPORTED_REGION
            return r2
        La3:
            java.lang.String r0 = "unauthenticated"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto Lac
        Lab:
            return r1
        Lac:
            com.garena.pay.android.l r2 = com.garena.pay.android.l.INVALID_LOGIN_STATUS
            return r2
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.networking.r.b(com.beetalk.sdk.networking.b):com.garena.pay.android.l");
    }

    public static final com.garena.pay.android.l c(java.lang.String str) {
        return e(str, null, 2, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final com.garena.pay.android.l d(java.lang.String str, com.garena.pay.android.l lVar) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2054838772:
                    if (str.equals("server_error")) {
                        return com.garena.pay.android.l.GOP_ERROR_SERVER;
                    }
                    break;
                case -1970522959:
                    if (str.equals("auth_error")) {
                        return com.garena.pay.android.l.ERROR_GUEST_LOGIN;
                    }
                    break;
                case -1700264455:
                    if (str.equals("error_invalid_signature")) {
                        return com.garena.pay.android.l.INVALID_SIGNATURE;
                    }
                    break;
                case -1172553854:
                    if (str.equals("error_too_many_requests")) {
                        return com.garena.pay.android.l.TOO_MANY_REQUESTS;
                    }
                    break;
                case -847806252:
                    if (str.equals("invalid_grant")) {
                        return com.garena.pay.android.l.ACCESS_TOKEN_INVALID_GRANT;
                    }
                    break;
                case -818885283:
                    if (str.equals("error_scope")) {
                        return com.garena.pay.android.l.GOP_ERROR_SCOPE;
                    }
                    break;
                case -817608446:
                    if (str.equals("error_token")) {
                        return com.garena.pay.android.l.GOP_ERROR_TOKEN;
                    }
                    break;
                case -783947217:
                    if (str.equals("error_no_auth")) {
                        return com.garena.pay.android.l.NO_AUTH;
                    }
                    break;
                case -610623917:
                    if (str.equals("error_account_swapped")) {
                        return com.garena.pay.android.l.ACCOUNT_SECURITY_ALREADY_SWAPPED;
                    }
                    break;
                case -435389650:
                    if (str.equals("error_platform_linked")) {
                        return com.garena.pay.android.l.PLATFORM_ALREADY_LINKED;
                    }
                    break;
                case -95137703:
                    if (str.equals("error_token_session")) {
                        return com.garena.pay.android.l.ERROR_TOKEN_SESSION;
                    }
                    break;
                case 224059890:
                    if (str.equals("error_user_ban")) {
                        return com.garena.pay.android.l.ERROR_USER_BANNED;
                    }
                    break;
                case 296700829:
                    if (str.equals("error_params")) {
                        return com.garena.pay.android.l.ERROR_IN_PARAMS;
                    }
                    break;
                case 298509446:
                    if (str.equals("error_profile_linked")) {
                        return com.garena.pay.android.l.PROFILE_ALREADY_LINKED;
                    }
                    break;
                case 972718356:
                    if (str.equals("error_unsupported_platform")) {
                        return com.garena.pay.android.l.UNSUPPORTED_API;
                    }
                    break;
                case 2019871319:
                    if (str.equals("ssl_failure")) {
                        return com.garena.pay.android.l.NETWORK_CONNECTION_EXCEPTION;
                    }
                    break;
            }
        }
        return lVar == null ? com.garena.pay.android.l.GOP_ERROR_SERVER : lVar;
    }

    public static /* synthetic */ com.garena.pay.android.l e(java.lang.String str, com.garena.pay.android.l lVar, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            lVar = null;
        }
        return d(str, lVar);
    }
}
