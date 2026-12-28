package com.garena.sdkunity;

import androidx.annotation.NonNull;
import c1.g;
import c1.i;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.model.CommitResp;
import com.beetalk.sdk.networking.model.LessIsMoreEvent;
import com.beetalk.sdk.networking.model.PricingEvent;
import com.beetalk.sdk.networking.s;
import com.beetalk.sdk.networking.service.E;
import com.garena.pay.android.C0802d;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.data.GGRedeemRequest;
import com.garena.pay.android.data.GGRedeemResponse;
import com.garena.pay.android.data.QueryPurchaseResult;
import com.garena.pay.android.data.TransactionInfo;
import com.garena.pay.android.data.TransactionStatus;
import com.garena.pay.android.l;
import com.garena.pay.android.ndk.RebateOptionItem;
import com.garena.pay.android.r;
import com.garena.pay.android.u;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k1.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class IAP {
    public static String EligibilityIpCountry = null;
    public static String EligibilityRegion = null;
    public static Locale IAPLocale = null;
    public static final int PAYMENT_REQUEST_ID = 4658;
    public static final String RETURN_NO_SESSION = "GGLoginSession.getCurrentSession() == null!";

    /* renamed from: b, reason: collision with root package name */
    private static int f12244b;

    /* renamed from: c, reason: collision with root package name */
    private static List f12245c;
    public static r PayResponseCallback = new r() { // from class: com.garena.sdkunity.IAP.1
        @Override // com.garena.pay.android.r
        public void onPaymentProcessed(TransactionStatus transactionStatus, Exception exc, TransactionInfo transactionInfo) {
            SdkUnity.Log("@IAP.PayResponseCallback: quantity: " + transactionInfo.f());
            UnityMessage.getInstance().sendToUnity(transactionStatus.b().intValue() >= TransactionStatus.CLOSED_WITH_ERROR.b().intValue() ? "onPaymentProcessed_Exception" : "onPaymentProcessed", IAP.Convert(transactionInfo, transactionStatus, exc));
        }
    };
    public static EventPayResponseCallbackImpl EventPayResponseCallback = new EventPayResponseCallbackImpl();

    /* renamed from: a, reason: collision with root package name */
    private static List f12243a = new ArrayList();
    public static C0802d.r PaymentOptionsCallback = new C0802d.r() { // from class: com.garena.sdkunity.IAP.2
        @Override // com.garena.pay.android.C0802d.r
        public void onResultObtained(List<GGPayment.PaymentChannel> list, Exception exc) {
            GetPaymentChannelsResult getPaymentChannelsResult = new GetPaymentChannelsResult();
            if (exc != null) {
                getPaymentChannelsResult.exception = exc.getMessage();
            }
            IAP.d(list);
            if (list != null) {
                getPaymentChannelsResult.paymentChannels = IAP.f12243a;
            }
            UnityMessage.getInstance().sendToUnity("onPaymentOptionsLoaded", getPaymentChannelsResult);
        }
    };

    public static void ClearPaymentOptions() {
        List list = f12243a;
        if (list != null) {
            list.clear();
        }
        List list2 = f12245c;
        if (list2 != null) {
            list2.clear();
        }
    }

    public static ProcessPaymentResult Convert(TransactionInfo transactionInfo, TransactionStatus transactionStatus, Exception exc) {
        ProcessPaymentResult processPaymentResult = new ProcessPaymentResult();
        processPaymentResult.status = transactionStatus.b().intValue();
        processPaymentResult.errorMessage = exc != null ? exc.getMessage() : "";
        if (transactionInfo == null) {
            processPaymentResult.errorCode = l.PAYMENT_GENERAL_ERROR.b().intValue();
            processPaymentResult.transactionStatus = TransactionStatus.CLOSED_WITH_ERROR.b().intValue();
            processPaymentResult.resultCode = e.a.ERROR.b().intValue();
            return processPaymentResult;
        }
        try {
            processPaymentResult.errorCode = transactionInfo.b();
        } catch (Exception unused) {
            processPaymentResult.errorCode = 0;
        }
        try {
            processPaymentResult.transactionStatus = transactionInfo.l().b().intValue();
        } catch (Exception unused2) {
            processPaymentResult.transactionStatus = -1;
        }
        try {
            processPaymentResult.resultCode = transactionInfo.i().b().intValue();
        } catch (Exception unused3) {
            processPaymentResult.resultCode = -1;
        }
        processPaymentResult.transactionId = transactionInfo.k();
        processPaymentResult.quantity = transactionInfo.f();
        processPaymentResult.name = transactionInfo.e();
        processPaymentResult.icon = transactionInfo.d();
        try {
            processPaymentResult.appPoints = transactionInfo.a();
        } catch (Exception unused4) {
            processPaymentResult.appPoints = 0;
        }
        try {
            processPaymentResult.rebateId = transactionInfo.g();
        } catch (Exception unused5) {
            processPaymentResult.rebateId = 0L;
        }
        processPaymentResult.remainingDays = transactionInfo.h();
        processPaymentResult.transactionError = transactionInfo.j();
        processPaymentResult.extras = transactionInfo.c();
        return processPaymentResult;
    }

    public static void GetRebateOptions(int i5, int i6) {
        C0802d.h(SdkUnity.getGameActivity(), i5, i6, new C0802d.n() { // from class: com.garena.sdkunity.IAP.3
            @Override // com.garena.pay.android.C0802d.n
            public void onGetRebateOptions(int i7, List<RebateOptionItem> list) {
                GetRebateOptionsResult getRebateOptionsResult = new GetRebateOptionsResult();
                getRebateOptionsResult.result = i7;
                getRebateOptionsResult.options = null;
                if (list != null) {
                    RebateOptionItem[] rebateOptionItemArr = new RebateOptionItem[list.size()];
                    getRebateOptionsResult.options = rebateOptionItemArr;
                    list.toArray(rebateOptionItemArr);
                }
                UnityMessage.getInstance().sendToUnity("onGetRebateOptions", getRebateOptionsResult);
            }
        });
    }

    public static void GetRebateOptionsForRebateIds(int i5, int i6, long[] jArr) {
        ArrayList arrayList = new ArrayList();
        for (long j5 : jArr) {
            arrayList.add(Long.valueOf(j5));
        }
        if (SdkUnity.ShouldLog()) {
            for (long j6 : jArr) {
                SdkUnity.Log("@IAP.GetRebateOptionsForRebateIds(): rebate: " + j6);
            }
        }
        C0802d.j(SdkUnity.getGameActivity(), i5, i6, null, arrayList, new C0802d.n() { // from class: com.garena.sdkunity.IAP.4
            @Override // com.garena.pay.android.C0802d.n
            public void onGetRebateOptions(int i7, List<RebateOptionItem> list) {
                GetRebateOptionsResult getRebateOptionsResult = new GetRebateOptionsResult();
                getRebateOptionsResult.result = i7;
                getRebateOptionsResult.options = null;
                if (list != null) {
                    RebateOptionItem[] rebateOptionItemArr = new RebateOptionItem[list.size()];
                    getRebateOptionsResult.options = rebateOptionItemArr;
                    list.toArray(rebateOptionItemArr);
                }
                UnityMessage.getInstance().sendToUnity("onGetRebateOptions", getRebateOptionsResult);
            }
        });
    }

    public static boolean IsGooglePlayServicesAvailable() {
        try {
            return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(SdkUnity.getGameActivity()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String LoadEventConfigs(String str, boolean z5) {
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        C0802d.l(SdkUnity.getGameActivity(), str, z5, new C0802d.l() { // from class: com.garena.sdkunity.IAP.8
            @Override // com.garena.pay.android.C0802d.l
            public void onEventResultObtained(int i5, List<LessIsMoreEvent> list, Exception exc) {
                LoadEventConfigsResult loadEventConfigsResult = new LoadEventConfigsResult();
                loadEventConfigsResult.result = i5;
                if (exc != null) {
                    loadEventConfigsResult.exception = exc.getMessage();
                }
                loadEventConfigsResult.eventsLessIsMore = list;
                UnityMessage.getInstance().sendToUnity("onLoadEventConfigsResult", loadEventConfigsResult);
            }
        });
        return "";
    }

    public static String LoadEventPaymentOptions(String str, int i5, int i6, String str2, boolean z5) {
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        GGPayment.GGPaymentBuilder gGPaymentBuilder = new GGPayment.GGPaymentBuilder();
        gGPaymentBuilder.b(SdkUnity.appId).c(C0755s.w().H().h()).o(C0755s.w().H().c()).n(i5).m(i6).i(C0755s.w().D().intValue()).q(str2).d(z5).j(-1L);
        Locale locale = IAPLocale;
        if (locale != null) {
            gGPaymentBuilder.h(locale);
        }
        String str3 = EligibilityRegion;
        if (str3 != null) {
            gGPaymentBuilder.l(str3);
        }
        String str4 = EligibilityIpCountry;
        if (str4 != null) {
            gGPaymentBuilder.e(str4);
        }
        int i7 = f12244b;
        if (i7 != 0) {
            gGPaymentBuilder.p(Integer.valueOf(i7));
        }
        C0802d.g(SdkUnity.getGameActivity(), gGPaymentBuilder.a(), str, new C0802d.s() { // from class: com.garena.sdkunity.IAP.9
            @Override // com.garena.pay.android.C0802d.s
            public void onResultObtained(int i8, List<GGPayment.Denomination> list, List<PricingEvent> list2, Exception exc) {
                GetEventsPricingResult getEventsPricingResult = new GetEventsPricingResult();
                getEventsPricingResult.result = i8;
                if (exc != null) {
                    getEventsPricingResult.exception = exc.getMessage();
                }
                List unused = IAP.f12245c = list;
                getEventsPricingResult.paymentOptions = list;
                getEventsPricingResult.pricingEvents = list2;
                UnityMessage.getInstance().sendToUnity("onEventPaymentOptionsLoaded", getEventsPricingResult);
            }
        });
        return "";
    }

    public static String LoadPaymentOptions(int i5, int i6, String str, boolean z5, long j5, boolean z6) {
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        GGPayment.GGPaymentBuilder gGPaymentBuilder = new GGPayment.GGPaymentBuilder();
        GGPayment.GGPaymentBuilder d5 = gGPaymentBuilder.b(SdkUnity.appId).c(C0755s.w().H().h()).o(C0755s.w().H().c()).n(i5).m(i6).i(C0755s.w().D().intValue()).q(str).d(z6);
        if (z5) {
            j5 = -1;
        }
        d5.j(j5);
        Locale locale = IAPLocale;
        if (locale != null) {
            gGPaymentBuilder.h(locale);
        }
        String str2 = EligibilityRegion;
        if (str2 != null) {
            gGPaymentBuilder.l(str2);
        }
        String str3 = EligibilityIpCountry;
        if (str3 != null) {
            gGPaymentBuilder.e(str3);
        }
        int i7 = f12244b;
        if (i7 != 0) {
            gGPaymentBuilder.p(Integer.valueOf(i7));
        }
        C0802d.s(SdkUnity.getGameActivity(), gGPaymentBuilder.a(), PaymentOptionsCallback);
        return "";
    }

    public static void ObtainPendingTransactions() {
        SdkUnity.getGameActivity().runOnUiThread(new Runnable() { // from class: com.garena.sdkunity.IAP.7
            @Override // java.lang.Runnable
            public void run() {
                C0802d.m(new X.e<F2.a>() { // from class: com.garena.sdkunity.IAP.7.1
                    @Override // com.beetalk.sdk.plugin.b
                    public void onPluginResult(F2.a aVar) {
                        List<QueryPurchaseResult.Order> list;
                        ObtainPendingTransactionsResult obtainPendingTransactionsResult = new ObtainPendingTransactionsResult();
                        if (aVar.h()) {
                            obtainPendingTransactionsResult.result = 0;
                            obtainPendingTransactionsResult.errorMessage = "";
                            QueryPurchaseResult queryPurchaseResult = (QueryPurchaseResult) aVar.j();
                            if (queryPurchaseResult == null || (list = queryPurchaseResult.orders) == null) {
                                obtainPendingTransactionsResult.transactions = new PendingTransaction[0];
                            } else {
                                obtainPendingTransactionsResult.transactions = new PendingTransaction[list.size()];
                                for (int i5 = 0; i5 < queryPurchaseResult.orders.size(); i5++) {
                                    QueryPurchaseResult.Order order = queryPurchaseResult.orders.get(i5);
                                    PendingTransaction pendingTransaction = new PendingTransaction();
                                    pendingTransaction.id = order.id;
                                    List<String> list2 = order.productIds;
                                    if (list2 != null) {
                                        pendingTransaction.productIds = (String[]) list2.toArray(new String[0]);
                                    } else {
                                        pendingTransaction.productIds = new String[0];
                                    }
                                    Integer num = order.serverId;
                                    pendingTransaction.serverId = num != null ? num.intValue() : 0;
                                    Integer num2 = order.roleId;
                                    pendingTransaction.roleId = num2 != null ? num2.intValue() : 0;
                                    obtainPendingTransactionsResult.transactions[i5] = pendingTransaction;
                                }
                            }
                        } else {
                            obtainPendingTransactionsResult.result = aVar.d().b().intValue();
                            obtainPendingTransactionsResult.errorMessage = aVar.e().getMessage();
                            obtainPendingTransactionsResult.transactions = new PendingTransaction[0];
                        }
                        UnityMessage.getInstance().sendToUnity("onObtainPendingTransactionsResult", obtainPendingTransactionsResult);
                    }
                });
            }
        });
    }

    public static String ProcessEventPayment(String str, String str2, String str3, int i5, int i6, String str4, boolean z5) {
        GGPayment.Denomination denomination;
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        List list = f12245c;
        if (list == null) {
            return "No event denominations!";
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                denomination = null;
                break;
            }
            denomination = (GGPayment.Denomination) it.next();
            if (denomination.c().equals(str2)) {
                break;
            }
        }
        if (denomination == null) {
            return "Denomination not found!";
        }
        denomination.m(str3);
        GGPayment.GGPaymentBuilder gGPaymentBuilder = new GGPayment.GGPaymentBuilder();
        gGPaymentBuilder.b(SdkUnity.appId).c(C0755s.w().H().h()).o(C0755s.w().H().c()).n(i5).m(i6).i(C0755s.w().D().intValue()).f(z5).q(str4);
        Locale locale = IAPLocale;
        if (locale != null) {
            gGPaymentBuilder.h(locale);
        }
        String str5 = EligibilityRegion;
        if (str5 != null) {
            gGPaymentBuilder.l(str5);
        }
        String str6 = EligibilityIpCountry;
        if (str6 != null) {
            gGPaymentBuilder.e(str6);
        }
        int i7 = f12244b;
        if (i7 != 0) {
            gGPaymentBuilder.p(Integer.valueOf(i7));
        }
        C0802d.n(SdkUnity.getGameActivity(), gGPaymentBuilder.a(), str, denomination, PAYMENT_REQUEST_ID, new C0802d.p() { // from class: com.garena.sdkunity.IAP.10
            @Override // com.garena.pay.android.C0802d.p
            public void onResultObtained(int i8, String str7, Exception exc) {
                if (i8 != 0) {
                    IAP.EventPayResponseCallback.onEventPayInitFailure(i8, exc);
                }
            }
        }, EventPayResponseCallback);
        return "";
    }

    public static String ProcessPayment(int i5, int i6, String str, long j5, boolean z5) {
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        GGPayment.GGPaymentBuilder gGPaymentBuilder = new GGPayment.GGPaymentBuilder();
        gGPaymentBuilder.b(SdkUnity.appId).c(C0755s.w().H().h()).o(C0755s.w().H().c()).n(i5).m(i6).i(C0755s.w().D().intValue()).q(str).f(z5).j(j5);
        Locale locale = IAPLocale;
        if (locale != null) {
            gGPaymentBuilder.h(locale);
        }
        String str2 = EligibilityRegion;
        if (str2 != null) {
            gGPaymentBuilder.l(str2);
        }
        String str3 = EligibilityIpCountry;
        if (str3 != null) {
            gGPaymentBuilder.e(str3);
        }
        int i7 = f12244b;
        if (i7 != 0) {
            gGPaymentBuilder.p(Integer.valueOf(i7));
        }
        C0802d.z(SdkUnity.getGameActivity(), gGPaymentBuilder.a(), PayResponseCallback, PAYMENT_REQUEST_ID);
        return "";
    }

    public static String ProcessPaymentWithChannelItem(int i5, int i6, String str, String str2, String str3, boolean z5) {
        String str4;
        GGPayment.Denomination denomination;
        GGPayment.PaymentChannel paymentChannel;
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        if (C0802d.u()) {
            return c(i5, i6, str3);
        }
        List list = f12243a;
        GGPayment.PaymentChannel paymentChannel2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    paymentChannel = null;
                    break;
                }
                paymentChannel = (GGPayment.PaymentChannel) it.next();
                if (paymentChannel.a().equals(str2)) {
                    break;
                }
            }
            if (paymentChannel != null) {
                for (GGPayment.Denomination denomination2 : paymentChannel.d()) {
                    if (denomination2.c().equals(str3)) {
                        str4 = str2;
                        paymentChannel2 = paymentChannel;
                        denomination = denomination2;
                        break;
                    }
                }
            }
            str4 = str2;
            denomination = null;
            paymentChannel2 = paymentChannel;
        } else {
            str4 = str2;
            denomination = null;
        }
        if (paymentChannel2 == null || denomination == null) {
            SdkUnity.LogError("@IAP.ProcessPaymentWithChannelItem(): cannot find " + str4 + ":" + str3);
            return "@IAP.ProcessPaymentWithChannelItem(): cannot find " + str4 + ":" + str3;
        }
        GGPayment.GGPaymentBuilder gGPaymentBuilder = new GGPayment.GGPaymentBuilder();
        gGPaymentBuilder.b(SdkUnity.appId).c(C0755s.w().H().h()).o(C0755s.w().H().c()).n(i5).m(i6).i(C0755s.w().D().intValue()).f(z5).q(str);
        Locale locale = IAPLocale;
        if (locale != null) {
            gGPaymentBuilder.h(locale);
        }
        String str5 = EligibilityRegion;
        if (str5 != null) {
            gGPaymentBuilder.l(str5);
        }
        String str6 = EligibilityIpCountry;
        if (str6 != null) {
            gGPaymentBuilder.e(str6);
        }
        int i7 = f12244b;
        if (i7 != 0) {
            gGPaymentBuilder.p(Integer.valueOf(i7));
        }
        C0802d.B(SdkUnity.getGameActivity(), gGPaymentBuilder.a(), PayResponseCallback, denomination, paymentChannel2.a(), PAYMENT_REQUEST_ID);
        return "";
    }

    public static void Redeem(int i5, int i6, long j5) {
        C0802d.o(SdkUnity.getGameActivity(), new GGRedeemRequest(C0755s.w().H().c(), i5, i6, j5), new C0802d.o() { // from class: com.garena.sdkunity.IAP.5
            @Override // com.garena.pay.android.C0802d.o
            public void onRedeemResultObtained(int i7, GGRedeemResponse gGRedeemResponse) {
                RedeemResult redeemResult = new RedeemResult();
                redeemResult.result = i7;
                redeemResult.response = gGRedeemResponse;
                UnityMessage.getInstance().sendToUnity("onRedeemResultObtained", redeemResult);
            }
        });
    }

    public static String ScanGoogleInAppPurchaseInventory(final int i5, final int i6, final boolean z5) {
        if (C0755s.w() == null || C0755s.w().H() == null) {
            return RETURN_NO_SESSION;
        }
        SdkUnity.getGameActivity().runOnUiThread(new Runnable() { // from class: com.garena.sdkunity.IAP.6
            @Override // java.lang.Runnable
            public void run() {
                C0802d.E(SdkUnity.getGameActivity(), SdkUnity.appId, C0755s.w().H().c(), i5, i6, IAP.EligibilityRegion, IAP.f12244b, z5, new u() { // from class: com.garena.sdkunity.IAP.6.1
                    @Override // com.garena.pay.android.u
                    public void onResult(@NonNull List<u.b> list) {
                        ScanGoogleInAppPurchaseInventoryResult scanGoogleInAppPurchaseInventoryResult = new ScanGoogleInAppPurchaseInventoryResult();
                        if (list != null) {
                            scanGoogleInAppPurchaseInventoryResult.Copy((u.b[]) list.toArray(new u.b[list.size()]));
                        }
                        UnityMessage.getInstance().sendToUnity("onScanGoogleInAppPurchaseInventoryResult", scanGoogleInAppPurchaseInventoryResult);
                    }
                });
            }
        });
        return "";
    }

    public static void SetEligibilityIpCountry(String str) {
        EligibilityIpCountry = str;
    }

    public static void SetEligibilityRegion(String str) {
        EligibilityRegion = str;
    }

    public static void SetLocale(String str, String str2) {
        IAPLocale = new Locale(str, str2);
    }

    public static void SetPaymentTestChannel(boolean z5) {
        C0802d.F(z5);
        List list = f12243a;
        if (list != null) {
            list.clear();
        }
    }

    public static void SetTopupLimit(int i5) {
        f12244b = i5;
    }

    public static /* synthetic */ Object a(i iVar) {
        if (iVar.z() || iVar.x() || iVar.v() == null) {
            UnityMessage.getInstance().sendToUnity("onPaymentProcessed_Exception", b(iVar.u() != null ? iVar.u().getMessage() : "Cancelled"));
            return null;
        }
        CommitResp commitResp = (CommitResp) iVar.v();
        if (commitResp.d() != s.SUCCESS.b()) {
            UnityMessage.getInstance().sendToUnity("onPaymentProcessed_Exception", b(commitResp.n()));
            return null;
        }
        ProcessPaymentResult processPaymentResult = new ProcessPaymentResult();
        TransactionStatus transactionStatus = TransactionStatus.PROCESSED;
        processPaymentResult.status = transactionStatus.b().intValue();
        processPaymentResult.transactionStatus = transactionStatus.b().intValue();
        processPaymentResult.resultCode = e.a.SUCCESS.b().intValue();
        processPaymentResult.errorCode = l.SUCCESS.b().intValue();
        processPaymentResult.quantity = 1;
        processPaymentResult.transactionId = commitResp.k();
        processPaymentResult.name = commitResp.m();
        processPaymentResult.icon = commitResp.l();
        processPaymentResult.appPoints = commitResp.j();
        processPaymentResult.rebateId = commitResp.o();
        processPaymentResult.remainingDays = commitResp.p();
        HashMap hashMap = new HashMap();
        hashMap.put("app_point_amount", String.valueOf(commitResp.j()));
        hashMap.put("txn_id", commitResp.k());
        hashMap.put("item_name", commitResp.m());
        hashMap.put("item_icon", commitResp.l());
        hashMap.put("rebate_card_id", String.valueOf(commitResp.o()));
        hashMap.put("remaining_days", String.valueOf(commitResp.p()));
        hashMap.put("quantity", String.valueOf(processPaymentResult.quantity));
        processPaymentResult.extras = hashMap;
        UnityMessage.getInstance().sendToUnity("onPaymentProcessed", processPaymentResult);
        return null;
    }

    private static ProcessPaymentResult b(String str) {
        ProcessPaymentResult processPaymentResult = new ProcessPaymentResult();
        TransactionStatus transactionStatus = TransactionStatus.CLOSED_WITH_ERROR;
        processPaymentResult.status = transactionStatus.b().intValue();
        processPaymentResult.transactionStatus = transactionStatus.b().intValue();
        processPaymentResult.resultCode = e.a.ERROR.b().intValue();
        processPaymentResult.errorCode = l.UNKNOWN_ERROR.b().intValue();
        if (str == null) {
            str = "";
        }
        processPaymentResult.errorMessage = str;
        return processPaymentResult;
    }

    private static String c(int i5, int i6, String str) {
        E.v(i5, i6, str).l(new g() { // from class: com.garena.sdkunity.b
            @Override // c1.g
            public final Object a(i iVar) {
                return IAP.a(iVar);
            }
        }, i.f9285k);
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(List list) {
        GGPayment.PaymentChannel paymentChannel;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GGPayment.PaymentChannel paymentChannel2 = (GGPayment.PaymentChannel) it.next();
            Iterator it2 = f12243a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    paymentChannel = (GGPayment.PaymentChannel) it2.next();
                    if (paymentChannel.a().equals(paymentChannel2.a())) {
                        break;
                    }
                } else {
                    paymentChannel = null;
                    break;
                }
            }
            if (paymentChannel == null) {
                f12243a.add(paymentChannel2);
            } else if (paymentChannel2.d() != null) {
                List d5 = paymentChannel.d();
                if (d5 == null) {
                    d5 = new ArrayList();
                }
                for (GGPayment.Denomination denomination : paymentChannel2.d()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= d5.size()) {
                            d5.add(denomination);
                            break;
                        }
                        if (denomination.c().equals(((GGPayment.Denomination) d5.get(i5)).c())) {
                            d5.set(i5, denomination);
                            break;
                        }
                        i5++;
                    }
                }
                paymentChannel.m(d5);
            }
        }
    }

    public static String LoadPaymentOptions(int i5, int i6, String str, boolean z5, int[] iArr, long[] jArr) {
        if (C0755s.w() == null) {
            return RETURN_NO_SESSION;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        if (iArr != null) {
            for (int i8 : iArr) {
                arrayList.add(Integer.toString(i8));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (jArr != null) {
            for (long j5 : jArr) {
                arrayList2.add(Long.toString(j5));
            }
        }
        if (SdkUnity.ShouldLog()) {
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList.get(i9);
                i9++;
                SdkUnity.Log("@IAP.LoadPaymentOptions(): item: " + ((String) obj));
            }
            int size2 = arrayList2.size();
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                SdkUnity.Log("@IAP.LoadPaymentOptions(): rebate: " + ((String) obj2));
            }
        }
        GGPayment.GGPaymentBuilder gGPaymentBuilder = new GGPayment.GGPaymentBuilder();
        gGPaymentBuilder.b(SdkUnity.appId).c(C0755s.w().H().h()).o(C0755s.w().H().c()).n(i5).m(i6).i(C0755s.w().D().intValue()).q(str).d(z5).g(arrayList).k(arrayList2).j(-1L);
        if (arrayList2.size() <= 0) {
            gGPaymentBuilder.j(-1L);
        }
        Locale locale = IAPLocale;
        if (locale != null) {
            gGPaymentBuilder.h(locale);
        }
        String str2 = EligibilityRegion;
        if (str2 != null) {
            gGPaymentBuilder.l(str2);
        }
        String str3 = EligibilityIpCountry;
        if (str3 != null) {
            gGPaymentBuilder.e(str3);
        }
        int i10 = f12244b;
        if (i10 != 0) {
            gGPaymentBuilder.p(Integer.valueOf(i10));
        }
        C0802d.s(SdkUnity.getGameActivity(), gGPaymentBuilder.a(), PaymentOptionsCallback);
        return "";
    }
}
