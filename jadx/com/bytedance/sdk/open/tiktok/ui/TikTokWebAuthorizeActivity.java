package com.bytedance.sdk.open.tiktok.ui;

import F1.d;
import K1.a;
import M1.b;
import Q1.e;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.RelativeLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TikTokWebAuthorizeActivity extends a {

    /* renamed from: y, reason: collision with root package name */
    private G1.a f10940y;

    @Override // K1.a
    protected void A() {
        RelativeLayout relativeLayout = this.f1144h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        }
    }

    @Override // K1.a
    protected String i() {
        return "/platform/oauth/connect/";
    }

    @Override // K1.a
    protected String j() {
        return "open-api.tiktok.com";
    }

    @Override // K1.a
    protected String k() {
        return "open-api.tiktok.com";
    }

    @Override // K1.a
    protected boolean m(Intent intent, L1.a aVar) {
        return this.f10940y.a(intent, aVar);
    }

    @Override // K1.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f10940y = d.a(this);
        super.onCreate(bundle);
        e.a(this, 0);
    }

    @Override // K1.a
    protected boolean s() {
        return true;
    }

    @Override // K1.a
    protected void y(J1.a aVar, b bVar) {
        if (bVar != null && this.f1140d != null) {
            if (bVar.f1305c == null) {
                bVar.f1305c = new Bundle();
            }
            bVar.f1305c.putString("wap_authorize_url", this.f1140d.getUrl());
        }
        z("tiktokapi.TikTokEntryActivity", aVar, bVar);
    }
}
