package com.beetalk.sdk.networking.service;

import android.content.Context;
import com.android.billingclient.api.Purchase;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.ChannelsResp;
import com.beetalk.sdk.networking.model.CommitReq;
import com.beetalk.sdk.networking.model.CommitResp;
import com.beetalk.sdk.networking.model.EventCancelResp;
import com.beetalk.sdk.networking.model.EventInitResp;
import com.beetalk.sdk.networking.model.EventPricingResp;
import com.beetalk.sdk.networking.model.LessIsMoreEventsResp;
import com.beetalk.sdk.networking.model.PaymentEligibility;
import com.beetalk.sdk.networking.model.RebatesResp;
import com.beetalk.sdk.networking.model.TestChannelCommitReq;
import com.beetalk.sdk.networking.t;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.data.GGRebateOptionsRequest;
import com.garena.pay.android.data.PaymentEligibilityReqParams;
import com.garena.pay.android.ndk.RebateOptionItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import k1.C1678a;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class E {
    private static c1.i A(final com.garena.pay.android.p pVar, final Map map) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.GET, map).k(E.B()).g(A0.n());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.n
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.b(com.garena.pay.android.p.this, iVar);
            }
        }, c1.i.f9283i);
    }

    private static String B() {
        return C0755s.w().s();
    }

    private static Z7.z C() {
        return com.beetalk.sdk.networking.m.f10377a.q(B(), false);
    }

    public static c1.i D(final Map map) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.POST, map).k(E.B()).g(A0.L());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.t
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.d(iVar);
            }
        }, c1.i.f9283i);
    }

    public static c1.i E(final Map map) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.A
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.POST, map).k(E.B()).g(A0.M());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.B
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.m(iVar);
            }
        }, c1.i.f9283i);
    }

    public static void F(h.e eVar, Map map) {
        new com.beetalk.sdk.networking.h(h.d.POST, map).k(B()).f(A0.O(), eVar);
    }

    public static /* synthetic */ ChannelsResp b(com.garena.pay.android.p pVar, c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return ChannelsResp.l((String) iVar.v(), pVar.c().m());
    }

    public static /* synthetic */ EventCancelResp d(c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return EventCancelResp.j((String) iVar.v());
    }

    public static /* synthetic */ PaymentEligibility g(C1678a c1678a, String str, Integer num, com.garena.pay.android.E e5, com.garena.pay.android.p pVar) {
        try {
            JSONObject jSONObject = new JSONObject(new com.beetalk.sdk.networking.h(h.d.GET, PaymentEligibilityReqParams.a(c1678a, str, num, e5, pVar)).k(B()).g(A0.A()));
            int optInt = jSONObject.optInt("result", com.beetalk.sdk.networking.s.ERR_PARSE.b());
            if (optInt == com.beetalk.sdk.networking.s.SUCCESS.b()) {
                return new PaymentEligibility(jSONObject, e5);
            }
            throw new W2.b(com.beetalk.sdk.networking.r.a(optInt));
        } catch (Exception unused) {
            throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
        }
    }

    public static /* synthetic */ CommitResp j(c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return CommitResp.s((String) iVar.v());
    }

    public static /* synthetic */ EventInitResp m(c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return EventInitResp.j((String) iVar.v());
    }

    public static /* synthetic */ ChannelsResp n(com.garena.pay.android.p pVar, Context context, c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        ChannelsResp k5 = ChannelsResp.k((String) iVar.v());
        if (k5.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
            return k5;
        }
        long m5 = pVar.c().m();
        if (m5 == 0) {
            k5.m(com.garena.pay.android.helper.b.b(k5.j()));
            return k5;
        }
        if (m5 != -1) {
            k5.m(com.garena.pay.android.helper.b.a(k5.j()));
            return k5;
        }
        List j5 = k5.j();
        if (j5 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = j5.iterator();
        while (it.hasNext()) {
            for (GGPayment.Denomination denomination : ((GGPayment.PaymentChannel) it.next()).d()) {
                if (denomination.g() != 0) {
                    arrayList.add(Long.valueOf(denomination.g()));
                }
            }
        }
        if (arrayList.isEmpty()) {
            k5.m(com.garena.pay.android.helper.b.a(k5.j()));
            return k5;
        }
        GGRebateOptionsRequest.GGRebateOptionsRequestBuilder gGRebateOptionsRequestBuilder = new GGRebateOptionsRequest.GGRebateOptionsRequestBuilder();
        gGRebateOptionsRequestBuilder.b(X.J()).d(C0755s.w().C()).e(C0755s.w().D().intValue()).i(C0755s.w().H().c()).h(pVar.c().f()).g(pVar.c().p()).f(arrayList).c(pVar.c().k());
        List<RebateOptionItem> j6 = RebatesResp.k(new com.beetalk.sdk.networking.h(h.d.GET, gGRebateOptionsRequestBuilder.a().a(context)).k(B()).g(A0.N())).j();
        if (j6 == null) {
            return null;
        }
        Iterator it2 = j5.iterator();
        while (it2.hasNext()) {
            for (GGPayment.Denomination denomination2 : ((GGPayment.PaymentChannel) it2.next()).d()) {
                for (RebateOptionItem rebateOptionItem : j6) {
                    if (rebateOptionItem.rebateId == denomination2.g()) {
                        denomination2.n(rebateOptionItem.name);
                    }
                }
            }
        }
        k5.m(com.garena.pay.android.helper.b.a(j5));
        return k5;
    }

    public static /* synthetic */ RebatesResp o(c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return RebatesResp.k((String) iVar.v());
    }

    public static /* synthetic */ EventPricingResp p(c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return EventPricingResp.l((String) iVar.v());
    }

    public static /* synthetic */ LessIsMoreEventsResp q(c1.i iVar) {
        if (iVar.z() || iVar.v() == null) {
            throw new IOException();
        }
        return LessIsMoreEventsResp.j((String) iVar.v());
    }

    public static c1.i t(final C1678a c1678a, final String str, final com.garena.pay.android.E e5, final com.garena.pay.android.p pVar, final Integer num) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return E.g(C1678a.this, str, num, e5, pVar);
            }
        });
    }

    public static c1.i u(Context context, Purchase purchase, int i5, int i6, String str) {
        final Map a5 = CommitReq.a(purchase, i5, i6, str);
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.POST, a5).k(E.B()).g(A0.z());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.r
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.j(iVar);
            }
        }, c1.i.f9283i);
    }

    public static c1.i v(final int i5, final int i6, final String str) {
        final C1678a H5;
        final C0755s w5 = C0755s.w();
        return (w5 == null || (H5 = w5.H()) == null) ? c1.i.s(new W2.b(com.garena.pay.android.l.ERROR_TOKEN_SESSION)) : c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String n5;
                n5 = com.beetalk.sdk.networking.t.b().n(A0.S(), null, TestChannelCommitReq.a(i5, i6, str, r3, H5), true, w5.s(), E.C(), false, t.c.f10449a);
                return n5;
            }
        }).A(new c1.g() { // from class: com.beetalk.sdk.networking.service.p
            @Override // c1.g
            public final Object a(c1.i iVar) {
                CommitResp s5;
                s5 = CommitResp.s((String) iVar.v());
                return s5;
            }
        });
    }

    public static c1.i w(final Map map) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.GET, map).k(E.B()).g(A0.u());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.v
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.p(iVar);
            }
        }, c1.i.f9283i);
    }

    public static c1.i x(final Map map) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.w
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.GET, map).k(E.B()).g(A0.t());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.x
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.q(iVar);
            }
        }, c1.i.f9283i);
    }

    public static c1.i y(final Map map) {
        return c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.GET, map).k(E.B()).g(A0.N());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.z
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.o(iVar);
            }
        }, c1.i.f9283i);
    }

    public static c1.i z(final Context context, final com.garena.pay.android.p pVar, final Map map) {
        return pVar.c().c() == 1 ? A(pVar, map) : c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.service.C
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g5;
                g5 = new com.beetalk.sdk.networking.h(h.d.GET, map).k(E.B()).g(A0.m());
                return g5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.service.D
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return E.n(com.garena.pay.android.p.this, context, iVar);
            }
        }, c1.i.f9283i);
    }
}
