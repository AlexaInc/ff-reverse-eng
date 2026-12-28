package com.twitter.sdk.android.core.identity;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OAuthActivity extends g.AbstractActivityC1982j implements com.twitter.sdk.android.core.identity.a.d {

    /* renamed from: Z0, reason: collision with root package name */
    com.twitter.sdk.android.core.identity.a f22763Z0;

    /* renamed from: a1, reason: collision with root package name */
    private android.widget.ProgressBar f22764a1;

    class a extends g.w {
        a(boolean z9) {
            super(z9);
        }

        @Override // g.w
        public void d() {
            com.twitter.sdk.android.core.identity.OAuthActivity.this.f22763Z0.m(0, new com.twitter.sdk.android.core.p("Authorization failed, request was canceled."));
        }
    }

    @Override // g.AbstractActivityC1982j, androidx.core.app.g, android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(Q2.e.f3534g);
        this.f22764a1 = (android.widget.ProgressBar) findViewById(Q2.d.f3525s);
        this.f22764a1.setVisibility(bundle != null ? bundle.getBoolean("progress", false) : true ? 0 : 8);
        com.twitter.sdk.android.core.identity.a aVar = new com.twitter.sdk.android.core.identity.a(this.f22764a1, new com.beetalk.sdk.helper.r(this), (com.twitter.sdk.android.core.TwitterAuthConfig) getIntent().getParcelableExtra("auth_config"), new com.twitter.sdk.android.core.internal.oauth.OAuth1aService(com.twitter.sdk.android.core.u.f(), new B6.g()), this);
        this.f22763Z0 = aVar;
        aVar.s();
        b().h(this, new com.twitter.sdk.android.core.identity.OAuthActivity.a(true));
    }

    @Override // g.AbstractActivityC1982j, androidx.core.app.g, android.app.Activity
    protected void onSaveInstanceState(android.os.Bundle bundle) {
        if (this.f22764a1.getVisibility() == 0) {
            bundle.putBoolean("progress", true);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.twitter.sdk.android.core.identity.a.d
    public void t(int i9, android.content.Intent intent) {
        setResult(i9, intent);
        finish();
    }
}
