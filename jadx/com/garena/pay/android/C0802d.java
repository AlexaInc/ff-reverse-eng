package com.garena.pay.android;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.C0656p;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.M;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.ChannelsReq;
import com.beetalk.sdk.networking.model.ChannelsResp;
import com.beetalk.sdk.networking.model.EventInitReq;
import com.beetalk.sdk.networking.model.EventInitResp;
import com.beetalk.sdk.networking.model.EventPriceReq;
import com.beetalk.sdk.networking.model.EventPricingResp;
import com.beetalk.sdk.networking.model.LessIsMoreEvent;
import com.beetalk.sdk.networking.model.LessIsMoreEventsResp;
import com.beetalk.sdk.networking.model.RebatesResp;
import com.garena.pay.android.C;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.data.GGRebateOptionsRequest;
import com.garena.pay.android.data.GGRedeemRequest;
import com.garena.pay.android.data.GGRedeemResponse;
import com.garena.pay.android.data.QueryPurchaseResult;
import com.garena.pay.android.data.TransactionInfo;
import com.garena.pay.android.data.TransactionStatus;
import com.garena.pay.android.data.ValidationResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import k1.e;
import org.json.JSONObject;

/* renamed from: com.garena.pay.android.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0802d {

    /* renamed from: d, reason: collision with root package name */
    private static volatile C0802d f11969d;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f11970a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    private final List f11971b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private GGPayment f11972c;

    /* renamed from: com.garena.pay.android.d$a */
    class a implements h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f11973a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f11974b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.cache.i f11975c;

        a(o oVar, long j5, com.beetalk.sdk.cache.i iVar) {
            this.f11973a = oVar;
            this.f11974b = j5;
            this.f11975c = iVar;
        }

        @Override // com.beetalk.sdk.networking.h.e
        public void a(String str) {
            C0713k.i("redeem response: %s", str);
            JSONObject g5 = com.garena.pay.android.helper.b.g(str);
            com.garena.pay.android.l c5 = com.beetalk.sdk.helper.t.c(g5);
            if (c5 != null && c5 != com.garena.pay.android.l.UNKNOWN_ERROR) {
                this.f11973a.onRedeemResultObtained(c5.b().intValue(), null);
                return;
            }
            if (str.contains("error_not_available")) {
                if (this.f11974b <= 0) {
                    this.f11975c.j();
                }
                this.f11973a.onRedeemResultObtained(com.garena.pay.android.l.REDEEM_NOT_AVAILABLE.b().intValue(), null);
                return;
            }
            if (str.contains("error_already_redeemed")) {
                if (this.f11974b <= 0) {
                    this.f11975c.j();
                }
                this.f11973a.onRedeemResultObtained(com.garena.pay.android.l.ALREADY_REDEEMED.b().intValue(), null);
                return;
            }
            GGRedeemResponse f5 = com.garena.pay.android.helper.b.f(g5);
            if (f5 != null) {
                int i5 = f5.result;
                com.garena.pay.android.l lVar = com.garena.pay.android.l.SUCCESS;
                if (i5 == lVar.b().intValue()) {
                    if (this.f11974b <= 0) {
                        this.f11975c.j();
                    }
                    this.f11973a.onRedeemResultObtained(lVar.b().intValue(), f5);
                    return;
                }
            }
            this.f11973a.onRedeemResultObtained(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue(), null);
            this.f11975c.b();
        }
    }

    /* renamed from: com.garena.pay.android.d$b */
    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TransactionStatus f11976a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Exception f11977b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ TransactionInfo f11978c;

        b(TransactionStatus transactionStatus, Exception exc, TransactionInfo transactionInfo) {
            this.f11976a = transactionStatus;
            this.f11977b = exc;
            this.f11978c = transactionInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C0802d.this.f11971b.iterator();
            while (it.hasNext()) {
                ((com.garena.pay.android.r) it.next()).onPaymentProcessed(this.f11976a, this.f11977b, this.f11978c);
            }
            C0802d.this.f11971b.clear();
        }
    }

    /* renamed from: com.garena.pay.android.d$c */
    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11980a;

        static {
            int[] iArr = new int[e.a.values().length];
            f11980a = iArr;
            try {
                iArr[e.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11980a[e.a.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11980a[e.a.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.garena.pay.android.d$d, reason: collision with other inner class name */
    class C0180d implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f11981a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GGPayment f11982b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f11983c;

        C0180d(r rVar, GGPayment gGPayment, Activity activity) {
            this.f11981a = rVar;
            this.f11982b = gGPayment;
            this.f11983c = activity;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z()) {
                if (iVar.u() instanceof IOException) {
                    this.f11981a.onResultObtained(null, new TimeoutException("Connection Timed Out"));
                } else {
                    this.f11981a.onResultObtained(null, new Exception("Response was null or not correct"));
                }
                return null;
            }
            ChannelsResp channelsResp = (ChannelsResp) iVar.v();
            if (channelsResp != null && channelsResp.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
                com.garena.pay.android.l c5 = com.garena.pay.android.l.c(channelsResp.b());
                this.f11981a.onResultObtained(null, new W2.b(c5, c5.d()));
                return null;
            }
            if (channelsResp == null || channelsResp.j() == null || channelsResp.j().isEmpty()) {
                this.f11981a.onResultObtained(null, new Exception("parse response error"));
                return null;
            }
            if (this.f11982b.t()) {
                C0802d.v(this.f11983c, channelsResp.j(), this.f11981a);
            } else {
                this.f11981a.onResultObtained(channelsResp.j(), null);
            }
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$e */
    class e implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f11984a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f11985b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ GGPayment.PaymentChannel f11986c;

        e(r rVar, List list, GGPayment.PaymentChannel paymentChannel) {
            this.f11984a = rVar;
            this.f11985b = list;
            this.f11986c = paymentChannel;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z() || iVar.x() || iVar.v() == null) {
                this.f11984a.onResultObtained(this.f11985b, null);
                return null;
            }
            GGPayment.PaymentChannel paymentChannel = this.f11986c;
            paymentChannel.m(C0802d.x(paymentChannel.d(), (C.i) iVar.v()));
            this.f11984a.onResultObtained(this.f11985b, null);
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$f */
    class f implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f11987a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11988b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f11989c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f11990d;

        f(l lVar, String str, Context context, boolean z5) {
            this.f11987a = lVar;
            this.f11988b = str;
            this.f11989c = context;
            this.f11990d = z5;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z()) {
                if (this.f11987a != null) {
                    if (iVar.u() instanceof TimeoutException) {
                        C0713k.c("getRebateIdList request timeout", new Object[0]);
                        this.f11987a.onEventResultObtained(com.garena.pay.android.l.NETWORK_REQUEST_TIME_OUT.b().intValue(), null, new TimeoutException("Connection Timed Out"));
                    } else {
                        this.f11987a.onEventResultObtained(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue(), null, iVar.u());
                    }
                }
                return null;
            }
            LessIsMoreEventsResp lessIsMoreEventsResp = (LessIsMoreEventsResp) iVar.v();
            if (lessIsMoreEventsResp != null && lessIsMoreEventsResp.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
                l lVar = this.f11987a;
                if (lVar != null) {
                    lVar.onEventResultObtained(lessIsMoreEventsResp.b() == com.garena.pay.android.l.TOO_MANY_REQUESTS.b().intValue() ? lessIsMoreEventsResp.b() : lessIsMoreEventsResp.d(), null, new W2.b(com.garena.pay.android.l.c(lessIsMoreEventsResp.b())));
                }
                return null;
            }
            if (lessIsMoreEventsResp == null) {
                l lVar2 = this.f11987a;
                if (lVar2 != null) {
                    com.garena.pay.android.l lVar3 = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL;
                    lVar2.onEventResultObtained(lVar3.b().intValue(), null, new Exception(lVar3.d()));
                }
                return null;
            }
            List<LessIsMoreEvent> list = lessIsMoreEventsResp.events;
            String str = lessIsMoreEventsResp.response;
            if (this.f11988b.equals(lessIsMoreEventsResp.version)) {
                str = com.beetalk.sdk.cache.h.a(this.f11989c).b(lessIsMoreEventsResp.version, "");
                list = LessIsMoreEventsResp.j(str).events;
            } else {
                com.beetalk.sdk.cache.h.a(this.f11989c).c("KEY_EVENT_CONFIG_VERSION", lessIsMoreEventsResp.version);
                com.beetalk.sdk.cache.h.a(this.f11989c).c(lessIsMoreEventsResp.version, str);
            }
            C0713k.a("response = " + str, new Object[0]);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                for (LessIsMoreEvent lessIsMoreEvent : list) {
                    if (!this.f11990d || (currentTimeMillis <= lessIsMoreEvent.end_time && currentTimeMillis >= lessIsMoreEvent.start_time)) {
                        if (lessIsMoreEvent.configs != null) {
                            arrayList.add(lessIsMoreEvent);
                        }
                    }
                }
            }
            l lVar4 = this.f11987a;
            if (lVar4 != null) {
                com.garena.pay.android.l lVar5 = com.garena.pay.android.l.SUCCESS;
                lVar4.onEventResultObtained(lVar5.b().intValue(), arrayList, new Exception(lVar5.d()));
            }
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$g */
    class g implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f11991a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GGPayment f11992b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f11993c;

        g(s sVar, GGPayment gGPayment, Context context) {
            this.f11991a = sVar;
            this.f11992b = gGPayment;
            this.f11993c = context;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z()) {
                if (this.f11991a != null) {
                    if (iVar.u() instanceof TimeoutException) {
                        C0713k.c("getEventsPricing request timeout", new Object[0]);
                        this.f11991a.onResultObtained(com.garena.pay.android.l.NETWORK_REQUEST_TIME_OUT.b().intValue(), null, null, new TimeoutException("Connection Timed Out"));
                    } else {
                        this.f11991a.onResultObtained(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue(), null, null, iVar.u());
                    }
                }
                return null;
            }
            EventPricingResp eventPricingResp = (EventPricingResp) iVar.v();
            if (eventPricingResp != null && eventPricingResp.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
                s sVar = this.f11991a;
                if (sVar != null) {
                    sVar.onResultObtained(eventPricingResp.b() == com.garena.pay.android.l.TOO_MANY_REQUESTS.b().intValue() ? eventPricingResp.b() : eventPricingResp.d(), null, null, new W2.b(com.garena.pay.android.l.c(eventPricingResp.b())));
                }
                return null;
            }
            if (eventPricingResp == null) {
                s sVar2 = this.f11991a;
                if (sVar2 != null) {
                    com.garena.pay.android.l lVar = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL;
                    sVar2.onResultObtained(lVar.b().intValue(), null, null, new Exception(lVar.d()));
                }
                return null;
            }
            if (this.f11991a != null) {
                if (this.f11992b.t()) {
                    C0802d.w(this.f11993c, eventPricingResp.j(), eventPricingResp.k(), this.f11991a);
                } else {
                    s sVar3 = this.f11991a;
                    com.garena.pay.android.l lVar2 = com.garena.pay.android.l.SUCCESS;
                    sVar3.onResultObtained(lVar2.b().intValue(), ((GGPayment.PaymentChannel) eventPricingResp.j().get(0)).d(), eventPricingResp.k(), new Exception(lVar2.d()));
                }
            }
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$h */
    class h implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f11994a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ GGPayment.PaymentChannel f11995b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f11996c;

        h(s sVar, GGPayment.PaymentChannel paymentChannel, List list) {
            this.f11994a = sVar;
            this.f11995b = paymentChannel;
            this.f11996c = list;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z() || iVar.x() || iVar.v() == null) {
                s sVar = this.f11994a;
                com.garena.pay.android.l lVar = com.garena.pay.android.l.SUCCESS;
                sVar.onResultObtained(lVar.b().intValue(), this.f11995b.d(), this.f11996c, new Exception(lVar.d()));
                return null;
            }
            GGPayment.PaymentChannel paymentChannel = this.f11995b;
            paymentChannel.m(C0802d.x(paymentChannel.d(), (C.i) iVar.v()));
            s sVar2 = this.f11994a;
            com.garena.pay.android.l lVar2 = com.garena.pay.android.l.SUCCESS;
            sVar2.onResultObtained(lVar2.b().intValue(), this.f11995b.d(), this.f11996c, new Exception(lVar2.d()));
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$i */
    class i implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f11997a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f11998b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ GGPayment f11999c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.garena.pay.android.r f12000d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ GGPayment.Denomination f12001e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f12002f;

        i(p pVar, Activity activity, GGPayment gGPayment, com.garena.pay.android.r rVar, GGPayment.Denomination denomination, int i5) {
            this.f11997a = pVar;
            this.f11998b = activity;
            this.f11999c = gGPayment;
            this.f12000d = rVar;
            this.f12001e = denomination;
            this.f12002f = i5;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z()) {
                if (iVar.u() instanceof TimeoutException) {
                    C0713k.c("payEventInit request timeout", new Object[0]);
                    p pVar = this.f11997a;
                    if (pVar != null) {
                        pVar.onResultObtained(-1, null, new TimeoutException("Connection Timed Out"));
                    }
                } else {
                    C0713k.c("payEventInit is faulted", new Object[0]);
                    p pVar2 = this.f11997a;
                    if (pVar2 != null) {
                        pVar2.onResultObtained(-1, null, iVar.u());
                    }
                }
                return null;
            }
            EventInitResp eventInitResp = (EventInitResp) iVar.v();
            if (eventInitResp != null && eventInitResp.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
                p pVar3 = this.f11997a;
                if (pVar3 != null) {
                    pVar3.onResultObtained(eventInitResp.b() == com.garena.pay.android.l.TOO_MANY_REQUESTS.b().intValue() ? eventInitResp.b() : eventInitResp.d(), null, new W2.b(com.garena.pay.android.l.c(eventInitResp.b())));
                }
                C0713k.c("payEventInit errorCode = " + com.garena.pay.android.l.c(eventInitResp.b()).d(), new Object[0]);
                return null;
            }
            if (eventInitResp == null) {
                p pVar4 = this.f11997a;
                if (pVar4 != null) {
                    com.garena.pay.android.l lVar = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL;
                    pVar4.onResultObtained(lVar.b().intValue(), null, new Exception(lVar.d()));
                }
                C0713k.c("payEventInit Network response parse failed", new Object[0]);
                return null;
            }
            com.beetalk.sdk.cache.h.a(this.f11998b).c("KEY_EVENT_TXN_ID", eventInitResp.event_txn_id);
            p pVar5 = this.f11997a;
            if (pVar5 != null) {
                pVar5.onResultObtained(eventInitResp.d(), eventInitResp.event_txn_id, new Exception(com.garena.pay.android.l.SUCCESS.d()));
            }
            if (!TextUtils.isEmpty(eventInitResp.event_txn_id)) {
                C0802d.C(this.f11998b, this.f11999c, this.f12000d, this.f12001e, this.f12002f);
            }
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$j */
    class j implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f12003a;

        j(n nVar) {
            this.f12003a = nVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z()) {
                if (iVar.u() instanceof TimeoutException) {
                    C0713k.c("getRebateOptions request timeout", new Object[0]);
                    this.f12003a.onGetRebateOptions(com.garena.pay.android.l.NETWORK_REQUEST_TIME_OUT.b().intValue(), null);
                } else {
                    this.f12003a.onGetRebateOptions(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue(), null);
                }
                return null;
            }
            RebatesResp rebatesResp = (RebatesResp) iVar.v();
            if (rebatesResp != null && rebatesResp.b() != com.garena.pay.android.l.SUCCESS.b().intValue()) {
                this.f12003a.onGetRebateOptions(rebatesResp.b(), null);
                return null;
            }
            if (rebatesResp == null || rebatesResp.j() == null) {
                this.f12003a.onGetRebateOptions(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue(), null);
                return null;
            }
            this.f12003a.onGetRebateOptions(com.garena.pay.android.l.SUCCESS.b().intValue(), rebatesResp.j());
            return null;
        }
    }

    /* renamed from: com.garena.pay.android.d$k */
    public interface k {
        void onResultObtained(List list, Exception exc);
    }

    /* renamed from: com.garena.pay.android.d$l */
    public interface l {
        void onEventResultObtained(int i5, List list, Exception exc);
    }

    /* renamed from: com.garena.pay.android.d$m */
    public interface m {
        void a(int i5, List list);
    }

    /* renamed from: com.garena.pay.android.d$n */
    public interface n {
        void onGetRebateOptions(int i5, List list);
    }

    /* renamed from: com.garena.pay.android.d$o */
    public interface o {
        void onRedeemResultObtained(int i5, GGRedeemResponse gGRedeemResponse);
    }

    /* renamed from: com.garena.pay.android.d$p */
    public interface p {
        void onResultObtained(int i5, String str, Exception exc);
    }

    /* renamed from: com.garena.pay.android.d$q */
    public interface q {
        void onResultObtained(List list, Exception exc);
    }

    /* renamed from: com.garena.pay.android.d$r */
    public interface r {
        void onResultObtained(List list, Exception exc);
    }

    /* renamed from: com.garena.pay.android.d$s */
    public interface s {
        void onResultObtained(int i5, List list, List list2, Exception exc);
    }

    private C0802d() {
    }

    private static void A(Activity activity, GGPayment gGPayment, com.garena.pay.android.r rVar, int i5, com.garena.pay.android.p pVar) {
        F2.a a5 = com.garena.pay.android.helper.a.a(activity);
        if (a5.g()) {
            TransactionStatus transactionStatus = TransactionStatus.CLOSED_WITH_ERROR;
            rVar.onPaymentProcessed(transactionStatus, a5.e(), t().r(k1.e.a(pVar, a5.e().getMessage()), transactionStatus));
            return;
        }
        t().p(rVar);
        if (TextUtils.isEmpty(gGPayment.q())) {
            C0802d t5 = t();
            TransactionStatus transactionStatus2 = TransactionStatus.CLOSED_WITH_ERROR;
            com.garena.pay.android.l lVar = com.garena.pay.android.l.GOP_ERROR_TOKEN;
            t5.D(transactionStatus2, new W2.a(lVar.d(), lVar.b().intValue()), t().r(null, transactionStatus2));
            return;
        }
        ValidationResult H5 = H(gGPayment);
        if (H5.resultCode != ValidationResult.ResultCode.SUCCESS) {
            C0802d t6 = t();
            TransactionStatus transactionStatus3 = TransactionStatus.CLOSED_WITH_ERROR;
            t6.D(transactionStatus3, new Exception("Error in handling request, validation of payment request failed. " + H5.errorMessage), t().r(null, transactionStatus3));
            return;
        }
        t().f11972c = gGPayment;
        if (pVar == null) {
            pVar = new com.garena.pay.android.p();
        }
        pVar.o(i5);
        pVar.k(gGPayment);
        pVar.l(gGPayment.h());
        q(activity, pVar);
    }

    public static void B(Activity activity, GGPayment gGPayment, com.garena.pay.android.r rVar, GGPayment.Denomination denomination, String str, int i5) {
        com.garena.pay.android.p pVar = new com.garena.pay.android.p();
        pVar.i(str);
        pVar.j(denomination);
        A(activity, gGPayment, rVar, i5, pVar);
    }

    public static void C(Activity activity, GGPayment gGPayment, com.garena.pay.android.r rVar, GGPayment.Denomination denomination, int i5) {
        com.garena.pay.android.p pVar = new com.garena.pay.android.p();
        pVar.j(denomination);
        A(activity, gGPayment, rVar, i5, pVar);
    }

    private void D(TransactionStatus transactionStatus, Exception exc, TransactionInfo transactionInfo) {
        try {
            this.f11970a.post(new b(transactionStatus, exc, transactionInfo));
        } catch (Exception e5) {
            C0713k.b(e5);
        }
    }

    public static void E(Context context, String str, String str2, int i5, int i6, String str3, int i7, boolean z5, u uVar) {
        t.c(context, str, str2, i5, i6, str3, i7, z5, uVar);
    }

    public static boolean F(boolean z5) {
        D2.a.f344a.g(z5);
        return z5;
    }

    private static boolean G(Activity activity, com.garena.pay.android.p pVar) {
        Intent intent = new Intent(activity, (Class<?>) GGPayActivity.class);
        intent.putExtra("com.garena.pay.android.extras.pay_request", pVar);
        if (intent.resolveActivity(activity.getPackageManager()) == null) {
            return false;
        }
        activity.startActivityForResult(intent, pVar.g(), ActivityOptions.makeCustomAnimation(activity, R.anim.fade_in, R.anim.fade_out).toBundle());
        return true;
    }

    private static ValidationResult H(GGPayment gGPayment) {
        ValidationResult validationResult = new ValidationResult();
        validationResult.errorMessage = "";
        validationResult.resultCode = ValidationResult.ResultCode.SUCCESS;
        return com.garena.pay.android.helper.d.e(gGPayment.g()) ? ValidationResult.a("Buyer Id cannot be null or empty.") : com.garena.pay.android.helper.d.e(gGPayment.d()) ? ValidationResult.a("Client Id cannot be null or empty.") : validationResult;
    }

    public static /* synthetic */ Object b(final X.e eVar, c1.i iVar) {
        final F2.a i5;
        if (iVar.x()) {
            i5 = F2.a.b(com.garena.pay.android.l.USER_CANCELLED, "");
        } else if (iVar.z()) {
            i5 = M.f(iVar.u());
        } else {
            QueryPurchaseResult queryPurchaseResult = (QueryPurchaseResult) iVar.v();
            if (queryPurchaseResult == null) {
                queryPurchaseResult = new QueryPurchaseResult();
            }
            i5 = F2.a.i(queryPurchaseResult);
        }
        c1.i.f9285k.execute(new Runnable() { // from class: com.garena.pay.android.c
            @Override // java.lang.Runnable
            public final void run() {
                X.e.this.onPluginResult(i5);
            }
        });
        return null;
    }

    public static void g(Context context, GGPayment gGPayment, String str, s sVar) {
        com.garena.pay.android.p pVar = new com.garena.pay.android.p();
        pVar.k(gGPayment);
        com.beetalk.sdk.networking.service.E.w(EventPriceReq.a(context, pVar, str)).l(new g(sVar, gGPayment, context), c1.i.f9285k);
    }

    public static void h(Context context, int i5, int i6, n nVar) {
        i(context, i5, i6, null, nVar);
    }

    public static void i(Context context, int i5, int i6, Locale locale, n nVar) {
        j(context, i5, i6, locale, null, nVar);
    }

    public static void j(Context context, int i5, int i6, Locale locale, List list, n nVar) {
        if (!C0755s.i()) {
            nVar.onGetRebateOptions(com.garena.pay.android.l.GOP_ERROR_TOKEN.b().intValue(), null);
            return;
        }
        GGRebateOptionsRequest.GGRebateOptionsRequestBuilder gGRebateOptionsRequestBuilder = new GGRebateOptionsRequest.GGRebateOptionsRequestBuilder();
        gGRebateOptionsRequestBuilder.b(X.J()).d(C0755s.w().C()).e(C0755s.w().D().intValue()).i(C0755s.w().H().c()).h(i5).g(i6).f(list).c(locale);
        k(context, gGRebateOptionsRequestBuilder.a(), nVar);
    }

    private static void k(Context context, GGRebateOptionsRequest gGRebateOptionsRequest, n nVar) {
        com.beetalk.sdk.networking.service.E.y(gGRebateOptionsRequest.a(context)).l(new j(nVar), c1.i.f9285k);
    }

    public static void l(Context context, String str, boolean z5, l lVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", X.J());
        hashMap.put("user_region", str);
        String b5 = com.beetalk.sdk.cache.h.a(context).b("KEY_EVENT_CONFIG_VERSION", "");
        hashMap.put("version", b5);
        com.beetalk.sdk.networking.service.E.x(hashMap).k(new f(lVar, b5, context, z5));
    }

    public static void m(final X.e eVar) {
        t.b().k(new c1.g() { // from class: com.garena.pay.android.b
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return C0802d.b(X.e.this, iVar);
            }
        });
    }

    public static void n(Activity activity, GGPayment gGPayment, String str, GGPayment.Denomination denomination, int i5, p pVar, com.garena.pay.android.r rVar) {
        com.garena.pay.android.p pVar2 = new com.garena.pay.android.p();
        pVar2.k(gGPayment);
        com.beetalk.sdk.networking.service.E.E(EventInitReq.a(pVar2, denomination.c(), denomination.a(), str)).k(new i(pVar, activity, gGPayment, rVar, denomination, i5));
    }

    public static void o(Context context, GGRedeemRequest gGRedeemRequest, o oVar) {
        if (!C0755s.i()) {
            oVar.onRedeemResultObtained(com.garena.pay.android.l.GOP_ERROR_TOKEN.b().intValue(), null);
            return;
        }
        com.beetalk.sdk.cache.i iVar = new com.beetalk.sdk.cache.i();
        long b5 = gGRedeemRequest.b();
        if (b5 > 0 || iVar.g()) {
            com.beetalk.sdk.networking.service.E.F(new a(oVar, b5, iVar), gGRedeemRequest.a());
        } else {
            oVar.onRedeemResultObtained(com.garena.pay.android.l.REDEEM_LIMIT_REACHED.b().intValue(), null);
        }
    }

    private void p(com.garena.pay.android.r rVar) {
        this.f11971b.add(rVar);
    }

    private static void q(Activity activity, com.garena.pay.android.p pVar) {
        if (G(activity, pVar)) {
            return;
        }
        C0802d t5 = t();
        k1.e b5 = k1.e.b(pVar, com.garena.pay.android.l.PAYMENT_CANNOT_START_ACTIVITY, "Failed to validate presence of the payment Activity");
        TransactionStatus transactionStatus = TransactionStatus.CLOSED_WITH_ERROR;
        t().D(transactionStatus, new W2.b(com.garena.pay.android.l.CANNOT_START_ACTIVITY, "Failed to validate presence of the payment Activity. Did you forget to include it in the Manifest?"), t5.r(b5, transactionStatus));
    }

    private TransactionInfo r(k1.e eVar, TransactionStatus transactionStatus) {
        if (eVar == null) {
            return new TransactionInfo("Cannot Get Result", transactionStatus, com.garena.pay.android.l.PAYMENT_BUNDLE_RESULT_INVALID.b(), e.a.ERROR, null, this.f11972c);
        }
        int i5 = c.f11980a[eVar.h().ordinal()];
        if (i5 != 1) {
            if (i5 == 2 || i5 == 3) {
                return new TransactionInfo("Cancelled", transactionStatus, eVar.f(), eVar.h(), eVar.e(), this.f11972c);
            }
            return null;
        }
        TransactionInfo transactionInfo = new TransactionInfo("", transactionStatus, com.garena.pay.android.l.PAYMENT_NO_ERROR.b(), eVar.h(), eVar.e(), this.f11972c);
        Map e5 = eVar.e();
        if (e5 != null) {
            transactionInfo.s((String) e5.get("txn_id"));
            transactionInfo.n((String) e5.get("item_icon"));
            transactionInfo.o((String) e5.get("item_name"));
            String str = (String) e5.get("app_point_amount");
            if (str != null && !TextUtils.isEmpty(str)) {
                transactionInfo.m(Integer.parseInt(str));
            }
            String str2 = (String) e5.get("rebate_card_id");
            if (str2 != null && !TextUtils.isEmpty(str2)) {
                transactionInfo.q(Long.valueOf(Long.parseLong(str2)));
            }
            String str3 = (String) e5.get("remaining_days");
            if (str3 != null && !TextUtils.isEmpty(str3)) {
                transactionInfo.r(Integer.parseInt(str3));
            }
            String str4 = (String) e5.get("quantity");
            if (str4 != null && !TextUtils.isEmpty(str4)) {
                transactionInfo.p(Integer.parseInt(str4));
            }
        }
        return transactionInfo;
    }

    public static void s(Activity activity, GGPayment gGPayment, r rVar) {
        com.garena.pay.android.p pVar = new com.garena.pay.android.p();
        pVar.k(gGPayment);
        com.beetalk.sdk.networking.service.E.z(activity, pVar, ChannelsReq.a(activity, pVar)).l(new C0180d(rVar, gGPayment, activity), c1.i.f9285k);
    }

    private static C0802d t() {
        if (f11969d == null) {
            synchronized (C0802d.class) {
                try {
                    if (f11969d == null) {
                        f11969d = new C0802d();
                    }
                } finally {
                }
            }
        }
        return f11969d;
    }

    public static boolean u() {
        return D2.a.f344a.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v(Activity activity, List list, r rVar) {
        F2.a a5 = com.garena.pay.android.helper.a.a(activity);
        if (a5.g()) {
            rVar.onResultObtained(null, a5.e());
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GGPayment.PaymentChannel paymentChannel = (GGPayment.PaymentChannel) it.next();
            if (String.valueOf(201069).equalsIgnoreCase(paymentChannel.a())) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (GGPayment.Denomination denomination : paymentChannel.d()) {
                    if (denomination.i()) {
                        arrayList2.add(denomination.c());
                    } else {
                        arrayList.add(denomination.c());
                    }
                }
                new C(activity).U(arrayList, arrayList2).k(new e(rVar, list, paymentChannel));
                return;
            }
        }
        rVar.onResultObtained(list, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(Context context, List list, List list2, s sVar) {
        F2.a a5 = com.garena.pay.android.helper.a.a(context);
        if (a5.g()) {
            int intValue = com.garena.pay.android.l.ERROR.b().intValue();
            List list3 = Collections.EMPTY_LIST;
            sVar.onResultObtained(intValue, list3, list3, a5.e());
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GGPayment.PaymentChannel paymentChannel = (GGPayment.PaymentChannel) it.next();
            if (String.valueOf(201069).equalsIgnoreCase(paymentChannel.a())) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (GGPayment.Denomination denomination : paymentChannel.d()) {
                    if (denomination.i()) {
                        arrayList2.add(denomination.c());
                    } else {
                        arrayList.add(denomination.c());
                    }
                }
                new C(context).U(arrayList, arrayList2).k(new h(sVar, paymentChannel, list2));
                return;
            }
        }
        com.garena.pay.android.l lVar = com.garena.pay.android.l.SUCCESS;
        sVar.onResultObtained(lVar.b().intValue(), ((GGPayment.PaymentChannel) list.get(0)).d(), list2, new Exception(lVar.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List x(List list, C.i iVar) {
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        if (iVar == null) {
            return new ArrayList(list);
        }
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        for (C0656p c0656p : iVar.d()) {
            if (c0656p != null) {
                try {
                    E a5 = E.a(c0656p);
                    if (a5 != null) {
                        hashMap.put(a5.f(), a5);
                    }
                } catch (RuntimeException e5) {
                    C0713k.b(e5);
                    hashSet.add(c0656p.e());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GGPayment.Denomination denomination = (GGPayment.Denomination) it.next();
            if (denomination != null) {
                String c5 = denomination.c();
                E e6 = (E) hashMap.get(c5);
                if (e6 != null) {
                    try {
                        String b5 = e6.b();
                        String d5 = e6.d();
                        long c6 = e6.c();
                        denomination.p(b5);
                        denomination.r(d5);
                        denomination.q(c6);
                        arrayList.add(denomination);
                    } catch (RuntimeException e7) {
                        C0713k.b(e7);
                        arrayList.add(denomination);
                    }
                } else {
                    if (!hashSet.contains(c5)) {
                        if (iVar.f(c5, denomination.i() ? "subs" : "inapp")) {
                        }
                    }
                    arrayList.add(denomination);
                }
            }
        }
        return arrayList;
    }

    public static void y(Intent intent) {
        k1.e eVar = intent == null ? null : (k1.e) intent.getSerializableExtra("com.garena.pay.android.extras.result");
        if (eVar == null) {
            C0802d t5 = t();
            TransactionStatus transactionStatus = TransactionStatus.CLOSED_WITH_ERROR;
            com.garena.pay.android.l lVar = com.garena.pay.android.l.UNKNOWN_ERROR;
            t5.D(transactionStatus, new W2.a(lVar.d(), lVar.b().intValue()), t().r(null, transactionStatus));
            return;
        }
        if (k1.e.i(eVar.h())) {
            C0802d t6 = t();
            TransactionStatus transactionStatus2 = TransactionStatus.CLOSED_WITH_ERROR;
            t6.D(transactionStatus2, new W2.a(eVar.g(), eVar.f().intValue()), t().r(eVar, transactionStatus2));
        } else {
            C0802d t7 = t();
            TransactionStatus transactionStatus3 = TransactionStatus.PROCESSED;
            t7.D(transactionStatus3, null, t().r(eVar, transactionStatus3));
        }
    }

    public static void z(Activity activity, GGPayment gGPayment, com.garena.pay.android.r rVar, int i5) {
        C0713k.i("processPayment", "start");
        A(activity, gGPayment, rVar, i5, null);
    }
}
