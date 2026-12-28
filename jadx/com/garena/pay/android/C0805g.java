package com.garena.pay.android;

import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.RebatesResp;
import com.garena.pay.android.C0802d;
import com.garena.pay.android.ndk.RebateOptionItem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* renamed from: com.garena.pay.android.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0805g implements c1.g {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0802d.m f12006a;

    C0805g(C0802d.m mVar) {
        this.f12006a = mVar;
    }

    @Override // c1.g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void a(c1.i iVar) {
        if (iVar.z()) {
            if (iVar.u() instanceof TimeoutException) {
                C0713k.c("getRebateIdList request timeout", new Object[0]);
                this.f12006a.a(l.NETWORK_REQUEST_TIME_OUT.b().intValue(), null);
            } else {
                this.f12006a.a(l.UNKNOWN_ERROR.b().intValue(), null);
            }
            return null;
        }
        RebatesResp rebatesResp = (RebatesResp) iVar.v();
        if (rebatesResp != null && rebatesResp.b() != l.SUCCESS.b().intValue()) {
            this.f12006a.a(rebatesResp.b(), null);
            return null;
        }
        if (rebatesResp == null || rebatesResp.j() == null) {
            this.f12006a.a(l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue(), null);
            return null;
        }
        List<RebateOptionItem> j5 = rebatesResp.j();
        ArrayList arrayList = new ArrayList();
        for (RebateOptionItem rebateOptionItem : j5) {
            if (rebateOptionItem.validToPurchase) {
                arrayList.add(Long.valueOf(rebateOptionItem.rebateId));
            }
        }
        this.f12006a.a(l.SUCCESS.b().intValue(), arrayList);
        return null;
    }
}
