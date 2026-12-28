package com.garena.pay.android;

import com.beetalk.sdk.networking.model.AppItemsResp;
import com.garena.pay.android.C0802d;
import java.util.concurrent.TimeoutException;

/* renamed from: com.garena.pay.android.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0804f implements c1.g {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0802d.q f12005a;

    C0804f(C0802d.q qVar) {
        this.f12005a = qVar;
    }

    @Override // c1.g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void a(c1.i iVar) {
        if (iVar.z()) {
            if (iVar.u() instanceof TimeoutException) {
                this.f12005a.onResultObtained(null, new TimeoutException("Connection Timed Out"));
            } else {
                this.f12005a.onResultObtained(null, iVar.u());
            }
            return null;
        }
        AppItemsResp appItemsResp = (AppItemsResp) iVar.v();
        if (appItemsResp != null && appItemsResp.b() != l.SUCCESS.b().intValue()) {
            this.f12005a.onResultObtained(null, new W2.b(l.c(appItemsResp.b())));
            return null;
        }
        if (appItemsResp == null || appItemsResp.j() == null) {
            this.f12005a.onResultObtained(null, new Exception(l.NETWORK_RESPONSE_PARSE_FAIL.d()));
            return null;
        }
        this.f12005a.onResultObtained(appItemsResp.j(), null);
        return null;
    }
}
