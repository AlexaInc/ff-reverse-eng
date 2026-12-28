package com.appsflyer.internal;

import android.os.Build;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1xSDK;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFd1ySDK implements AFd1xSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long copy = -1417917781629150226L;
    private static int copydefault = 1;
    private static int equals;

    @NotNull
    private final s7.i AFAdRevenueData;

    @NotNull
    private final s7.i areAllFieldsValid;

    @NotNull
    private final String component1;

    @NotNull
    private final s7.i component2;

    @NotNull
    private final s7.i component3;
    private AFd1xSDK.AFa1ySDK component4;

    @NotNull
    private final s7.i getCurrencyIso4217Code;

    @NotNull
    private final s7.i getMediationNetwork;

    @NotNull
    private final s7.i getMonetizationNetwork;

    @NotNull
    private AFc1bSDK getRevenue;

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements Function0<AFf1lSDK> {
        AnonymousClass1() {
            super(0);
        }

        @NotNull
        /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final AFf1lSDK invoke() {
            AFf1lSDK component1 = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).component1();
            Intrinsics.checkNotNullExpressionValue(component1, "");
            return component1;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$2, reason: invalid class name */
    static final class AnonymousClass2 extends G7.n implements Function0<ExecutorService> {
        AnonymousClass2() {
            super(0);
        }

        @NotNull
        /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            ExecutorService mediationNetwork = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).getMediationNetwork();
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            return mediationNetwork;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$3, reason: invalid class name */
    static final class AnonymousClass3 extends G7.n implements Function0<AFc1oSDK> {
        AnonymousClass3() {
            super(0);
        }

        @NotNull
        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final AFc1oSDK invoke() {
            AFc1oSDK component2 = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).component2();
            Intrinsics.checkNotNullExpressionValue(component2, "");
            return component2;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$4, reason: invalid class name */
    static final class AnonymousClass4 extends G7.n implements Function0<AFd1uSDK> {
        AnonymousClass4() {
            super(0);
        }

        @NotNull
        /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final AFd1uSDK invoke() {
            AFc1gSDK registerClient = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).registerClient();
            Intrinsics.checkNotNullExpressionValue(registerClient, "");
            return new AFd1uSDK(registerClient);
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$5, reason: invalid class name */
    static final class AnonymousClass5 extends G7.n implements Function0<AFc1pSDK> {
        AnonymousClass5() {
            super(0);
        }

        @NotNull
        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final AFc1pSDK invoke() {
            AFc1pSDK currencyIso4217Code = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).getCurrencyIso4217Code();
            Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
            return currencyIso4217Code;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$6, reason: invalid class name */
    static final class AnonymousClass6 extends G7.n implements Function0<AFd1vSDK> {
        AnonymousClass6() {
            super(0);
        }

        @NotNull
        /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final AFd1vSDK invoke() {
            return new AFd1vSDK(AFd1ySDK.this.AFAdRevenueData());
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFd1ySDK$9, reason: invalid class name */
    static final class AnonymousClass9 extends G7.n implements Function0<AFf1cSDK> {
        AnonymousClass9() {
            super(0);
        }

        @NotNull
        /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final AFf1cSDK invoke() {
            AFf1cSDK AFKeystoreWrapper = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).AFKeystoreWrapper();
            Intrinsics.checkNotNullExpressionValue(AFKeystoreWrapper, "");
            return AFKeystoreWrapper;
        }
    }

    public AFd1ySDK(@NotNull AFc1bSDK aFc1bSDK) {
        Intrinsics.checkNotNullParameter(aFc1bSDK, "");
        this.getRevenue = aFc1bSDK;
        this.getCurrencyIso4217Code = s7.j.a(new AnonymousClass1());
        this.getMediationNetwork = s7.j.a(new AnonymousClass5());
        this.getMonetizationNetwork = s7.j.a(new AnonymousClass3());
        this.AFAdRevenueData = s7.j.a(new AnonymousClass9());
        this.component2 = s7.j.a(new AnonymousClass2());
        this.component1 = "6.17.3";
        this.areAllFieldsValid = s7.j.a(new AnonymousClass4());
        this.component3 = s7.j.a(new AnonymousClass6());
    }

    private final AFh1aSDK areAllFieldsValid() {
        AFi1zSDK aFi1zSDK;
        int i5 = copydefault + 53;
        equals = i5 % 128;
        if (i5 % 2 != 0) {
            AFi1wSDK aFi1wSDK = getMediationNetwork().AFAdRevenueData.AFAdRevenueData;
            throw null;
        }
        AFi1wSDK aFi1wSDK2 = getMediationNetwork().AFAdRevenueData.AFAdRevenueData;
        if (aFi1wSDK2 != null && (aFi1zSDK = aFi1wSDK2.getMonetizationNetwork) != null) {
            equals = (copydefault + 37) % 128;
            return aFi1zSDK.getCurrencyIso4217Code;
        }
        int i6 = copydefault + 79;
        equals = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final AFf1cSDK component1() {
        equals = (copydefault + 17) % 128;
        AFf1cSDK aFf1cSDK = (AFf1cSDK) this.AFAdRevenueData.getValue();
        int i5 = copydefault + 113;
        equals = i5 % 128;
        if (i5 % 2 == 0) {
            return aFf1cSDK;
        }
        throw null;
    }

    @NotNull
    private AFd1wSDK component2() {
        int i5 = equals + 29;
        copydefault = i5 % 128;
        if (i5 % 2 != 0) {
            return (AFd1wSDK) this.component3.getValue();
        }
        throw null;
    }

    private final AFc1oSDK component3() {
        equals = (copydefault + 97) % 128;
        AFc1oSDK aFc1oSDK = (AFc1oSDK) this.getMonetizationNetwork.getValue();
        copydefault = (equals + 29) % 128;
        return aFc1oSDK;
    }

    private final ExecutorService component4() {
        return (ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this));
    }

    private final void copy() {
        String mediationNetwork;
        int i5 = equals + 101;
        copydefault = i5 % 128;
        if (i5 % 2 == 0) {
            areAllFieldsValid();
            throw null;
        }
        AFh1aSDK areAllFieldsValid = areAllFieldsValid();
        if (areAllFieldsValid != null) {
            if (!AFAdRevenueData(areAllFieldsValid)) {
                AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
                return;
            }
            int i6 = equals + 23;
            copydefault = i6 % 128;
            if (i6 % 2 == 0) {
                mediationNetwork = component1().getMediationNetwork();
                int i7 = 66 / 0;
                if (mediationNetwork == null) {
                    return;
                }
            } else {
                mediationNetwork = component1().getMediationNetwork();
                if (mediationNetwork == null) {
                    return;
                }
            }
            String jSONObject = new JSONObject((Map) getRevenue(new Object[]{getCurrencyIso4217Code(areAllFieldsValid), AFAdRevenueData().getMediationNetwork()}, -1519321264, 1519321264, (int) System.currentTimeMillis())).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "");
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            getRevenue(new Object[]{this, jSONObject, mediationNetwork}, -1047452469, 1047452473, System.identityHashCode(this));
        }
    }

    private final synchronized void copydefault() {
        boolean z5;
        try {
            AFh1aSDK areAllFieldsValid = areAllFieldsValid();
            if (areAllFieldsValid != null) {
                if (areAllFieldsValid.getRevenue == -1) {
                    equals = (copydefault + 109) % 128;
                    component3().getCurrencyIso4217Code("af_send_exc_to_server_window");
                } else if (component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L) == -1) {
                    getMediationNetwork(areAllFieldsValid);
                }
                z5 = getMonetizationNetwork(areAllFieldsValid);
            } else {
                z5 = false;
            }
            AFd1xSDK.AFa1ySDK aFa1ySDK = this.component4;
            if (aFa1ySDK != null) {
                int i5 = equals + 67;
                copydefault = i5 % 128;
                if (i5 % 2 != 0) {
                    aFa1ySDK.onConfigurationChanged(z5);
                } else {
                    aFa1ySDK.onConfigurationChanged(z5);
                    throw null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x00b5, code lost:
    
        if (r4 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0099, code lost:
    
        if (r4 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        if (r4 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        r4 = kotlin.text.StringsKt.toIntOrNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bb, code lost:
    
        if (r4 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
    
        r4 = r4.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014f, code lost:
    
        if (r0.intValue() != (-1)) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized void equals() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1ySDK.equals():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrencyIso4217Code(AFd1ySDK aFd1ySDK) {
        equals = (copydefault + 119) % 128;
        Intrinsics.checkNotNullParameter(aFd1ySDK, "");
        aFd1ySDK.copy();
        equals = (copydefault + 11) % 128;
    }

    private final AFf1lSDK getMediationNetwork() {
        AFf1lSDK aFf1lSDK;
        int i5 = copydefault + 121;
        equals = i5 % 128;
        if (i5 % 2 != 0) {
            aFf1lSDK = (AFf1lSDK) this.getCurrencyIso4217Code.getValue();
            int i6 = 71 / 0;
        } else {
            aFf1lSDK = (AFf1lSDK) this.getCurrencyIso4217Code.getValue();
        }
        equals = (copydefault + 31) % 128;
        return aFf1lSDK;
    }

    public static final /* synthetic */ AFc1bSDK getMonetizationNetwork(AFd1ySDK aFd1ySDK) {
        int i5 = copydefault;
        equals = (i5 + 19) % 128;
        AFc1bSDK aFc1bSDK = aFd1ySDK.getRevenue;
        equals = (i5 + 97) % 128;
        return aFc1bSDK;
    }

    public static /* synthetic */ Object getRevenue(Object[] objArr, int i5, int i6, int i7) {
        int i8 = (i5 * (-464)) + (i6 * (-929));
        int i9 = ~i5;
        int i10 = i6 | i7;
        int i11 = i8 + (((~i10) | i9) * (-465)) + ((i6 | (~(i7 | i9))) * 930) + ((i9 | i10) * 465);
        if (i11 == 1) {
            final AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
            AFd1xSDK.AFa1ySDK aFa1ySDK = (AFd1xSDK.AFa1ySDK) objArr[1];
            copydefault = (equals + 57) % 128;
            aFd1ySDK.component4 = aFa1ySDK;
            ((ExecutorService) getRevenue(new Object[]{aFd1ySDK}, -1221964614, 1221964616, System.identityHashCode(aFd1ySDK))).execute(new Runnable() { // from class: com.appsflyer.internal.t
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1ySDK.getMediationNetwork(AFd1ySDK.this);
                }
            });
            copydefault = (equals + 61) % 128;
            return null;
        }
        if (i11 == 2) {
            return getMediationNetwork(objArr);
        }
        if (i11 == 3) {
            return AFAdRevenueData(objArr);
        }
        if (i11 == 4) {
            return getCurrencyIso4217Code(objArr);
        }
        Map map = (Map) objArr[0];
        List list = (List) objArr[1];
        equals = (copydefault + 47) % 128;
        Map l5 = kotlin.collections.F.l(new Pair[]{s7.u.a("deviceInfo", map), s7.u.a("excs", AFd1tSDK.AFAdRevenueData(list))});
        copydefault = (equals + 11) % 128;
        return l5;
    }

    @NotNull
    public final AFd1zSDK AFAdRevenueData() {
        equals = (copydefault + 119) % 128;
        AFd1zSDK aFd1zSDK = (AFd1zSDK) this.areAllFieldsValid.getValue();
        int i5 = equals + 95;
        copydefault = i5 % 128;
        if (i5 % 2 != 0) {
            return aFd1zSDK;
        }
        throw null;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        final AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
        final Throwable th = (Throwable) objArr[1];
        final String str = (String) objArr[2];
        int i5 = equals + 121;
        copydefault = i5 % 128;
        if (i5 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            Intrinsics.checkNotNullParameter(str, "");
            ((ExecutorService) getRevenue(new Object[]{aFd1ySDK}, -1221964614, 1221964616, System.identityHashCode(aFd1ySDK))).execute(new Runnable() { // from class: com.appsflyer.internal.u
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1ySDK.getMediationNetwork(AFd1ySDK.this, th, str);
                }
            });
            return null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getRevenue(new Object[]{aFd1ySDK}, -1221964614, 1221964616, System.identityHashCode(aFd1ySDK))).execute(new Runnable() { // from class: com.appsflyer.internal.u
            @Override // java.lang.Runnable
            public final void run() {
                AFd1ySDK.getMediationNetwork(AFd1ySDK.this, th, str);
            }
        });
        throw null;
    }

    private static void a(String str, int i5, Object[] objArr) {
        char[] cArr = str;
        if (str != null) {
            $11 = ($10 + 37) % 128;
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        AFk1lSDK aFk1lSDK = new AFk1lSDK();
        aFk1lSDK.getMonetizationNetwork = i5;
        int length = cArr2.length;
        long[] jArr = new long[length];
        aFk1lSDK.getRevenue = 0;
        while (true) {
            int i6 = aFk1lSDK.getRevenue;
            if (i6 >= cArr2.length) {
                break;
            }
            $11 = ($10 + 29) % 128;
            jArr[i6] = (cArr2[i6] ^ (i6 * aFk1lSDK.getMonetizationNetwork)) ^ (copy ^ (-2523060390901184290L));
            aFk1lSDK.getRevenue = i6 + 1;
        }
        char[] cArr3 = new char[length];
        aFk1lSDK.getRevenue = 0;
        while (true) {
            int i7 = aFk1lSDK.getRevenue;
            if (i7 >= cArr2.length) {
                break;
            }
            $11 = ($10 + 77) % 128;
            cArr3[i7] = (char) jArr[i7];
            aFk1lSDK.getRevenue = i7 + 1;
        }
        String str2 = new String(cArr3);
        int i8 = $11 + 87;
        $10 = i8 % 128;
        if (i8 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
        equals = (copydefault + 39) % 128;
        ExecutorService executorService = (ExecutorService) aFd1ySDK.component2.getValue();
        int i5 = copydefault + 45;
        equals = i5 % 128;
        if (i5 % 2 == 0) {
            return executorService;
        }
        throw null;
    }

    private final AFc1pSDK getMonetizationNetwork() {
        AFc1pSDK aFc1pSDK;
        int i5 = copydefault + 49;
        equals = i5 % 128;
        if (i5 % 2 != 0) {
            aFc1pSDK = (AFc1pSDK) this.getMediationNetwork.getValue();
            int i6 = 51 / 0;
        } else {
            aFc1pSDK = (AFc1pSDK) this.getMediationNetwork.getValue();
        }
        int i7 = equals + 63;
        copydefault = i7 % 128;
        if (i7 % 2 != 0) {
            return aFc1pSDK;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1ySDK aFd1ySDK, Throwable th, String str) {
        copydefault = (equals + 67) % 128;
        Intrinsics.checkNotNullParameter(aFd1ySDK, "");
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1aSDK areAllFieldsValid = aFd1ySDK.areAllFieldsValid();
        boolean z5 = false;
        if (areAllFieldsValid != null && aFd1ySDK.getMonetizationNetwork(areAllFieldsValid)) {
            z5 = true;
        }
        if (z5) {
            copydefault = (equals + 33) % 128;
            aFd1ySDK.AFAdRevenueData().getRevenue(th, str);
        }
    }

    private final boolean getMonetizationNetwork(AFh1aSDK aFh1aSDK) {
        int i5 = copydefault + 105;
        equals = i5 % 128;
        if (i5 % 2 == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long currencyIso4217Code = component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
            if (aFh1aSDK.getMediationNetwork >= TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis)) {
                if (currencyIso4217Code == -1 || currencyIso4217Code < currentTimeMillis) {
                    return false;
                }
                return getRevenue(aFh1aSDK);
            }
            int i6 = equals + 123;
            copydefault = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        long j5 = aFh1aSDK.getMediationNetwork;
        TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis2);
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getCurrencyIso4217Code() {
        int i5 = copydefault + 51;
        equals = i5 % 128;
        if (i5 % 2 == 0) {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.v
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1ySDK.getCurrencyIso4217Code(AFd1ySDK.this);
                }
            });
            equals = (copydefault + 113) % 128;
        } else {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.v
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1ySDK.getCurrencyIso4217Code(AFd1ySDK.this);
                }
            });
            throw null;
        }
    }

    private final boolean AFAdRevenueData(AFh1aSDK aFh1aSDK) {
        long currentTimeMillis = System.currentTimeMillis();
        long currencyIso4217Code = component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        if (aFh1aSDK.getMediationNetwork >= TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis) && currencyIso4217Code != -1) {
            int i5 = copydefault + 51;
            equals = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            if (currencyIso4217Code >= currentTimeMillis) {
                int mediationNetwork = component3().getMediationNetwork("af_send_exc_min", -1);
                if (mediationNetwork != -1 && AFAdRevenueData().AFAdRevenueData() >= mediationNetwork) {
                    return getRevenue(aFh1aSDK);
                }
                int i6 = copydefault + 103;
                equals = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 15 / 0;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1ySDK aFd1ySDK) {
        int i5 = copydefault + 121;
        equals = i5 % 128;
        if (i5 % 2 == 0) {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.equals();
        } else {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.equals();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRevenue(AFd1ySDK aFd1ySDK) {
        int i5 = equals + 85;
        copydefault = i5 % 128;
        if (i5 % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.copydefault();
        } else {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.copydefault();
            throw null;
        }
    }

    private final Map<String, String> getCurrencyIso4217Code(AFh1aSDK aFh1aSDK) {
        Object[] objArr = new Object[1];
        a("퍒䪹\ue0a7ắ뒸", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 39419, objArr);
        Map<String, String> l5 = kotlin.collections.F.l(new Pair[]{s7.u.a(((String) objArr[0]).intern(), Build.BRAND), s7.u.a("model", Build.MODEL), s7.u.a("app_id", getMonetizationNetwork().getRevenue.getRevenue.getPackageName()), s7.u.a("p_ex", new AFa1ySDK().getMediationNetwork()), s7.u.a("api", String.valueOf(Build.VERSION.SDK_INT)), s7.u.a("sdk", this.component1), s7.u.a("uid", AFb1jSDK.getRevenue(getMonetizationNetwork().getMonetizationNetwork)), s7.u.a("exc_config", aFh1aSDK.getMonetizationNetwork())});
        copydefault = (equals + 109) % 128;
        return l5;
    }

    private final void getMediationNetwork(AFh1aSDK aFh1aSDK) {
        int i5;
        long currentTimeMillis;
        int i6 = equals + 93;
        copydefault = i6 % 128;
        if (i6 % 2 == 0) {
            i5 = aFh1aSDK.getCurrencyIso4217Code;
            currentTimeMillis = System.currentTimeMillis() ^ TimeUnit.DAYS.toMillis(aFh1aSDK.getRevenue);
        } else {
            i5 = aFh1aSDK.getCurrencyIso4217Code;
            currentTimeMillis = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(aFh1aSDK.getRevenue);
        }
        AFc1oSDK component3 = component3();
        component3.getRevenue("af_send_exc_to_server_window", currentTimeMillis);
        component3.getRevenue("af_send_exc_min", i5);
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getRevenue() {
        int i5 = equals + 41;
        copydefault = i5 % 128;
        if (i5 % 2 == 0) {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.s
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1ySDK.getRevenue(AFd1ySDK.this);
                }
            });
            int i6 = 23 / 0;
        } else {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.s
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1ySDK.getRevenue(AFd1ySDK.this);
                }
            });
        }
        equals = (copydefault + 121) % 128;
    }

    private final void AFAdRevenueData(String str, String str2) {
        getRevenue(new Object[]{this, str, str2}, -1047452469, 1047452473, System.identityHashCode(this));
    }

    private final boolean getRevenue(AFh1aSDK aFh1aSDK) {
        new AFd1sSDK();
        String str = this.component1;
        String str2 = aFh1aSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean currencyIso4217Code = AFd1sSDK.getCurrencyIso4217Code(str, str2);
        int i5 = equals + 23;
        copydefault = i5 % 128;
        if (i5 % 2 != 0) {
            return currencyIso4217Code;
        }
        throw null;
    }

    private static Map<String, Object> getRevenue(Map<String, ? extends Object> map, List<AFc1cSDK> list) {
        return (Map) getRevenue(new Object[]{map, list}, -1519321264, 1519321264, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getRevenue(@NotNull Throwable th, @NotNull String str) {
        getRevenue(new Object[]{this, th, str}, 1146782962, -1146782959, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMediationNetwork(AFd1xSDK.AFa1ySDK aFa1ySDK) {
        getRevenue(new Object[]{this, aFa1ySDK}, -704073125, 704073126, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        equals = (copydefault + 41) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        aFd1ySDK.component2().getRevenue(bytes, kotlin.collections.F.f(s7.u.a("Authorization", AFj1bSDK.getRevenue(str, str2))), 2000);
        int i5 = copydefault + 37;
        equals = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }
}
