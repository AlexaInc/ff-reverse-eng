package com.linecorp.linesdk.auth.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineAuthenticationActivity extends android.app.Activity {

    /* renamed from: a, reason: collision with root package name */
    private boolean f22651a = false;

    /* renamed from: b, reason: collision with root package name */
    private com.linecorp.linesdk.auth.internal.LineAuthenticationStatus f22652b;

    /* renamed from: c, reason: collision with root package name */
    private com.linecorp.linesdk.auth.internal.c f22653c;

    private com.linecorp.linesdk.auth.internal.LineAuthenticationStatus a(android.os.Bundle bundle) {
        if (bundle == null) {
            return new com.linecorp.linesdk.auth.internal.LineAuthenticationStatus();
        }
        com.linecorp.linesdk.auth.internal.LineAuthenticationStatus lineAuthenticationStatus = (com.linecorp.linesdk.auth.internal.LineAuthenticationStatus) bundle.getParcelable("authentication_status");
        return lineAuthenticationStatus == null ? new com.linecorp.linesdk.auth.internal.LineAuthenticationStatus() : lineAuthenticationStatus;
    }

    public static android.content.Intent b(android.content.Context context, com.linecorp.linesdk.auth.LineAuthenticationConfig lineAuthenticationConfig, com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams) {
        android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.linecorp.linesdk.auth.internal.LineAuthenticationActivity.class);
        intent.putExtra("authentication_config", lineAuthenticationConfig);
        intent.putExtra("authentication_params", lineAuthenticationParams);
        return intent;
    }

    public static com.linecorp.linesdk.auth.LineLoginResult c(android.content.Intent intent) {
        com.linecorp.linesdk.auth.LineLoginResult lineLoginResult = (com.linecorp.linesdk.auth.LineLoginResult) intent.getParcelableExtra("authentication_result");
        return lineLoginResult == null ? com.linecorp.linesdk.auth.LineLoginResult.B("Authentication result is not found.") : lineLoginResult;
    }

    void d(com.linecorp.linesdk.auth.LineLoginResult lineLoginResult) {
        com.linecorp.linesdk.auth.internal.LineAuthenticationStatus lineAuthenticationStatus = this.f22652b;
        if (lineAuthenticationStatus == null) {
            finish();
            return;
        }
        if ((lineAuthenticationStatus.r() != com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.STARTED || this.f22651a) && this.f22652b.r() != com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INTENT_HANDLED) {
            return;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.putExtra("authentication_result", lineLoginResult);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i9, int i10, android.content.Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (this.f22652b.r() == com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.STARTED) {
            this.f22653c.l(i9, i10, intent);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(o6.j.f29799b);
        android.content.Intent intent = getIntent();
        android.net.Uri data = intent.getData();
        if (data != null && data.getScheme().equals("lineauth")) {
            com.linecorp.linesdk.auth.internal.c.m(intent);
            finish();
            return;
        }
        com.linecorp.linesdk.auth.LineAuthenticationConfig lineAuthenticationConfig = (com.linecorp.linesdk.auth.LineAuthenticationConfig) intent.getParcelableExtra("authentication_config");
        com.linecorp.linesdk.auth.LineAuthenticationParams lineAuthenticationParams = (com.linecorp.linesdk.auth.LineAuthenticationParams) intent.getParcelableExtra("authentication_params");
        if (lineAuthenticationConfig == null || lineAuthenticationParams == null) {
            d(com.linecorp.linesdk.auth.LineLoginResult.B("The requested parameter is illegal."));
            return;
        }
        com.linecorp.linesdk.auth.internal.LineAuthenticationStatus a9 = a(bundle);
        this.f22652b = a9;
        this.f22653c = new com.linecorp.linesdk.auth.internal.c(this, lineAuthenticationConfig, a9, lineAuthenticationParams);
    }

    @Override // android.app.Activity
    protected void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        if (this.f22652b.r() == com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.STARTED) {
            this.f22653c.k(intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f22652b.r() == com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INIT) {
            this.f22653c.n();
        } else if (this.f22652b.r() != com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INTENT_RECEIVED) {
            this.f22653c.j();
        }
        this.f22651a = false;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("authentication_status", this.f22652b);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f22651a = true;
    }
}
