package com.garena.pay.android;

import com.beetalk.sdk.networking.model.ChannelsResp;
import com.garena.pay.android.C0802d;
import com.garena.pay.android.data.GGPayment;
import java.util.concurrent.TimeoutException;

/* renamed from: com.garena.pay.android.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0803e implements c1.g {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0802d.k f12004a;

    C0803e(C0802d.k kVar) {
        this.f12004a = kVar;
    }

    @Override // c1.g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void a(c1.i iVar) {
        if (iVar.z()) {
            if (iVar.u() instanceof TimeoutException) {
                this.f12004a.onResultObtained(null, new TimeoutException("Connection Timed Out"));
            } else {
                this.f12004a.onResultObtained(null, iVar.u());
            }
            return null;
        }
        ChannelsResp channelsResp = (ChannelsResp) iVar.v();
        if (channelsResp != null && channelsResp.b() != l.SUCCESS.b().intValue()) {
            this.f12004a.onResultObtained(null, new W2.b(l.c(channelsResp.b())));
            return null;
        }
        if (channelsResp == null || channelsResp.j() == null || channelsResp.j().isEmpty()) {
            this.f12004a.onResultObtained(null, new Exception("Response was null or not correct"));
            return null;
        }
        this.f12004a.onResultObtained(((GGPayment.PaymentChannel) channelsResp.j().get(0)).d(), null);
        return null;
    }
}
