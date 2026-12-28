package com.appsflyer;

import G7.n;
import com.appsflyer.internal.AFc1jSDK;
import com.appsflyer.internal.AFg1cSDK;
import com.appsflyer.internal.AFh1ySDK;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s7.j;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFLogger extends AFh1ySDK {

    @NotNull
    public static final AFLogger INSTANCE = new AFLogger();

    @NotNull
    private static final s7.i getMediationNetwork = j.a(AnonymousClass6.getRevenue);

    @NotNull
    private static final s7.i getCurrencyIso4217Code = j.a(AnonymousClass1.getRevenue);

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$1, reason: invalid class name */
    static final class AnonymousClass1 extends n implements Function0<ExecutorService> {
        public static final AnonymousClass1 getRevenue = new AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        @NotNull
        /* renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return AFc1jSDK.getCurrencyIso4217Code();
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$2, reason: invalid class name */
    static final class AnonymousClass2 extends n implements Function1<AFh1ySDK, Unit> {
        private /* synthetic */ String $getCurrencyIso4217Code;
        private /* synthetic */ boolean $getMonetizationNetwork;
        private /* synthetic */ AFg1cSDK $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AFg1cSDK aFg1cSDK, String str, boolean z5) {
            super(1);
            this.$getRevenue = aFg1cSDK;
            this.$getCurrencyIso4217Code = str;
            this.$getMonetizationNetwork = z5;
        }

        public final void getMonetizationNetwork(@NotNull AFh1ySDK aFh1ySDK) {
            Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.d(this.$getRevenue, this.$getCurrencyIso4217Code, this.$getMonetizationNetwork);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            getMonetizationNetwork((AFh1ySDK) obj);
            return Unit.a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$3, reason: invalid class name */
    static final class AnonymousClass3 extends n implements Function1<AFh1ySDK, Unit> {
        private /* synthetic */ AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ boolean $areAllFieldsValid;
        private /* synthetic */ boolean $component1;
        private /* synthetic */ Throwable $getCurrencyIso4217Code;
        private /* synthetic */ boolean $getMediationNetwork;
        private /* synthetic */ String $getMonetizationNetwork;
        private /* synthetic */ boolean $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(AFg1cSDK aFg1cSDK, String str, Throwable th, boolean z5, boolean z6, boolean z7, boolean z8) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getMonetizationNetwork = str;
            this.$getCurrencyIso4217Code = th;
            this.$getMediationNetwork = z5;
            this.$getRevenue = z6;
            this.$areAllFieldsValid = z7;
            this.$component1 = z8;
        }

        public final void getCurrencyIso4217Code(@NotNull AFh1ySDK aFh1ySDK) {
            Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.e(this.$AFAdRevenueData, this.$getMonetizationNetwork, this.$getCurrencyIso4217Code, this.$getMediationNetwork, this.$getRevenue, this.$areAllFieldsValid, this.$component1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            getCurrencyIso4217Code((AFh1ySDK) obj);
            return Unit.a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$4, reason: invalid class name */
    static final class AnonymousClass4 extends n implements Function1<AFh1ySDK, Unit> {
        private /* synthetic */ AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ boolean $getMonetizationNetwork;
        private /* synthetic */ String $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(AFg1cSDK aFg1cSDK, String str, boolean z5) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getRevenue = str;
            this.$getMonetizationNetwork = z5;
        }

        public final void AFAdRevenueData(@NotNull AFh1ySDK aFh1ySDK) {
            Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.i(this.$AFAdRevenueData, this.$getRevenue, this.$getMonetizationNetwork);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            AFAdRevenueData((AFh1ySDK) obj);
            return Unit.a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$5, reason: invalid class name */
    static final class AnonymousClass5 extends n implements Function1<AFh1ySDK, Unit> {
        private /* synthetic */ AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ String $getMediationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(AFg1cSDK aFg1cSDK, String str) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getMediationNetwork = str;
        }

        public final void getMediationNetwork(@NotNull AFh1ySDK aFh1ySDK) {
            Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.force(this.$AFAdRevenueData, this.$getMediationNetwork);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            getMediationNetwork((AFh1ySDK) obj);
            return Unit.a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$6, reason: invalid class name */
    static final class AnonymousClass6 extends n implements Function0<Set<AFh1ySDK>> {
        public static final AnonymousClass6 getRevenue = new AnonymousClass6();

        AnonymousClass6() {
            super(0);
        }

        @NotNull
        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final Set<AFh1ySDK> invoke() {
            return new LinkedHashSet();
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$7, reason: invalid class name */
    static final class AnonymousClass7 extends n implements Function1<AFh1ySDK, Unit> {
        private /* synthetic */ AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ String $getCurrencyIso4217Code;
        private /* synthetic */ boolean $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(AFg1cSDK aFg1cSDK, String str, boolean z5) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getCurrencyIso4217Code = str;
            this.$getRevenue = z5;
        }

        public final void AFAdRevenueData(@NotNull AFh1ySDK aFh1ySDK) {
            Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.v(this.$AFAdRevenueData, this.$getCurrencyIso4217Code, this.$getRevenue);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            AFAdRevenueData((AFh1ySDK) obj);
            return Unit.a;
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.AFLogger$9, reason: invalid class name */
    static final class AnonymousClass9 extends n implements Function1<AFh1ySDK, Unit> {
        private /* synthetic */ String $getMediationNetwork;
        private /* synthetic */ AFg1cSDK $getMonetizationNetwork;
        private /* synthetic */ boolean $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(AFg1cSDK aFg1cSDK, String str, boolean z5) {
            super(1);
            this.$getMonetizationNetwork = aFg1cSDK;
            this.$getMediationNetwork = str;
            this.$getRevenue = z5;
        }

        public final void getMonetizationNetwork(@NotNull AFh1ySDK aFh1ySDK) {
            Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.w(this.$getMonetizationNetwork, this.$getMediationNetwork, this.$getRevenue);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            getMonetizationNetwork((AFh1ySDK) obj);
            return Unit.a;
        }
    }

    @Metadata
    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private final int level;

        LogLevel(int i5) {
            this.level = i5;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    private AFLogger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFh1ySDK[] aFh1ySDKArr) {
        Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        ((Set) getMediationNetwork.getValue()).removeAll(kotlin.collections.j.U(aFh1ySDKArr));
    }

    public static final void afDebugLog(@NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.d(AFg1cSDK.OTHER, str, z5);
    }

    public static final void afErrorLog(@NotNull String str, @NotNull Throwable th, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        AFh1ySDK.e$default(INSTANCE, AFg1cSDK.OTHER, str, th, z5, z6, z7, false, 64, null);
    }

    public static final void afErrorLogForExcManagerOnly(String str, Throwable th) {
        AFLogger aFLogger = INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.OTHER;
        if (str == null || StringsKt.b0(str)) {
            str = "null";
        }
        String str2 = str;
        if (th == null) {
            th = new NullPointerException("Invoked with null Throwable");
        }
        AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, false, true, false, 64, null);
    }

    public static final void afInfoLog(@NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.i(AFg1cSDK.OTHER, str, z5);
    }

    public static final void afLogForce(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.force(AFg1cSDK.OTHER, str);
    }

    public static final void afRDLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.v(AFg1cSDK.OTHER, str, true);
    }

    public static final void afVerboseLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.v(AFg1cSDK.OTHER, str, false);
    }

    public static final void afWarnLog(@NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.w(AFg1cSDK.OTHER, str, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        Iterator it = ((Set) getMediationNetwork.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke((AFh1ySDK) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(AFh1ySDK[] aFh1ySDKArr) {
        Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        CollectionsKt.A((Set) getMediationNetwork.getValue(), aFh1ySDKArr);
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void d(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new g(new AnonymousClass2(aFg1cSDK, str, z5)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void e(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, @NotNull Throwable th, boolean z5, boolean z6, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new g(new AnonymousClass3(aFg1cSDK, str, th, z5, z6, z7, z8)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void force(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new g(new AnonymousClass5(aFg1cSDK, str)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void i(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new g(new AnonymousClass4(aFg1cSDK, str, z5)));
    }

    public final void registerClient(@NotNull final AFh1ySDK... aFh1ySDKArr) {
        Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new Runnable() { // from class: com.appsflyer.i
            @Override // java.lang.Runnable
            public final void run() {
                AFLogger.getMonetizationNetwork(aFh1ySDKArr);
            }
        });
    }

    public final void unregisterClient(@NotNull final AFh1ySDK... aFh1ySDKArr) {
        Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new Runnable() { // from class: com.appsflyer.h
            @Override // java.lang.Runnable
            public final void run() {
                AFLogger.AFAdRevenueData(aFh1ySDKArr);
            }
        });
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void v(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new g(new AnonymousClass7(aFg1cSDK, str, z5)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void w(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z5) {
        Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getCurrencyIso4217Code.getValue()).execute(new g(new AnonymousClass9(aFg1cSDK, str, z5)));
    }

    public static final void afDebugLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.d(AFg1cSDK.OTHER, str, true);
    }

    public static final void afInfoLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.i(AFg1cSDK.OTHER, str, true);
    }

    public static final void afWarnLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        AFh1ySDK.w$default(INSTANCE, AFg1cSDK.OTHER, str, false, 4, null);
    }

    public static final void afErrorLog(String str, Throwable th) {
        AFLogger aFLogger = INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.OTHER;
        if (str == null || StringsKt.b0(str)) {
            str = "null";
        }
        String str2 = str;
        if (th == null) {
            th = new NullPointerException("Invoked with null Throwable");
        }
        AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, false, false, false, 120, null);
    }

    public static final void afErrorLogForExcManagerOnly(String str, Throwable th, boolean z5) {
        AFLogger aFLogger = INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.OTHER;
        if (str == null || StringsKt.b0(str)) {
            str = "null";
        }
        String str2 = str;
        if (th == null) {
            th = new NullPointerException("Invoked with null Throwable");
        }
        AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, false, !z5, false, 64, null);
    }

    public static final void afErrorLog(String str, Throwable th, boolean z5) {
        AFLogger aFLogger = INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.OTHER;
        if (str == null || StringsKt.b0(str)) {
            str = "null";
        }
        String str2 = str;
        if (th == null) {
            th = new NullPointerException("Invoked with null Throwable");
        }
        AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, z5, false, false, 104, null);
    }

    public static final void afErrorLog(String str, Throwable th, boolean z5, boolean z6) {
        AFLogger aFLogger = INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.OTHER;
        if (str == null || StringsKt.b0(str)) {
            str = "null";
        }
        String str2 = str;
        if (th == null) {
            th = new NullPointerException("Invoked with null Throwable");
        }
        AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, z5, z6, false, 72, null);
    }
}
