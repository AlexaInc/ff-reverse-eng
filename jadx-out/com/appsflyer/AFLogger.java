package com.appsflyer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFLogger extends com.appsflyer.internal.AFh1ySDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.AFLogger INSTANCE = new com.appsflyer.AFLogger();

    @org.jetbrains.annotations.NotNull
    private static final s7.InterfaceC3236i getMediationNetwork = s7.AbstractC3237j.a(com.appsflyer.AFLogger.AnonymousClass6.getRevenue);

    @org.jetbrains.annotations.NotNull
    private static final s7.InterfaceC3236i getCurrencyIso4217Code = s7.AbstractC3237j.a(com.appsflyer.AFLogger.AnonymousClass1.getRevenue);

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements kotlin.jvm.functions.Function0<java.util.concurrent.ExecutorService> {
        public static final com.appsflyer.AFLogger.AnonymousClass1 getRevenue = new com.appsflyer.AFLogger.AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /* renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final java.util.concurrent.ExecutorService invoke() {
            return com.appsflyer.internal.AFc1jSDK.getCurrencyIso4217Code();
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$2, reason: invalid class name */
    static final class AnonymousClass2 extends G7.n implements kotlin.jvm.functions.Function1<com.appsflyer.internal.AFh1ySDK, kotlin.Unit> {
        private /* synthetic */ java.lang.String $getCurrencyIso4217Code;
        private /* synthetic */ boolean $getMonetizationNetwork;
        private /* synthetic */ com.appsflyer.internal.AFg1cSDK $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9) {
            super(1);
            this.$getRevenue = aFg1cSDK;
            this.$getCurrencyIso4217Code = str;
            this.$getMonetizationNetwork = z9;
        }

        public final void getMonetizationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1ySDK aFh1ySDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.d(this.$getRevenue, this.$getCurrencyIso4217Code, this.$getMonetizationNetwork);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            getMonetizationNetwork((com.appsflyer.internal.AFh1ySDK) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$3, reason: invalid class name */
    static final class AnonymousClass3 extends G7.n implements kotlin.jvm.functions.Function1<com.appsflyer.internal.AFh1ySDK, kotlin.Unit> {
        private /* synthetic */ com.appsflyer.internal.AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ boolean $areAllFieldsValid;
        private /* synthetic */ boolean $component1;
        private /* synthetic */ java.lang.Throwable $getCurrencyIso4217Code;
        private /* synthetic */ boolean $getMediationNetwork;
        private /* synthetic */ java.lang.String $getMonetizationNetwork;
        private /* synthetic */ boolean $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, java.lang.Throwable th, boolean z9, boolean z10, boolean z11, boolean z12) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getMonetizationNetwork = str;
            this.$getCurrencyIso4217Code = th;
            this.$getMediationNetwork = z9;
            this.$getRevenue = z10;
            this.$areAllFieldsValid = z11;
            this.$component1 = z12;
        }

        public final void getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1ySDK aFh1ySDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.e(this.$AFAdRevenueData, this.$getMonetizationNetwork, this.$getCurrencyIso4217Code, this.$getMediationNetwork, this.$getRevenue, this.$areAllFieldsValid, this.$component1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            getCurrencyIso4217Code((com.appsflyer.internal.AFh1ySDK) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$4, reason: invalid class name */
    static final class AnonymousClass4 extends G7.n implements kotlin.jvm.functions.Function1<com.appsflyer.internal.AFh1ySDK, kotlin.Unit> {
        private /* synthetic */ com.appsflyer.internal.AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ boolean $getMonetizationNetwork;
        private /* synthetic */ java.lang.String $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getRevenue = str;
            this.$getMonetizationNetwork = z9;
        }

        public final void AFAdRevenueData(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1ySDK aFh1ySDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.i(this.$AFAdRevenueData, this.$getRevenue, this.$getMonetizationNetwork);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            AFAdRevenueData((com.appsflyer.internal.AFh1ySDK) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$5, reason: invalid class name */
    static final class AnonymousClass5 extends G7.n implements kotlin.jvm.functions.Function1<com.appsflyer.internal.AFh1ySDK, kotlin.Unit> {
        private /* synthetic */ com.appsflyer.internal.AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ java.lang.String $getMediationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getMediationNetwork = str;
        }

        public final void getMediationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1ySDK aFh1ySDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.force(this.$AFAdRevenueData, this.$getMediationNetwork);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            getMediationNetwork((com.appsflyer.internal.AFh1ySDK) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$6, reason: invalid class name */
    static final class AnonymousClass6 extends G7.n implements kotlin.jvm.functions.Function0<java.util.Set<com.appsflyer.internal.AFh1ySDK>> {
        public static final com.appsflyer.AFLogger.AnonymousClass6 getRevenue = new com.appsflyer.AFLogger.AnonymousClass6();

        AnonymousClass6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final java.util.Set<com.appsflyer.internal.AFh1ySDK> invoke() {
            return new java.util.LinkedHashSet();
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$7, reason: invalid class name */
    static final class AnonymousClass7 extends G7.n implements kotlin.jvm.functions.Function1<com.appsflyer.internal.AFh1ySDK, kotlin.Unit> {
        private /* synthetic */ com.appsflyer.internal.AFg1cSDK $AFAdRevenueData;
        private /* synthetic */ java.lang.String $getCurrencyIso4217Code;
        private /* synthetic */ boolean $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9) {
            super(1);
            this.$AFAdRevenueData = aFg1cSDK;
            this.$getCurrencyIso4217Code = str;
            this.$getRevenue = z9;
        }

        public final void AFAdRevenueData(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1ySDK aFh1ySDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.v(this.$AFAdRevenueData, this.$getCurrencyIso4217Code, this.$getRevenue);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            AFAdRevenueData((com.appsflyer.internal.AFh1ySDK) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    /* renamed from: com.appsflyer.AFLogger$9, reason: invalid class name */
    static final class AnonymousClass9 extends G7.n implements kotlin.jvm.functions.Function1<com.appsflyer.internal.AFh1ySDK, kotlin.Unit> {
        private /* synthetic */ java.lang.String $getMediationNetwork;
        private /* synthetic */ com.appsflyer.internal.AFg1cSDK $getMonetizationNetwork;
        private /* synthetic */ boolean $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9) {
            super(1);
            this.$getMonetizationNetwork = aFg1cSDK;
            this.$getMediationNetwork = str;
            this.$getRevenue = z9;
        }

        public final void getMonetizationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1ySDK aFh1ySDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDK, "");
            aFh1ySDK.w(this.$getMonetizationNetwork, this.$getMediationNetwork, this.$getRevenue);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            getMonetizationNetwork((com.appsflyer.internal.AFh1ySDK) obj);
            return kotlin.Unit.f27331a;
        }
    }

    @kotlin.Metadata
    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private final int level;

        LogLevel(int i9) {
            this.level = i9;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    private AFLogger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(com.appsflyer.internal.AFh1ySDK[] aFh1ySDKArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        ((java.util.Set) getMediationNetwork.getValue()).removeAll(kotlin.collections.AbstractC2701j.U(aFh1ySDKArr));
    }

    public static final void afDebugLog(@org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.d(com.appsflyer.internal.AFg1cSDK.OTHER, str, z9);
    }

    public static final void afErrorLog(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10, boolean z11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        com.appsflyer.internal.AFh1ySDK.e$default(INSTANCE, com.appsflyer.internal.AFg1cSDK.OTHER, str, th, z9, z10, z11, false, 64, null);
    }

    public static final void afErrorLogForExcManagerOnly(java.lang.String str, java.lang.Throwable th) {
        com.appsflyer.AFLogger aFLogger = INSTANCE;
        com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.OTHER;
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            str = "null";
        }
        java.lang.String str2 = str;
        if (th == null) {
            th = new java.lang.NullPointerException("Invoked with null Throwable");
        }
        com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, false, true, false, 64, null);
    }

    public static final void afInfoLog(@org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.i(com.appsflyer.internal.AFg1cSDK.OTHER, str, z9);
    }

    public static final void afLogForce(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.force(com.appsflyer.internal.AFg1cSDK.OTHER, str);
    }

    public static final void afRDLog(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.v(com.appsflyer.internal.AFg1cSDK.OTHER, str, true);
    }

    public static final void afVerboseLog(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.v(com.appsflyer.internal.AFg1cSDK.OTHER, str, false);
    }

    public static final void afWarnLog(@org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.w(com.appsflyer.internal.AFg1cSDK.OTHER, str, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "");
        java.util.Iterator it = ((java.util.Set) getMediationNetwork.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke((com.appsflyer.internal.AFh1ySDK) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(com.appsflyer.internal.AFh1ySDK[] aFh1ySDKArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        kotlin.collections.CollectionsKt.A((java.util.Set) getMediationNetwork.getValue(), aFh1ySDKArr);
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void d(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new com.appsflyer.g(new com.appsflyer.AFLogger.AnonymousClass2(aFg1cSDK, str, z9)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new com.appsflyer.g(new com.appsflyer.AFLogger.AnonymousClass3(aFg1cSDK, str, th, z9, z10, z11, z12)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void force(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new com.appsflyer.g(new com.appsflyer.AFLogger.AnonymousClass5(aFg1cSDK, str)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void i(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new com.appsflyer.g(new com.appsflyer.AFLogger.AnonymousClass4(aFg1cSDK, str, z9)));
    }

    public final void registerClient(@org.jetbrains.annotations.NotNull final com.appsflyer.internal.AFh1ySDK... aFh1ySDKArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new java.lang.Runnable() { // from class: com.appsflyer.i
            @Override // java.lang.Runnable
            public final void run() {
                com.appsflyer.AFLogger.getMonetizationNetwork(aFh1ySDKArr);
            }
        });
    }

    public final void unregisterClient(@org.jetbrains.annotations.NotNull final com.appsflyer.internal.AFh1ySDK... aFh1ySDKArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1ySDKArr, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new java.lang.Runnable() { // from class: com.appsflyer.h
            @Override // java.lang.Runnable
            public final void run() {
                com.appsflyer.AFLogger.AFAdRevenueData(aFh1ySDKArr);
            }
        });
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void v(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new com.appsflyer.g(new com.appsflyer.AFLogger.AnonymousClass7(aFg1cSDK, str, z9)));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void w(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        ((java.util.concurrent.ExecutorService) getCurrencyIso4217Code.getValue()).execute(new com.appsflyer.g(new com.appsflyer.AFLogger.AnonymousClass9(aFg1cSDK, str, z9)));
    }

    public static final void afDebugLog(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.d(com.appsflyer.internal.AFg1cSDK.OTHER, str, true);
    }

    public static final void afInfoLog(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        INSTANCE.i(com.appsflyer.internal.AFg1cSDK.OTHER, str, true);
    }

    public static final void afWarnLog(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        com.appsflyer.internal.AFh1ySDK.w$default(INSTANCE, com.appsflyer.internal.AFg1cSDK.OTHER, str, false, 4, null);
    }

    public static final void afErrorLog(java.lang.String str, java.lang.Throwable th) {
        com.appsflyer.AFLogger aFLogger = INSTANCE;
        com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.OTHER;
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            str = "null";
        }
        java.lang.String str2 = str;
        if (th == null) {
            th = new java.lang.NullPointerException("Invoked with null Throwable");
        }
        com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, false, false, false, 120, null);
    }

    public static final void afErrorLogForExcManagerOnly(java.lang.String str, java.lang.Throwable th, boolean z9) {
        com.appsflyer.AFLogger aFLogger = INSTANCE;
        com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.OTHER;
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            str = "null";
        }
        java.lang.String str2 = str;
        if (th == null) {
            th = new java.lang.NullPointerException("Invoked with null Throwable");
        }
        com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, false, !z9, false, 64, null);
    }

    public static final void afErrorLog(java.lang.String str, java.lang.Throwable th, boolean z9) {
        com.appsflyer.AFLogger aFLogger = INSTANCE;
        com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.OTHER;
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            str = "null";
        }
        java.lang.String str2 = str;
        if (th == null) {
            th = new java.lang.NullPointerException("Invoked with null Throwable");
        }
        com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, z9, false, false, 104, null);
    }

    public static final void afErrorLog(java.lang.String str, java.lang.Throwable th, boolean z9, boolean z10) {
        com.appsflyer.AFLogger aFLogger = INSTANCE;
        com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.OTHER;
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            str = "null";
        }
        java.lang.String str2 = str;
        if (th == null) {
            th = new java.lang.NullPointerException("Invoked with null Throwable");
        }
        com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, str2, th, false, z9, z10, false, 72, null);
    }
}
