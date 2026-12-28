package com.appsflyer.internal;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFa1ySDK {
    private final com.appsflyer.internal.AFa1ySDK.AFa1vSDK getMonetizationNetwork = new com.appsflyer.internal.AFa1ySDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFa1ySDK.5
        @Override // com.appsflyer.internal.AFa1ySDK.AFa1vSDK
        public final java.lang.Class<?> getRevenue(java.lang.String str) throws java.lang.ClassNotFoundException {
            return java.lang.Class.forName(str);
        }
    };

    enum AFa1tSDK {
        ADOBE_AIR("android_adobe_air", "com.appsflyer.adobeair.AppsFlyerExtension"),
        ADOBE_MOBILE_SDK("android_adobe_mobile", "com.appsflyer.adobeextension.AppsFlyerAdobeExtension"),
        COCOS2DX("android_cocos2dx", "org.cocos2dx.lib.Cocos2dxActivity"),
        CORDOVA("android_cordova", "com.appsflyer.cordova.plugin.AppsFlyerPlugin"),
        DEFAULT("android_native", "android_native"),
        FLUTTER("android_flutter", "com.appsflyer.appsflyersdk.AppsflyerSdkPlugin"),
        M_PARTICLE("android_mparticle", "com.mparticle.kits.AppsFlyerKit"),
        NATIVE_SCRIPT("android_native_script", "com.tns.NativeScriptActivity"),
        EXPO("android_expo", "expo.modules.devmenu.react.DevMenuAwareReactActivity"),
        REACT_NATIVE("android_reactNative", "com.appsflyer.reactnative.RNAppsFlyerModule"),
        UNITY("android_unity", "com.appsflyer.unity.AppsFlyerAndroidWrapper"),
        UNREAL_ENGINE("android_unreal", "com.epicgames.ue4.GameActivity"),
        XAMARIN("android_xamarin", "mono.android.Runtime"),
        CAPACITOR("android_capacitor", "capacitor.plugin.appsflyer.sdk.AppsFlyerPlugin");

        final java.lang.String AFAdRevenueData;
        final java.lang.String getCurrencyIso4217Code;

        AFa1tSDK(java.lang.String str, java.lang.String str2) {
            this.AFAdRevenueData = str;
            this.getCurrencyIso4217Code = str2;
        }
    }

    interface AFa1vSDK {
        java.lang.Class<?> getRevenue(java.lang.String str) throws java.lang.ClassNotFoundException;
    }

    private boolean getRevenue(java.lang.String str) {
        try {
            this.getMonetizationNetwork.getRevenue(str);
            java.lang.StringBuilder sb = new java.lang.StringBuilder("Class: ");
            sb.append(str);
            sb.append(" is found.");
            com.appsflyer.AFLogger.afRDLog(sb.toString());
            return true;
        } catch (java.lang.ClassNotFoundException e9) {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder("Class: ");
            sb2.append(str);
            sb2.append(" is  not found. (Platform extension)");
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(sb2.toString(), e9, true);
            return false;
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.afErrorLog(th.getMessage(), th);
            return false;
        }
    }

    public final java.lang.String getMediationNetwork() {
        for (com.appsflyer.internal.AFa1ySDK.AFa1tSDK aFa1tSDK : com.appsflyer.internal.AFa1ySDK.AFa1tSDK.values()) {
            if (getRevenue(aFa1tSDK.getCurrencyIso4217Code)) {
                return aFa1tSDK.AFAdRevenueData;
            }
        }
        return com.appsflyer.internal.AFa1ySDK.AFa1tSDK.DEFAULT.AFAdRevenueData;
    }
}
