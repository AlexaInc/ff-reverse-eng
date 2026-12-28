package com.garena.pay.android;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractActivityC0504h;
import androidx.lifecycle.AbstractC0508d;
import androidx.lifecycle.InterfaceC0509e;
import androidx.lifecycle.InterfaceC0521q;
import com.android.billingclient.api.C0649i;
import com.android.billingclient.api.C0650j;
import com.android.billingclient.api.C0656p;
import com.android.billingclient.api.C0660u;
import com.android.billingclient.api.C0662w;
import com.android.billingclient.api.InterfaceC0657q;
import com.android.billingclient.api.Purchase;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.BaseResp;
import com.beetalk.sdk.networking.model.CommitResp;
import com.beetalk.sdk.networking.model.PaymentEligibility;
import com.garena.pay.android.data.ConsumeResult;
import com.garena.pay.android.data.GGPayment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import k1.C1678a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C extends q implements InterfaceC0521q {
    private static final long serialVersionUID = 6154860243536974973L;

    /* renamed from: b, reason: collision with root package name */
    private final transient Context f11905b;

    /* renamed from: c, reason: collision with root package name */
    private transient InterfaceC0521q f11906c;

    /* renamed from: d, reason: collision with root package name */
    private transient c1.j f11907d;

    /* renamed from: e, reason: collision with root package name */
    private transient c1.j f11908e;

    /* renamed from: f, reason: collision with root package name */
    private final k f11909f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.lifecycle.B f11910g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f11911h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f11912i;

    /* renamed from: j, reason: collision with root package name */
    public String f11913j;

    /* renamed from: k, reason: collision with root package name */
    public String f11914k;

    class a implements androidx.lifecycle.B {
        a() {
        }

        @Override // androidx.lifecycle.B
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void d(C0650j c0650j) {
            if (c0650j == null) {
                return;
            }
            if (c0650j.c() == -1) {
                C.this.O();
            } else {
                C.this.P(c0650j);
            }
        }
    }

    class b implements InterfaceC0509e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC0504h f11916a;

        b(AbstractActivityC0504h abstractActivityC0504h) {
            this.f11916a = abstractActivityC0504h;
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void a(androidx.lifecycle.r rVar) {
            AbstractC0508d.d(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void b(androidx.lifecycle.r rVar) {
            AbstractC0508d.a(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void e(androidx.lifecycle.r rVar) {
            AbstractC0508d.c(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void f(androidx.lifecycle.r rVar) {
            AbstractC0508d.f(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public void g(androidx.lifecycle.r rVar) {
            Log.d("google-iab", "Activity is destroyed, start to release resource.");
            this.f11916a.getLifecycle().d(C.this.f11906c);
            C.this.f11906c = null;
            C.this.n();
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void h(androidx.lifecycle.r rVar) {
            AbstractC0508d.e(this, rVar);
        }
    }

    class c implements c1.g {
        c() {
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c1.i a(c1.i iVar) {
            if (iVar.z() || iVar.x() || !((Boolean) iVar.v()).booleanValue()) {
                C.this.f11908e.f(iVar.u());
                C c5 = C.this;
                if (c5.f11911h != null && c5.f11912i != null) {
                    k kVar = c5.f11909f;
                    C c6 = C.this;
                    String str = c6.f11913j;
                    String packageName = c6.f11905b.getPackageName();
                    C c7 = C.this;
                    kVar.T(str, packageName, c7.f11911h, c7.f11912i);
                }
            }
            return C.this.f11908e.a();
        }
    }

    class d implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f11919a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11920b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f11921c;

        d(Activity activity, String str, p pVar) {
            this.f11919a = activity;
            this.f11920b = str;
            this.f11921c = pVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c1.i a(c1.i iVar) {
            return C.this.N(this.f11919a, this.f11920b, this.f11921c);
        }
    }

    class e implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11923a;

        e(String str) {
            this.f11923a = str;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(c1.i iVar) {
            if (iVar.z() || iVar.x() || iVar.v() == null) {
                return Boolean.FALSE;
            }
            Iterator it = ((i) iVar.v()).d().iterator();
            while (it.hasNext()) {
                if (this.f11923a.equals(((C0656p) it.next()).e())) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    class f implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f11925a;

        f(boolean z5) {
            this.f11925a = z5;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c1.i a(c1.i iVar) {
            return C.this.f11909f.O(this.f11925a);
        }
    }

    class g implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f11927a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f11928b;

        class a implements c1.g {
            a() {
            }

            @Override // c1.g
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public i a(c1.i iVar) {
                i iVar2 = new i();
                if (iVar.z() || iVar.x() || iVar.v() == null) {
                    Log.e("google-iab", "Product details task failed", iVar.u());
                    return iVar2;
                }
                Iterator it = ((List) iVar.v()).iterator();
                while (it.hasNext()) {
                    iVar2.e((i) it.next());
                }
                return iVar2;
            }
        }

        g(List list, List list2) {
            this.f11927a = list;
            this.f11928b = list2;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c1.i a(c1.i iVar) {
            ArrayList arrayList = new ArrayList(2);
            List list = this.f11927a;
            if (list != null && !list.isEmpty()) {
                arrayList.add(C.this.T("inapp", this.f11927a));
            }
            List list2 = this.f11928b;
            if (list2 != null && !list2.isEmpty()) {
                arrayList.add(C.this.T("subs", this.f11928b));
            }
            return arrayList.isEmpty() ? c1.i.t(new i()) : c1.i.M(arrayList).k(new a());
        }
    }

    class h implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.f f11931a;

        h(c1.f fVar) {
            this.f11931a = fVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(c1.i iVar) {
            this.f11931a.a();
            c1.i iVar2 = (c1.i) iVar.v();
            if (iVar2.z()) {
                Log.d("google-iab", "Failed to build connection: " + iVar2.u());
                throw iVar2.u();
            }
            if (iVar2.x()) {
                Log.d("google-iab", "Cancelled");
                throw new CancellationException();
            }
            if (((Boolean) iVar2.v()).booleanValue()) {
                return Boolean.TRUE;
            }
            throw new Exception("Disconnected");
        }
    }

    static final class i {

        /* renamed from: a, reason: collision with root package name */
        private final List f11933a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final Map f11934b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private final Set f11935c = new HashSet();

        i() {
        }

        void a(String str) {
            this.f11935c.add(str);
        }

        void b(List list) {
            if (list != null) {
                this.f11933a.addAll(list);
            }
        }

        void c(String str, int i5) {
            this.f11934b.put(str, Integer.valueOf(i5));
        }

        List d() {
            return this.f11933a;
        }

        void e(i iVar) {
            this.f11933a.addAll(iVar.f11933a);
            this.f11934b.putAll(iVar.f11934b);
            this.f11935c.addAll(iVar.f11935c);
        }

        boolean f(String str, String str2) {
            Integer num = (Integer) this.f11934b.get(str);
            if (this.f11935c.contains(str2)) {
                return true;
            }
            return num != null && num.intValue() == 4;
        }
    }

    C(Context context) {
        this(context, null, null);
    }

    private void F(Context context) {
        if (context instanceof AbstractActivityC0504h) {
            AbstractActivityC0504h abstractActivityC0504h = (AbstractActivityC0504h) context;
            this.f11906c = new b(abstractActivityC0504h);
            abstractActivityC0504h.getLifecycle().a(this.f11906c);
        }
    }

    private c1.i H() {
        Log.d("google-iab", "connectToPlayBillingService");
        c1.j jVar = this.f11907d;
        if (jVar != null && !jVar.a().y()) {
            return this.f11907d.a();
        }
        this.f11907d = new c1.j();
        C0650j c0650j = (C0650j) this.f11909f.A().f();
        if (c0650j != null && c0650j.c() == 0) {
            this.f11907d.d(Boolean.TRUE);
        }
        return this.f11907d.a();
    }

    private c1.i I() {
        c1.f fVar = new c1.f();
        return c1.i.N(Arrays.asList(com.garena.pay.android.helper.d.f(10L, TimeUnit.SECONDS, fVar), H())).l(new h(fVar), c1.i.f9285k);
    }

    private c1.i L(final String str) {
        return M(str).C(new c1.g() { // from class: com.garena.pay.android.A
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return C.t(C.this, str, iVar);
            }
        });
    }

    private c1.i M(String str) {
        GGPayment.Denomination b5;
        GGPayment.PaymentChannel l5 = l();
        return ("9999".equals(str) || "android.test.purchased".equals(str)) ? c1.i.t(Boolean.FALSE) : (l5 == null || (b5 = l5.b(str)) == null) ? T("subs", Collections.singletonList(str)).k(new e(str)) : c1.i.t(Boolean.valueOf(b5.i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c1.i N(final Activity activity, String str, final p pVar) {
        Log.d("google-iab", "launchBillingFlow, productId = " + str);
        if (TextUtils.isEmpty(str)) {
            c1.j jVar = new c1.j();
            jVar.c(new IllegalArgumentException("invalid productId"));
            return jVar.a();
        }
        if (str.equals("9999")) {
            str = "android.test.purchased";
        }
        final String o5 = pVar.c().o();
        final String i5 = pVar.c().i();
        final Integer r5 = pVar.c().r();
        final String str2 = pVar.b().priceCode;
        return L(str).C(new c1.g() { // from class: com.garena.pay.android.w
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return C.s(str2, o5, pVar, r5, iVar);
            }
        }).A(new c1.g() { // from class: com.garena.pay.android.x
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return C.x(C.this, o5, i5, pVar, activity, iVar);
            }
        });
    }

    private boolean Q(Purchase purchase, CommitResp commitResp) {
        Intent intent = new Intent();
        intent.putExtra("app_point_amount", commitResp.j());
        String k5 = commitResp.k();
        if (TextUtils.isEmpty(k5)) {
            intent.putExtra("txn_id", purchase.b());
        } else {
            intent.putExtra("txn_id", k5);
        }
        intent.putExtra("item_name", commitResp.m());
        intent.putExtra("rebate_card_id", commitResp.o());
        intent.putExtra("remaining_days", commitResp.p());
        intent.putExtra("quantity", purchase.h());
        c1.j jVar = this.f11908e;
        if (jVar == null) {
            return false;
        }
        jVar.g(k1.e.d(null, com.garena.pay.android.helper.d.a(intent.getExtras())));
        return (this.f11911h == null || this.f11912i == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c1.i T(final String str, List list) {
        final c1.j jVar = new c1.j();
        try {
            if (!this.f11909f.N(list, str, new InterfaceC0657q() { // from class: com.garena.pay.android.v
                @Override // com.android.billingclient.api.InterfaceC0657q
                public final void a(C0650j c0650j, C0660u c0660u) {
                    C.u(str, jVar, c0650j, c0660u);
                }
            })) {
                i iVar = new i();
                iVar.a(str);
                Log.e("google-iab", "queryProductDetailsAsync could not start. type=" + str);
                jVar.g(iVar);
            }
        } catch (Exception e5) {
            i iVar2 = new i();
            iVar2.a(str);
            Log.e("google-iab", "queryProductDetailsAsync threw an exception. type=" + str, e5);
            jVar.g(iVar2);
        }
        return jVar.a();
    }

    private void V(boolean z5, Exception exc) {
        c1.j jVar = this.f11907d;
        if (jVar == null || jVar.a().y()) {
            this.f11907d = new c1.j();
        }
        if (exc != null) {
            if (this.f11907d.f(exc)) {
                return;
            }
            C0713k.l("setConnectionResult: trySetError failed: %s", exc.getMessage());
        } else {
            if (this.f11907d.g(Boolean.valueOf(z5))) {
                return;
            }
            C0713k.l("setConnectionResult: trySetResult failed: %b", Boolean.valueOf(z5));
        }
    }

    public static /* synthetic */ E r(p pVar, E e5, c1.i iVar) {
        PaymentEligibility paymentEligibility = (PaymentEligibility) iVar.v();
        if (paymentEligibility.e()) {
            throw new W2.b(BaseResp.i(paymentEligibility.b()));
        }
        C0713k.i("payment eligibility result {eligible: " + paymentEligibility.eligible + ", code:" + paymentEligibility.d() + ", reason:" + paymentEligibility.reason + "}", new Object[0]);
        if (paymentEligibility.eligible) {
            return e5;
        }
        C0713k.i("payment eligibility result {eligible: " + paymentEligibility.eligible + ", code:" + paymentEligibility.d() + ", reason:" + paymentEligibility.reason + "}", new Object[0]);
        pVar.m(paymentEligibility.reason);
        pVar.n("local_currency_code", paymentEligibility.localCurrencyCode);
        StringBuilder sb = new StringBuilder();
        sb.append(paymentEligibility.totalLimitInLocalCurrency);
        sb.append("");
        pVar.n("total_limit_in_local_currency", sb.toString());
        pVar.n("remaining_amount_in_local_currency", paymentEligibility.remainingAmountInLocalCurrency + "");
        if (PaymentEligibility.ERROR_REASON_CURRENCY_BAN.equals(paymentEligibility.reason)) {
            throw new W2.b(l.GOP_RESTRICTED_CURRENCY);
        }
        throw new W2.b(l.GOP_TOPUP_EXCEEDED);
    }

    public static /* synthetic */ c1.i s(String str, String str2, final p pVar, Integer num, c1.i iVar) {
        C1678a H5;
        final E e5 = (E) iVar.v();
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(e5.d(), str)) {
            throw new IllegalArgumentException("Invalid purchase, detect incorrect currency ");
        }
        C0755s w5 = C0755s.w();
        if (w5 == null || (H5 = w5.H()) == null || !H5.m()) {
            throw new W2.b(l.GOP_ERROR_TOKEN);
        }
        return TextUtils.isEmpty(str2) ? c1.i.t(e5) : com.beetalk.sdk.networking.service.E.t(H5, str2, e5, pVar, num).A(new c1.g() { // from class: com.garena.pay.android.z
            @Override // c1.g
            public final Object a(c1.i iVar2) {
                return C.r(p.this, e5, iVar2);
            }
        });
    }

    public static /* synthetic */ c1.i t(C c5, final String str, c1.i iVar) {
        List a5;
        c5.getClass();
        final c1.j jVar = new c1.j();
        String str2 = (iVar.z() || iVar.x() || !((Boolean) iVar.v()).booleanValue()) ? "inapp" : "subs";
        k kVar = c5.f11909f;
        a5 = M.g.a(new Object[]{str});
        if (!kVar.N(a5, str2, new InterfaceC0657q() { // from class: com.garena.pay.android.B
            @Override // com.android.billingclient.api.InterfaceC0657q
            public final void a(C0650j c0650j, C0660u c0660u) {
                C.w(c1.j.this, str, c0650j, c0660u);
            }
        })) {
            jVar.c(new IllegalStateException("query skuDetails by id failed."));
        }
        return jVar.a();
    }

    public static /* synthetic */ void u(String str, c1.j jVar, C0650j c0650j, C0660u c0660u) {
        i iVar = new i();
        try {
            int c5 = c0650j.c();
            if (c5 != 0) {
                iVar.a(str);
                Log.e("google-iab", c5 + ": " + c0650j.a());
            } else if (c0660u != null) {
                iVar.b(c0660u.a());
                List<C0662w> b5 = c0660u.b();
                if (b5 != null) {
                    for (C0662w c0662w : b5) {
                        int b6 = c0662w.b();
                        iVar.c(c0662w.a(), b6);
                        if (b6 != 4) {
                            Log.w("google-iab", "Product was not fetched. productId=" + c0662w.a() + ", type=" + str + ", statusCode=" + b6);
                        }
                    }
                }
            } else {
                Log.w("google-iab", "queryProductDetailsAsync returned an empty result. type=" + str);
            }
        } catch (Exception e5) {
            iVar.a(str);
            Log.e("google-iab", "Product details response could not be processed. type=" + str, e5);
        }
        if (jVar.g(iVar)) {
            return;
        }
        C0713k.l("onSkuDetailsResponse: trySetResult failed. type=%s", str);
    }

    public static /* synthetic */ void w(c1.j jVar, String str, C0650j c0650j, C0660u c0660u) {
        int c5 = c0650j.c();
        List a5 = c0660u.a();
        Log.w("google-iab", "querySkuDetailsAsync, responseCode = " + c5 + ", skuDetailsList = " + a5);
        if (c5 != 0) {
            jVar.c(new IllegalStateException("query skuDetails by id failed => " + c5 + "\n" + c0650j.a()));
            return;
        }
        if (a5.size() != 1) {
            Log.e("google-iab", c0650j.a());
            jVar.c(new IllegalArgumentException("SkuDetails is not found, with Id: " + str));
            return;
        }
        E a6 = E.a((C0656p) a5.get(0));
        if (a6 != null) {
            jVar.d(a6);
        } else {
            jVar.f(new IllegalStateException("invalid product details type"));
        }
    }

    public static /* synthetic */ Boolean x(C c5, String str, String str2, p pVar, Activity activity, c1.i iVar) {
        List a5;
        c5.getClass();
        E e5 = (E) iVar.v();
        String str3 = C0755s.w().C() + c5.f11905b.getPackageName();
        String f5 = com.beetalk.sdk.helper.F.f(str3);
        com.beetalk.sdk.cache.d.j(f5, str, str2, e5);
        String str4 = c5.f11911h + "#" + c5.f11912i;
        if (A0.s() == A0.e.TEST) {
            Log.d("google-iab", "Original key: " + str3 + ", Account ID: " + f5);
        }
        C0649i.b.a a6 = C0649i.b.a();
        a6.c(e5.e());
        if (e5 instanceof G) {
            a6.b(((G) e5).h().e());
        }
        C0649i.b a7 = a6.a();
        C0649i.a a8 = C0649i.a();
        a5 = M.g.a(new Object[]{a7});
        C0650j H5 = c5.f11909f.H(activity, a8.e(a5).c(f5).d(str4).b(pVar.c().u()).a());
        if (H5 != null && H5.c() == 0) {
            return Boolean.TRUE;
        }
        if (H5 != null) {
            Log.w("google-iab", "onSkuDetailsResponse, res.getResponseCode() = " + H5.c());
        }
        return Boolean.FALSE;
    }

    public boolean G(String str, l lVar) {
        c1.j jVar = this.f11908e;
        if (jVar == null) {
            return false;
        }
        if (jVar.a().y()) {
            Log.w("google-iab", "Wrong state.");
        }
        this.f11908e.g(k1.e.b(null, lVar, str));
        return (this.f11911h == null || this.f11912i == null) ? false : true;
    }

    c1.i J() {
        return K(false);
    }

    c1.i K(boolean z5) {
        return I().C(new f(z5));
    }

    public void O() {
        Log.d("google-iab", "onBillingServiceDisconnected, reconnecting");
    }

    public void P(C0650j c0650j) {
        int c5 = c0650j.c();
        if (c5 == 0) {
            Log.d("google-iab", "onBillingSetupFinished successfully");
            V(true, null);
        } else {
            if (c5 == 3) {
                Log.d("google-iab", c0650j.a());
                V(false, null);
                return;
            }
            Log.d("google-iab", c0650j.a());
            V(false, new Exception(c5 + ": " + c0650j.a()));
        }
    }

    public boolean R(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ConsumeResult consumeResult = (ConsumeResult) it.next();
            Purchase purchase = consumeResult.purchase;
            CommitResp commitResp = consumeResult.commitResp;
            ArrayList j5 = purchase.j();
            boolean z5 = false;
            boolean equals = ((String) j5.get(0)).equals(this.f11914k);
            if ("android.test.purchased".equals(j5.get(0)) && "9999".equals(this.f11914k)) {
                z5 = true;
            }
            if (equals || z5) {
                this.f11914k = null;
                if (commitResp != null && com.beetalk.sdk.networking.s.ERR_SUBS_BINDING.b() == commitResp.d()) {
                    return G(commitResp.n(), l.PAYMENT_ERROR_SUBSCRIPTION_BINDING);
                }
                if (commitResp != null && com.beetalk.sdk.networking.s.PENDING_TRANSACTION.b() == commitResp.d()) {
                    return G(commitResp.n(), l.PAYMENT_ERROR_PENDING_TRANSACTION);
                }
                if (commitResp != null && commitResp.e()) {
                    return G(TextUtils.isEmpty(commitResp.c()) ? commitResp.n() : commitResp.c(), l.c(commitResp.b()));
                }
                if (commitResp == null || commitResp.q()) {
                    return G(commitResp != null ? commitResp.n() : "Failed to commit", l.PAYMENT_GENERAL_ERROR);
                }
                return purchase.e() == 2 ? G("Pending transaction", l.PAYMENT_ERROR_PENDING_TRANSACTION) : purchase.e() != 1 ? G("Purchase state is incorrect.", l.PAYMENT_GENERAL_ERROR) : Q(purchase, commitResp);
            }
        }
        return G("", l.PAYMENT_GENERAL_ERROR);
    }

    c1.i S() {
        return I().C(new c1.g() { // from class: com.garena.pay.android.y
            @Override // c1.g
            public final Object a(c1.i iVar) {
                c1.i M5;
                M5 = C.this.f11909f.M();
                return M5;
            }
        });
    }

    c1.i U(List list, List list2) {
        return I().C(new g(list, list2));
    }

    @Override // com.garena.pay.android.q
    public String i(Context context) {
        return context.getResources().getString(Q2.f.f2141g);
    }

    @Override // com.garena.pay.android.q
    public int k() {
        return Q2.c.f2105b;
    }

    @Override // com.garena.pay.android.q
    void n() {
        Log.d("google-iab", "onDestroy");
        c1.j jVar = this.f11907d;
        if (jVar != null) {
            jVar.e();
        }
        c1.j jVar2 = this.f11908e;
        if (jVar2 != null) {
            jVar2.e();
            if (this.f11911h != null && this.f11912i != null) {
                this.f11909f.T(this.f11913j, this.f11905b.getPackageName(), this.f11911h, this.f11912i);
            }
        }
        this.f11909f.A().n(this.f11910g);
    }

    @Override // com.garena.pay.android.q
    c1.i q(Activity activity, p pVar, String str) {
        C c5;
        c1.j jVar = this.f11908e;
        if (jVar != null && !jVar.a().y()) {
            return this.f11908e.a();
        }
        this.f11908e = new c1.j();
        if (!TextUtils.isEmpty(this.f11914k)) {
            this.f11908e.c(new Exception("Processing another product."));
            return this.f11908e.a();
        }
        if (this.f11911h == null || this.f11912i == null) {
            c5 = this;
        } else {
            String C5 = C0755s.w().C();
            this.f11913j = C5;
            c5 = this;
            this.f11909f.R(C5, this.f11905b.getPackageName(), this.f11911h, this.f11912i, c5);
        }
        c5.f11914k = str;
        c1.i I5 = I();
        d dVar = new d(activity, str, pVar);
        Executor executor = c1.i.f9285k;
        return I5.E(dVar, executor).o(new c(), executor);
    }

    C(Context context, Integer num, Integer num2) {
        this.f11905b = context;
        this.f11911h = num;
        this.f11912i = num2;
        k B5 = k.B((Application) context.getApplicationContext());
        this.f11909f = B5;
        a aVar = new a();
        this.f11910g = aVar;
        B5.A().j(aVar);
        F(context);
        if (num == null || num2 == null) {
            return;
        }
        String C5 = C0755s.w().C();
        this.f11913j = C5;
        B5.U(C5, num.intValue(), num2.intValue());
    }
}
