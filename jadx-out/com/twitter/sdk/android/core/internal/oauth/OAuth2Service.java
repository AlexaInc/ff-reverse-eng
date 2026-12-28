package com.twitter.sdk.android.core.internal.oauth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OAuth2Service extends com.twitter.sdk.android.core.internal.oauth.e {

    /* renamed from: e, reason: collision with root package name */
    com.twitter.sdk.android.core.internal.oauth.OAuth2Service.OAuth2Api f22778e;

    interface OAuth2Api {
        @N8.k({"Content-Type: application/x-www-form-urlencoded;charset=UTF-8"})
        @N8.o("/oauth2/token")
        @N8.e
        L8.InterfaceC0500b<com.twitter.sdk.android.core.internal.oauth.OAuth2Token> getAppAuthToken(@N8.i("Authorization") java.lang.String str, @N8.c("grant_type") java.lang.String str2);

        @N8.o("/1.1/guest/activate.json")
        L8.InterfaceC0500b<java.lang.Object> getGuestToken(@N8.i("Authorization") java.lang.String str);
    }

    public OAuth2Service(com.twitter.sdk.android.core.u uVar, B6.g gVar) {
        super(uVar, gVar);
        this.f22778e = (com.twitter.sdk.android.core.internal.oauth.OAuth2Service.OAuth2Api) b().b(com.twitter.sdk.android.core.internal.oauth.OAuth2Service.OAuth2Api.class);
    }
}
