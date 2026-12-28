package com.garena.pay.android;

import android.R;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.LinearLayout;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.EventCancelReq;
import com.garena.pay.android.n;
import g.AbstractActivityC1498j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGPayActivity extends AbstractActivityC1498j {

    /* renamed from: b1, reason: collision with root package name */
    private static final String f11948b1 = "GGPayActivity";

    /* renamed from: Z0, reason: collision with root package name */
    private p f11949Z0;

    /* renamed from: a1, reason: collision with root package name */
    private n f11950a1;

    class a implements n.f {
        a() {
        }

        @Override // com.garena.pay.android.n.f
        public void a(k1.e eVar) {
            C0713k.a("Recd result after payment completion: %s", eVar.g());
            if (GGPayActivity.this.f11949Z0 != null && GGPayActivity.this.f11949Z0.b() != null) {
                String c5 = GGPayActivity.this.f11949Z0.b().c();
                String a5 = GGPayActivity.this.f11949Z0.b().a();
                String b5 = com.beetalk.sdk.cache.h.a(GGPayActivity.this).b("KEY_EVENT_TXN_ID", "");
                C0713k.a("For event: itemId = " + c5 + ", eventId = " + a5 + ", txnId = " + b5, new Object[0]);
                if (k1.e.i(eVar.h()) && !l.PAYMENT_GENERAL_ERROR.b().equals(eVar.f()) && !l.PAYMENT_ERROR_PENDING_TRANSACTION.b().equals(eVar.f()) && !l.NETWORK_REQUEST_TIME_OUT.b().equals(eVar.f()) && !l.TOO_MANY_REQUESTS.b().equals(eVar.f()) && !TextUtils.isEmpty(c5) && !TextUtils.isEmpty(a5) && !TextUtils.isEmpty(b5)) {
                    com.beetalk.sdk.networking.service.E.D(EventCancelReq.a(GGPayActivity.this.f11949Z0, c5, a5, b5));
                }
            }
            GGPayActivity.this.f0(eVar);
        }
    }

    class b extends g.w {
        b(boolean z5) {
            super(z5);
        }

        @Override // g.w
        public void d() {
            GGPayActivity.this.f11950a1.z();
        }
    }

    private void e0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setId(Q2.d.f2115i);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        linearLayout.setMinimumHeight(point.y);
        linearLayout.setBackgroundColor(0);
        setContentView(linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(k1.e eVar) {
        this.f11949Z0 = null;
        int i5 = k1.e.i(eVar.h()) ? 0 : -1;
        Intent intent = new Intent();
        intent.putExtra("com.garena.pay.android.extras.result", eVar);
        setResult(i5, intent);
        finish();
        overridePendingTransition(0, R.anim.fade_out);
    }

    @Override // g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        C0713k.a("GGPayActivity onCreate() start...", new Object[0]);
        super.onCreate(bundle);
        e0();
        if (bundle != null) {
            this.f11949Z0 = (p) bundle.getSerializable("com.garena.pay.android.extras.pay_request");
        } else {
            this.f11949Z0 = (p) getIntent().getSerializableExtra("com.garena.pay.android.extras.pay_request");
        }
        p pVar = this.f11949Z0;
        if (pVar == null) {
            C0713k.a("GGPayActivity no request to process, finish...", new Object[0]);
            finish();
            return;
        }
        n nVar = new n(pVar);
        this.f11950a1 = nVar;
        nVar.F(this);
        this.f11950a1.G(new a());
        b().h(this, new b(true));
        C0713k.a("GGPayActivity onCreate() end...", new Object[0]);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Log.d(f11948b1, "onDestroy");
        n nVar = this.f11950a1;
        if (nVar != null) {
            nVar.A();
        }
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C0713k.a("GGPayActivity onNewIntent", new Object[0]);
        this.f11950a1.B(intent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C0713k.a("GGPayActivity onPause()", new Object[0]);
        com.beetalk.sdk.cache.e.d().c();
    }

    @Override // android.app.Activity
    protected void onResume() {
        p pVar;
        super.onResume();
        Log.d(f11948b1, "onResume");
        n nVar = this.f11950a1;
        if (nVar == null || (pVar = this.f11949Z0) == null) {
            return;
        }
        nVar.D(pVar);
    }

    @Override // g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("com.garena.pay.android.extras.pay_request", this.f11949Z0);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Log.d(f11948b1, "onStart");
        new com.beetalk.sdk.cache.i().b();
    }
}
