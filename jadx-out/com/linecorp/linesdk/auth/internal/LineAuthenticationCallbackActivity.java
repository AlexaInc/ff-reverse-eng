package com.linecorp.linesdk.auth.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineAuthenticationCallbackActivity extends android.app.Activity {
    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.content.Intent intent = new android.content.Intent(this, (java.lang.Class<?>) com.linecorp.linesdk.auth.internal.LineAuthenticationActivity.class);
        intent.setData(getIntent().getData());
        intent.setFlags(335544320);
        startActivity(intent);
        finish();
    }
}
