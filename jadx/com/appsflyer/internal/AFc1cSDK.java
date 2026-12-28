package com.appsflyer.internal;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFc1cSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = new AFa1vSDK(null);

    @NotNull
    public String AFAdRevenueData;
    int getCurrencyIso4217Code;

    @NotNull
    public String getMediationNetwork;

    @NotNull
    final String getRevenue;

    @Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        private static boolean AFAdRevenueData(Integer num, String... strArr) {
            boolean z5 = num == null;
            int length = strArr.length;
            for (int i5 = 0; i5 < 3; i5++) {
                String str = strArr[i5];
                z5 = z5 || str == null || str.length() == 0;
            }
            return z5;
        }

        public static AFc1cSDK getCurrencyIso4217Code(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "");
            List<String> split$default = StringsKt.split$default(str, new String[]{"\n"}, false, 0, 6, (Object) null);
            if (split$default.size() != 4) {
                return null;
            }
            String str2 = null;
            String str3 = null;
            String str4 = null;
            Integer num = null;
            for (String str5 : split$default) {
                if (StringsKt.J(str5, "label=", false, 2, (Object) null)) {
                    str2 = getCurrencyIso4217Code(str5, "label=");
                } else if (StringsKt.J(str5, "hashName=", false, 2, (Object) null)) {
                    str3 = getCurrencyIso4217Code(str5, "hashName=");
                } else if (!StringsKt.J(str5, "stackTrace=", false, 2, (Object) null)) {
                    if (!StringsKt.J(str5, "c=", false, 2, (Object) null)) {
                        break;
                    }
                    String substring = str5.substring(2);
                    Intrinsics.checkNotNullExpressionValue(substring, "");
                    num = Integer.valueOf(Integer.parseInt(StringsKt.M0(substring).toString()));
                } else {
                    str4 = getCurrencyIso4217Code(str5, "stackTrace=");
                }
            }
            if (AFAdRevenueData(num, str2, str3, str4)) {
                return null;
            }
            Intrinsics.c(str2);
            Intrinsics.c(str3);
            Intrinsics.c(str4);
            Intrinsics.c(num);
            return new AFc1cSDK(str2, str3, str4, num.intValue());
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static String getCurrencyIso4217Code(String str, String str2) {
            String substring = str.substring(str2.length());
            Intrinsics.checkNotNullExpressionValue(substring, "");
            String obj = StringsKt.M0(substring).toString();
            Intrinsics.checkNotNullParameter(obj, "");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = obj.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            Intrinsics.checkNotNullParameter(bytes, "");
            byte[] decode = Base64.decode(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(decode, "");
            return new String(decode, charset);
        }
    }

    public AFc1cSDK(@NotNull String str, @NotNull String str2, @NotNull String str3, int i5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.getMediationNetwork = str;
        this.getRevenue = str2;
        this.AFAdRevenueData = str3;
        this.getCurrencyIso4217Code = i5;
    }

    @NotNull
    public final JSONObject AFAdRevenueData() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("label", this.getMediationNetwork);
        jSONObject.put("hash_name", this.getRevenue);
        jSONObject.put("st", this.AFAdRevenueData);
        jSONObject.put("c", String.valueOf(this.getCurrencyIso4217Code));
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFc1cSDK)) {
            return false;
        }
        AFc1cSDK aFc1cSDK = (AFc1cSDK) obj;
        return Intrinsics.a(this.getMediationNetwork, aFc1cSDK.getMediationNetwork) && Intrinsics.a(this.getRevenue, aFc1cSDK.getRevenue) && Intrinsics.a(this.AFAdRevenueData, aFc1cSDK.AFAdRevenueData) && this.getCurrencyIso4217Code == aFc1cSDK.getCurrencyIso4217Code;
    }

    @NotNull
    public final String getMediationNetwork() {
        String str = this.getMediationNetwork;
        Intrinsics.checkNotNullParameter(str, "");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        String encodeToString = Base64.encodeToString(bytes, 2);
        String str2 = this.getRevenue;
        Intrinsics.checkNotNullParameter(str2, "");
        byte[] bytes2 = str2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "");
        String encodeToString2 = Base64.encodeToString(bytes2, 2);
        String str3 = this.AFAdRevenueData;
        Intrinsics.checkNotNullParameter(str3, "");
        byte[] bytes3 = str3.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes3, "");
        return "label=" + encodeToString + "\nhashName=" + encodeToString2 + "\nstackTrace=" + Base64.encodeToString(bytes3, 2) + "\nc=" + this.getCurrencyIso4217Code;
    }

    public final int hashCode() {
        return (((((this.getMediationNetwork.hashCode() * 31) + this.getRevenue.hashCode()) * 31) + this.AFAdRevenueData.hashCode()) * 31) + this.getCurrencyIso4217Code;
    }

    @NotNull
    public final String toString() {
        return "ExceptionInfo(label=" + this.getMediationNetwork + ", hashName=" + this.getRevenue + ", stackTrace=" + this.AFAdRevenueData + ", counter=" + this.getCurrencyIso4217Code + ")";
    }

    public /* synthetic */ AFc1cSDK(String str, String str2, String str3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i6 & 8) != 0 ? 1 : i5);
    }
}
