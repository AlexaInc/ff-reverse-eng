package com.garena.pay.android;

import android.R;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.ProgressBar;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.M;
import com.beetalk.sdk.networking.model.ChannelsResp;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.n;
import com.garena.pay.android.view.a;
import com.garena.pay.android.view.h;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class n implements Serializable {
    private static final long serialVersionUID = 5499993499619709132L;

    /* renamed from: c, reason: collision with root package name */
    private p f12129c;

    /* renamed from: e, reason: collision with root package name */
    private transient GGPayActivity f12131e;

    /* renamed from: f, reason: collision with root package name */
    private transient ProgressDialog f12132f;

    /* renamed from: g, reason: collision with root package name */
    private transient f f12133g;

    /* renamed from: h, reason: collision with root package name */
    private c1.i f12134h;

    /* renamed from: a, reason: collision with root package name */
    private LinkedHashMap f12127a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    private q f12128b = null;

    /* renamed from: d, reason: collision with root package name */
    private g f12130d = g.INIT;

    class a implements c1.g {
        a() {
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            n.this.w();
            if (iVar.z() || iVar.v() == null) {
                n.this.r(l.PAYMENT_NETWORK_CONNECTION_EXCEPTION);
                return null;
            }
            ChannelsResp channelsResp = (ChannelsResp) iVar.v();
            C0713k.a("Response Recd from Server: %s", channelsResp);
            if (channelsResp.b() != l.SUCCESS.b().intValue()) {
                n.this.r(l.c(channelsResp.b()));
                return null;
            }
            n.this.E();
            return null;
        }
    }

    class b implements c1.g {

        class a implements c1.g {
            a() {
            }

            @Override // c1.g
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(c1.i iVar) {
                n.this.w();
                if (!iVar.z() && !iVar.x() && iVar.v() != null) {
                    n.this.y((k1.e) iVar.v());
                    return null;
                }
                if (n.this.f12129c.e() != null) {
                    n nVar = n.this;
                    nVar.t(l.NOT_ELIGIBLE, nVar.f12129c.e(), n.this.f12129c.f());
                } else {
                    Exception u5 = iVar.u();
                    l lVar = l.PAYMENT_CANNOT_START_ACTIVITY;
                    if (u5 instanceof W2.b) {
                        lVar = ((W2.b) u5).a();
                    }
                    n.this.s(lVar, u5 != null ? u5.getMessage() : "");
                }
                return null;
            }
        }

        b() {
        }

        public static /* synthetic */ Object b(b bVar, c1.i iVar) {
            bVar.getClass();
            if (!iVar.z() && !iVar.x()) {
                n.this.y((k1.e) iVar.v());
                return null;
            }
            n.this.r(M.f(iVar.u()).d());
            return null;
        }

        @Override // c1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (!TextUtils.isEmpty(n.this.f12129c.a())) {
                n nVar = n.this;
                nVar.f12128b = (q) nVar.f12127a.get(String.valueOf(n.this.f12129c.a()));
            }
            if (n.this.f12128b == null && n.this.f12127a.size() == 1 && n.this.f12130d == g.CHOOSE_CHANNEL) {
                Iterator it = n.this.f12127a.values().iterator();
                while (it.hasNext()) {
                    n.this.f12128b = (q) it.next();
                }
            }
            if (n.this.f12128b != null && n.this.f12129c.b() == null) {
                if (n.this.f12128b.m()) {
                    n.this.f12130d = g.READY_TO_PAY;
                } else {
                    n.this.f12129c.l(n.this.f12128b.c());
                    n.this.f12130d = g.CHOOSE_ITEM;
                }
            }
            if (n.this.f12128b != null && n.this.f12129c.b() != null) {
                n.this.f12129c.l(n.this.f12128b.c());
                n.this.f12130d = g.READY_TO_PAY;
            }
            int i5 = e.f12140a[n.this.f12130d.ordinal()];
            if (i5 == 1) {
                n.this.H();
                return null;
            }
            if (i5 == 2) {
                n.this.I();
                return null;
            }
            if (i5 != 3) {
                return null;
            }
            if (D2.a.f344a.d()) {
                C2.b.b(n.this.f12129c).l(new c1.g() { // from class: com.garena.pay.android.o
                    @Override // c1.g
                    public final Object a(c1.i iVar2) {
                        return n.b.b(n.b.this, iVar2);
                    }
                }, c1.i.f9285k);
            } else if (n.this.f12128b != null) {
                n.this.J();
                n.this.f12128b.q(n.this.f12131e, n.this.f12129c, n.this.f12129c.b().c()).l(new a(), c1.i.f9285k);
            } else {
                n.this.r(l.PAYMENT_CANNOT_START_ACTIVITY);
            }
            n.this.f12130d = g.DONE;
            return null;
        }
    }

    class c implements h.b {
        c() {
        }

        @Override // com.garena.pay.android.view.h.b
        public void a() {
            C0713k.a("User Dismissed the Dialog Box. Therefore invoking failed to pay", new Object[0]);
            n.this.r(l.PAYMENT_USER_CANCELLED);
        }

        @Override // com.garena.pay.android.view.h.b
        public void b(q qVar) {
            n.this.f12130d = g.CHOOSE_ITEM;
            n.this.f12128b = qVar;
            n.this.f12129c.l(n.this.f12128b.c());
            n.this.E();
        }
    }

    class d implements a.b {
        d() {
        }

        @Override // com.garena.pay.android.view.a.b
        public void a() {
            C0713k.a("User Dismissed the Dialog Box. Therefore invoking failed to pay", new Object[0]);
            n.this.r(l.PAYMENT_USER_CANCELLED);
        }

        @Override // com.garena.pay.android.view.a.b
        public void b(GGPayment.Denomination denomination) {
            n.this.f12130d = g.READY_TO_PAY;
            n.this.f12129c.j(denomination);
            n.this.E();
            C0713k.a("We have a denomination chosen %s Continue with payment next step", denomination.d());
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12140a;

        static {
            int[] iArr = new int[g.values().length];
            f12140a = iArr;
            try {
                iArr[g.CHOOSE_CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12140a[g.CHOOSE_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12140a[g.READY_TO_PAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    interface f {
        void a(k1.e eVar);
    }

    private enum g {
        INIT(0),
        CHOOSE_CHANNEL(1),
        CHOOSE_ITEM(2),
        READY_TO_PAY(3),
        DONE(4);


        /* renamed from: a, reason: collision with root package name */
        private final int f12147a;

        g(int i5) {
            this.f12147a = i5;
        }

        public int b() {
            return this.f12147a;
        }

        public g c() {
            g gVar = INIT;
            return this == gVar ? gVar : d(b() - 1);
        }

        public g d(int i5) {
            return (i5 < 0 || i5 > 4) ? DONE : values()[i5];
        }
    }

    public n(p pVar) {
        this.f12129c = pVar;
        x();
    }

    private LinkedHashMap C(p pVar, ChannelsResp channelsResp) {
        Integer num;
        Integer num2;
        C0713k.a("JSON From Payment Server %s", channelsResp);
        List<GGPayment.PaymentChannel> j5 = channelsResp.j();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (j5 != null) {
            for (GGPayment.PaymentChannel paymentChannel : j5) {
                if (paymentChannel.d() != null && !paymentChannel.d().isEmpty() && paymentChannel.a().equalsIgnoreCase(String.valueOf(A0.k.a()))) {
                    GGPayment c5 = pVar.c();
                    if (c5 != null) {
                        num = Integer.valueOf(c5.f());
                        num2 = Integer.valueOf(c5.p());
                    } else {
                        num = null;
                        num2 = null;
                    }
                    C c6 = new C(this.f12131e, num, num2);
                    c6.p(paymentChannel);
                    c6.J();
                    linkedHashMap.put(String.valueOf(A0.k.a()), c6);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f12134h.k(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        com.garena.pay.android.view.h.a(false);
        com.garena.pay.android.view.a.a(false);
        com.garena.pay.android.view.h.c(new c());
        com.garena.pay.android.view.h.b(u(), this.f12127a);
        com.garena.pay.android.view.h.d(u().findViewById(Q2.d.f2115i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        com.garena.pay.android.view.h.a(false);
        com.garena.pay.android.view.a.a(false);
        com.garena.pay.android.view.a.c(new d());
        com.garena.pay.android.view.a.b(u(), this.f12129c.d(), this.f12129c.h());
        com.garena.pay.android.view.a.d(u().findViewById(Q2.d.f2115i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f12132f == null) {
            this.f12132f = new ProgressDialog(u());
        }
        this.f12132f.setCancelable(false);
        this.f12132f.show();
        this.f12132f.setContentView(new ProgressBar(u()));
    }

    private void K(p pVar) {
        J();
        this.f12134h.l(new a(), c1.i.f9285k);
    }

    public static /* synthetic */ ChannelsResp a(n nVar, c1.i iVar) {
        nVar.getClass();
        if (iVar.z() || iVar.v() == null) {
            return (ChannelsResp) iVar.v();
        }
        ChannelsResp channelsResp = (ChannelsResp) iVar.v();
        C0713k.a("Response Recd from Server: %s", channelsResp);
        if (channelsResp.b() != l.SUCCESS.b().intValue()) {
            return (ChannelsResp) iVar.v();
        }
        nVar.f12127a = nVar.C(nVar.f12129c, channelsResp);
        return (ChannelsResp) iVar.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(l lVar) {
        s(lVar, lVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(l lVar, String str) {
        y(k1.e.b(this.f12129c, lVar, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(l lVar, String str, Map map) {
        y(k1.e.c(this.f12129c, lVar, str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        ProgressDialog progressDialog = this.f12132f;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    private c1.i x() {
        if (this.f12134h == null) {
            this.f12134h = com.beetalk.sdk.cache.e.d().e(v(), false, this.f12129c).k(new c1.g() { // from class: com.garena.pay.android.m
                @Override // c1.g
                public final Object a(c1.i iVar) {
                    return n.a(n.this, iVar);
                }
            });
        }
        return this.f12134h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(k1.e eVar) {
        f fVar;
        if (eVar == null || (fVar = this.f12133g) == null) {
            return;
        }
        fVar.a(eVar);
    }

    void A() {
        Iterator it = this.f12127a.values().iterator();
        while (it.hasNext()) {
            ((q) it.next()).n();
        }
        ProgressDialog progressDialog = this.f12132f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f12132f = null;
        }
        com.garena.pay.android.view.a.a(false);
    }

    void B(Intent intent) {
        q qVar = this.f12128b;
        if (qVar != null) {
            qVar.o(intent);
        }
    }

    void D(p pVar) {
        g gVar = this.f12130d;
        if (gVar == g.DONE) {
            return;
        }
        if (this.f12129c != null && gVar != g.INIT) {
            E();
        } else {
            this.f12130d = g.CHOOSE_CHANNEL;
            K(pVar);
        }
    }

    void F(GGPayActivity gGPayActivity) {
        this.f12131e = gGPayActivity;
    }

    void G(f fVar) {
        this.f12133g = fVar;
    }

    Activity u() {
        return this.f12131e;
    }

    Context v() {
        return this.f12131e;
    }

    void z() {
        g c5 = this.f12130d.c();
        this.f12130d = c5;
        if (c5 != g.INIT && this.f12129c != null) {
            E();
        } else {
            u().finish();
            u().overridePendingTransition(0, R.anim.fade_out);
        }
    }
}
