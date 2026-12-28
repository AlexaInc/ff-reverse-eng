package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface AccountService {
    @N8.f("/1.1/account/verify_credentials.json")
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.User> verifyCredentials(@N8.t("include_entities") java.lang.Boolean bool, @N8.t("skip_status") java.lang.Boolean bool2, @N8.t("include_email") java.lang.Boolean bool3);
}
