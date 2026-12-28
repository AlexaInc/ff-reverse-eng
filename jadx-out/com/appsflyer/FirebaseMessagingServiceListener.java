package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FirebaseMessagingServiceListener extends com.google.firebase.messaging.FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(java.lang.String str) {
        com.appsflyer.AppsFlyerLib.getInstance().updateServerUninstallToken(getApplicationContext(), str);
    }
}
