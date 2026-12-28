package com.beetalk.sdk.plugin.impl.tiktok;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TiktokShareResponseActivity extends Activity implements L1.a {

    /* renamed from: a, reason: collision with root package name */
    private G1.a f10551a;

    private f d() {
        return (f) com.beetalk.sdk.plugin.c.k().l("tiktok.share");
    }

    @Override // L1.a
    public void a(M1.b bVar) {
        d().r(bVar);
        finish();
    }

    @Override // L1.a
    public void c(Intent intent) {
        d().q(intent);
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        G1.a a5 = F1.d.a(this);
        this.f10551a = a5;
        a5.a(getIntent(), this);
    }

    @Override // L1.a
    public void b(M1.a aVar) {
    }
}
