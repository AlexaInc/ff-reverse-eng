package com.bytedance.sdk.open.tiktok.ui;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TikTokWebAuthorizeActivity extends K1.a {

    /* renamed from: y, reason: collision with root package name */
    private G1.a f14023y;

    @Override // K1.a
    protected void A() {
        android.widget.RelativeLayout relativeLayout = this.f1932h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(android.graphics.Color.parseColor("#FFFFFF"));
        }
    }

    @Override // K1.a
    protected java.lang.String i() {
        return "/platform/oauth/connect/";
    }

    @Override // K1.a
    protected java.lang.String j() {
        return "open-api.tiktok.com";
    }

    @Override // K1.a
    protected java.lang.String k() {
        return "open-api.tiktok.com";
    }

    @Override // K1.a
    protected boolean m(android.content.Intent intent, L1.a aVar) {
        return this.f14023y.a(intent, aVar);
    }

    @Override // K1.a, android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        this.f14023y = F1.d.a(this);
        super.onCreate(bundle);
        Q1.e.a(this, 0);
    }

    @Override // K1.a
    protected boolean s() {
        return true;
    }

    @Override // K1.a
    protected void y(J1.a aVar, M1.b bVar) {
        if (bVar != null && this.f1928d != null) {
            if (bVar.f2353c == null) {
                bVar.f2353c = new android.os.Bundle();
            }
            bVar.f2353c.putString("wap_authorize_url", this.f1928d.getUrl());
        }
        z("tiktokapi.TikTokEntryActivity", aVar, bVar);
    }
}
