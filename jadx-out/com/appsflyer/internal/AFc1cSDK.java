package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1cSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFc1cSDK.AFa1vSDK AFa1vSDK = new com.appsflyer.internal.AFc1cSDK.AFa1vSDK(null);

    @org.jetbrains.annotations.NotNull
    public java.lang.String AFAdRevenueData;
    int getCurrencyIso4217Code;

    @org.jetbrains.annotations.NotNull
    public java.lang.String getMediationNetwork;

    @org.jetbrains.annotations.NotNull
    final java.lang.String getRevenue;

    @kotlin.Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        private static boolean AFAdRevenueData(java.lang.Integer num, java.lang.String... strArr) {
            boolean z9 = num == null;
            int length = strArr.length;
            for (int i9 = 0; i9 < 3; i9++) {
                java.lang.String str = strArr[i9];
                z9 = z9 || str == null || str.length() == 0;
            }
            return z9;
        }

        public static com.appsflyer.internal.AFc1cSDK getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
            java.util.List<java.lang.String> split$default = kotlin.text.StringsKt.split$default(str, new java.lang.String[]{"\n"}, false, 0, 6, null);
            if (split$default.size() != 4) {
                return null;
            }
            java.lang.String str2 = null;
            java.lang.String str3 = null;
            java.lang.String str4 = null;
            java.lang.Integer num = null;
            for (java.lang.String str5 : split$default) {
                if (kotlin.text.StringsKt.J(str5, "label=", false, 2, null)) {
                    str2 = getCurrencyIso4217Code(str5, "label=");
                } else if (kotlin.text.StringsKt.J(str5, "hashName=", false, 2, null)) {
                    str3 = getCurrencyIso4217Code(str5, "hashName=");
                } else if (!kotlin.text.StringsKt.J(str5, "stackTrace=", false, 2, null)) {
                    if (!kotlin.text.StringsKt.J(str5, "c=", false, 2, null)) {
                        break;
                    }
                    java.lang.String substring = str5.substring(2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "");
                    num = java.lang.Integer.valueOf(java.lang.Integer.parseInt(kotlin.text.StringsKt.M0(substring).toString()));
                } else {
                    str4 = getCurrencyIso4217Code(str5, "stackTrace=");
                }
            }
            if (AFAdRevenueData(num, str2, str3, str4)) {
                return null;
            }
            kotlin.jvm.internal.Intrinsics.c(str2);
            kotlin.jvm.internal.Intrinsics.c(str3);
            kotlin.jvm.internal.Intrinsics.c(str4);
            kotlin.jvm.internal.Intrinsics.c(num);
            return new com.appsflyer.internal.AFc1cSDK(str2, str3, str4, num.intValue());
        }

        public /* synthetic */ AFa1vSDK(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static java.lang.String getCurrencyIso4217Code(java.lang.String str, java.lang.String str2) {
            java.lang.String substring = str.substring(str2.length());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "");
            java.lang.String obj = kotlin.text.StringsKt.M0(substring).toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "");
            java.nio.charset.Charset charset = kotlin.text.Charsets.UTF_8;
            byte[] bytes = obj.getBytes(charset);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "");
            byte[] decode = android.util.Base64.decode(bytes, 2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(decode, "");
            return new java.lang.String(decode, charset);
        }
    }

    public AFc1cSDK(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "");
        this.getMediationNetwork = str;
        this.getRevenue = str2;
        this.AFAdRevenueData = str3;
        this.getCurrencyIso4217Code = i9;
    }

    @org.jetbrains.annotations.NotNull
    public final org.json.JSONObject AFAdRevenueData() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("label", this.getMediationNetwork);
        jSONObject.put("hash_name", this.getRevenue);
        jSONObject.put("st", this.AFAdRevenueData);
        jSONObject.put("c", java.lang.String.valueOf(this.getCurrencyIso4217Code));
        return jSONObject;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFc1cSDK)) {
            return false;
        }
        com.appsflyer.internal.AFc1cSDK aFc1cSDK = (com.appsflyer.internal.AFc1cSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, aFc1cSDK.getMediationNetwork) && kotlin.jvm.internal.Intrinsics.a(this.getRevenue, aFc1cSDK.getRevenue) && kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFc1cSDK.AFAdRevenueData) && this.getCurrencyIso4217Code == aFc1cSDK.getCurrencyIso4217Code;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMediationNetwork() {
        java.lang.String str = this.getMediationNetwork;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        java.nio.charset.Charset charset = kotlin.text.Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "");
        java.lang.String encodeToString = android.util.Base64.encodeToString(bytes, 2);
        java.lang.String str2 = this.getRevenue;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        byte[] bytes2 = str2.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "");
        java.lang.String encodeToString2 = android.util.Base64.encodeToString(bytes2, 2);
        java.lang.String str3 = this.AFAdRevenueData;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "");
        byte[] bytes3 = str3.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes3, "");
        return "label=" + encodeToString + "\nhashName=" + encodeToString2 + "\nstackTrace=" + android.util.Base64.encodeToString(bytes3, 2) + "\nc=" + this.getCurrencyIso4217Code;
    }

    public final int hashCode() {
        return (((((this.getMediationNetwork.hashCode() * 31) + this.getRevenue.hashCode()) * 31) + this.AFAdRevenueData.hashCode()) * 31) + this.getCurrencyIso4217Code;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "ExceptionInfo(label=" + this.getMediationNetwork + ", hashName=" + this.getRevenue + ", stackTrace=" + this.AFAdRevenueData + ", counter=" + this.getCurrencyIso4217Code + ")";
    }

    public /* synthetic */ AFc1cSDK(java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? 1 : i9);
    }
}
