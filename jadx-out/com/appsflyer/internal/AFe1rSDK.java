package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFe1rSDK {

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMediationNetwork;

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFe1rSDK.AFa1vSDK AFa1vSDK = new com.appsflyer.internal.AFe1rSDK.AFa1vSDK(null);

    @org.jetbrains.annotations.NotNull
    private static final java.util.List<java.lang.String> AFAdRevenueData = kotlin.collections.CollectionsKt.n(com.appsflyer.AFInAppEventType.ACHIEVEMENT_UNLOCKED, com.appsflyer.AFInAppEventType.AD_CLICK, com.appsflyer.AFInAppEventType.AD_VIEW, com.appsflyer.AFInAppEventType.ADD_PAYMENT_INFO, com.appsflyer.AFInAppEventType.ADD_TO_CART, com.appsflyer.AFInAppEventType.ADD_TO_WISH_LIST, com.appsflyer.AFInAppEventType.COMPLETE_REGISTRATION, com.appsflyer.AFInAppEventType.CONTENT_VIEW, com.appsflyer.AFInAppEventType.INITIATED_CHECKOUT, com.appsflyer.AFInAppEventType.INVITE, com.appsflyer.AFInAppEventType.LEVEL_ACHIEVED, com.appsflyer.AFInAppEventType.LIST_VIEW, com.appsflyer.AFInAppEventType.LOGIN, com.appsflyer.AFInAppEventType.OPENED_FROM_PUSH_NOTIFICATION, com.appsflyer.AFInAppEventType.PURCHASE, com.appsflyer.AFInAppEventType.RATE, com.appsflyer.AFInAppEventType.RE_ENGAGE, com.appsflyer.AFInAppEventType.SEARCH, com.appsflyer.AFInAppEventType.SHARE, com.appsflyer.AFInAppEventType.SPENT_CREDIT, com.appsflyer.AFInAppEventType.START_TRIAL, com.appsflyer.AFInAppEventType.SUBSCRIBE, com.appsflyer.AFInAppEventType.TRAVEL_BOOKING, com.appsflyer.AFInAppEventType.TUTORIAL_COMPLETION, com.appsflyer.AFInAppEventType.UPDATE);

    @kotlin.Metadata
    public static final class AFa1tSDK extends com.appsflyer.internal.AFe1rSDK {

        @org.jetbrains.annotations.NotNull
        public static final com.appsflyer.internal.AFe1rSDK.AFa1tSDK INSTANCE = new com.appsflyer.internal.AFe1rSDK.AFa1tSDK();

        private AFa1tSDK() {
            super("af_sandbox_revenue");
        }
    }

    @kotlin.Metadata
    public static final class AFa1uSDK extends com.appsflyer.internal.AFe1rSDK {

        @org.jetbrains.annotations.NotNull
        public static final com.appsflyer.internal.AFe1rSDK.AFa1uSDK INSTANCE = new com.appsflyer.internal.AFe1rSDK.AFa1uSDK();

        private AFa1uSDK() {
            super("install");
        }
    }

    @kotlin.Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public static com.appsflyer.internal.AFe1rSDK getMonetizationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1jSDK aFh1jSDK) {
            java.lang.String obj;
            java.lang.Object obj2;
            java.lang.String obj3;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1jSDK, "");
            if (aFh1jSDK.getCurrencyIso4217Code() == com.appsflyer.internal.AFe1mSDK.CONVERSION) {
                return com.appsflyer.internal.AFe1rSDK.AFa1uSDK.INSTANCE;
            }
            java.lang.Integer num = null;
            if (aFh1jSDK.getCurrencyIso4217Code() != com.appsflyer.internal.AFe1mSDK.INAPP || !com.appsflyer.internal.AFe1rSDK.AFAdRevenueData.contains(aFh1jSDK.component4)) {
                return null;
            }
            java.util.Map<java.lang.String, java.lang.Object> map = aFh1jSDK.AFAdRevenueData;
            java.lang.Float p9 = (map == null || (obj2 = map.get(com.appsflyer.AFInAppEventParameterName.REVENUE)) == null || (obj3 = obj2.toString()) == null) ? null : kotlin.text.StringsKt.p(obj3);
            java.lang.Object obj4 = aFh1jSDK.getCurrencyIso4217Code.get("iaecounter");
            if (obj4 != null && (obj = obj4.toString()) != null) {
                num = kotlin.text.StringsKt.toIntOrNull(obj);
            }
            java.lang.String str = aFh1jSDK.component4;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "");
            return new com.appsflyer.internal.AFe1rSDK.AFa1ySDK(str, p9, num);
        }

        public /* synthetic */ AFa1vSDK(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class AFa1ySDK extends com.appsflyer.internal.AFe1rSDK {
        public final java.lang.Float getCurrencyIso4217Code;

        @org.jetbrains.annotations.NotNull
        private final java.lang.String getMonetizationNetwork;
        public final java.lang.Integer getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AFa1ySDK(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.Float f9, java.lang.Integer num) {
            super(str);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
            this.getMonetizationNetwork = str;
            this.getCurrencyIso4217Code = f9;
            this.getRevenue = num;
        }

        public final boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.appsflyer.internal.AFe1rSDK.AFa1ySDK)) {
                return false;
            }
            com.appsflyer.internal.AFe1rSDK.AFa1ySDK aFa1ySDK = (com.appsflyer.internal.AFe1rSDK.AFa1ySDK) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.getMonetizationNetwork, aFa1ySDK.getMonetizationNetwork) && kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, aFa1ySDK.getCurrencyIso4217Code) && kotlin.jvm.internal.Intrinsics.a(this.getRevenue, aFa1ySDK.getRevenue);
        }

        public final int hashCode() {
            int hashCode = this.getMonetizationNetwork.hashCode() * 31;
            java.lang.Float f9 = this.getCurrencyIso4217Code;
            int hashCode2 = (hashCode + (f9 == null ? 0 : f9.hashCode())) * 31;
            java.lang.Integer num = this.getRevenue;
            return hashCode2 + (num != null ? num.hashCode() : 0);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String toString() {
            return "PredefinedInAppEvent(name=" + this.getMonetizationNetwork + ", eventRevenue=" + this.getCurrencyIso4217Code + ", eventCounter=" + this.getRevenue + ")";
        }
    }

    public AFe1rSDK(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.getMediationNetwork = str;
    }
}
