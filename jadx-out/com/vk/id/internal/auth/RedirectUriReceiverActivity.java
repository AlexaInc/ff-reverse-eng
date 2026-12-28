package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RedirectUriReceiverActivity extends android.app.Activity {
    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.net.Uri data = getIntent().getData();
        if (data != null) {
            startActivity(com.vk.id.internal.auth.AuthActivity.Companion.createRedirectUriHandlingIntent$vkid_release(this, data));
        }
        finish();
    }
}
