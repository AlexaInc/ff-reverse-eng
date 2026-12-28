package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFe1ySDK {
    private static AFe1wSDK component1;

    @NotNull
    private final AFc1oSDK AFAdRevenueData;

    @NotNull
    private final s7.i component4;

    @NotNull
    public final s7.i getCurrencyIso4217Code;

    @NotNull
    private final AFc1pSDK getMediationNetwork;

    @NotNull
    public static final AFa1uSDK AFa1uSDK = new AFa1uSDK(null);

    @NotNull
    public static String getRevenue = "https://%scdn-%ssettings.%s/android/v1/%s/settings";

    @NotNull
    public static String getMonetizationNetwork = "https://%scdn-%stestsettings.%s/android/v1/%s/settings";

    @NotNull
    private static final List<String> component2 = CollectionsKt.n(new String[]{"googleplay", "playstore", "googleplaystore"});

    @Metadata
    /* renamed from: com.appsflyer.internal.AFe1ySDK$3, reason: invalid class name */
    static final class AnonymousClass3 extends G7.n implements Function0<String> {
        AnonymousClass3() {
            super(0);
        }

        @NotNull
        /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String packageName = AFe1ySDK.this.getMediationNetwork.getRevenue.getRevenue.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "");
            return AFe1ySDK.getCurrencyIso4217Code(packageName, AFe1ySDK.AFAdRevenueData(AFe1ySDK.this));
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFe1ySDK$4, reason: invalid class name */
    static final class AnonymousClass4 extends G7.n implements Function0<String> {
        AnonymousClass4() {
            super(0);
        }

        @NotNull
        /* renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String currencyIso4217Code = com.appsflyer.internal.AFa1uSDK.getCurrencyIso4217Code(AFe1ySDK.this.AFAdRevenueData, AFe1ySDK.this.getMediationNetwork.areAllFieldsValid());
            if (currencyIso4217Code != null && !StringsKt.b0(currencyIso4217Code)) {
                String obj = StringsKt.M0(currencyIso4217Code).toString();
                List<String> AFAdRevenueData = AFa1uSDK.AFAdRevenueData();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "");
                String lowerCase = obj.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                if (AFAdRevenueData.contains(lowerCase)) {
                    G7.G g5 = G7.G.a;
                    String format = String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{obj}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "");
                    AFLogger.afWarnLog(format);
                    currencyIso4217Code = "";
                } else {
                    currencyIso4217Code = "-" + obj;
                }
            }
            return StringsKt.M0(currencyIso4217Code != null ? currencyIso4217Code : "").toString();
        }
    }

    @Metadata
    public static final class AFa1uSDK {
        private AFa1uSDK() {
        }

        @NotNull
        public static List<String> AFAdRevenueData() {
            return AFe1ySDK.component2;
        }

        public /* synthetic */ AFa1uSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void AFAdRevenueData(AFe1wSDK aFe1wSDK) {
            AFe1ySDK.component1 = aFe1wSDK;
        }
    }

    public /* synthetic */ class AFa1zSDK {
        public static final /* synthetic */ int[] getRevenue;

        static {
            int[] iArr = new int[AFe1tSDK.values().length];
            try {
                iArr[AFe1tSDK.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1tSDK.API.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFe1tSDK.RC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            getRevenue = iArr;
        }
    }

    public AFe1ySDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1oSDK aFc1oSDK) {
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1oSDK, "");
        this.getMediationNetwork = aFc1pSDK;
        this.AFAdRevenueData = aFc1oSDK;
        this.component4 = s7.j.a(new AnonymousClass4());
        this.getCurrencyIso4217Code = s7.j.a(new AnonymousClass3());
    }

    public static final void getMediationNetwork(AFe1wSDK aFe1wSDK) {
        AFa1uSDK.AFAdRevenueData(aFe1wSDK);
    }

    public static final /* synthetic */ String AFAdRevenueData(AFe1ySDK aFe1ySDK) {
        return (String) aFe1ySDK.component4.getValue();
    }

    public static boolean getRevenue() {
        return component1 == null;
    }

    @NotNull
    public final String getCurrencyIso4217Code() {
        int i5 = AFa1zSDK.getRevenue[(getRevenue() ? AFe1tSDK.DEFAULT : AFe1tSDK.API).ordinal()];
        if (i5 == 1) {
            return "appsflyersdk.com";
        }
        if (i5 != 2) {
            if (i5 == 3) {
                return "";
            }
            throw new s7.n();
        }
        AFe1wSDK aFe1wSDK = component1;
        String str = aFe1wSDK != null ? aFe1wSDK.getRevenue : null;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getMonetizationNetwork() {
        int i5 = AFa1zSDK.getRevenue[(getRevenue() ? AFe1tSDK.DEFAULT : AFe1tSDK.API).ordinal()];
        if (i5 == 1) {
            return (String) this.getCurrencyIso4217Code.getValue();
        }
        if (i5 != 2) {
            if (i5 == 3) {
                return "";
            }
            throw new s7.n();
        }
        AFe1wSDK aFe1wSDK = component1;
        String str = aFe1wSDK != null ? aFe1wSDK.AFAdRevenueData : null;
        return str == null ? "" : str;
    }

    public static final /* synthetic */ String getCurrencyIso4217Code(String str, String str2) {
        String str3 = str + str2;
        Intrinsics.checkNotNullParameter(str3, "");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str3.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "");
        String encodeToString = Base64.encodeToString(digest, 2);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "");
        String lowerCase = encodeToString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String substring = new Regex("[^\\w]+").replace(lowerCase, "").substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(substring, "");
        return substring + ".";
    }
}
