package com.google.android.play.deku.config;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes.dex */
public final class DekuFeatureFlags {
    private static final java.lang.String TAG = "DekuFeatureFlags";
    private static final java.util.concurrent.atomic.AtomicReference<java.util.Map<java.lang.String, java.lang.Object>> featureFlags = new java.util.concurrent.atomic.AtomicReference<>(java.util.Collections.EMPTY_MAP);

    private DekuFeatureFlags() {
    }

    public static boolean isFeatureEnabled(@androidx.annotation.NonNull java.lang.String str, boolean z9) {
        java.util.Map<java.lang.String, java.lang.Object> map = featureFlags.get();
        if (str != null && !map.isEmpty()) {
            java.lang.Object obj = map.get(str);
            if (obj instanceof java.lang.Boolean) {
                boolean booleanValue = ((java.lang.Boolean) obj).booleanValue();
                if (android.util.Log.isLoggable(TAG, 3)) {
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + 30 + java.lang.String.valueOf(booleanValue).length());
                    sb.append("isFeatureEnabled: Key=");
                    sb.append(str);
                    sb.append(", Value=");
                    sb.append(booleanValue);
                    android.util.Log.d(TAG, sb.toString());
                }
                return booleanValue;
            }
        } else if (android.util.Log.isLoggable(TAG, 3)) {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(z9).length() + 61);
            sb2.append("isFeatureEnabled: Cache empty or null key. Returning default=");
            sb2.append(z9);
            android.util.Log.d(TAG, sb2.toString());
        }
        return z9;
    }

    public static synchronized void setFeatureFlagsBundle(@androidx.annotation.NonNull android.os.Bundle bundle) {
        synchronized (com.google.android.play.deku.config.DekuFeatureFlags.class) {
            try {
                if (bundle == null) {
                    if (android.util.Log.isLoggable(TAG, 3)) {
                        android.util.Log.d(TAG, "setFeatureFlagsBundle: Bundle is null. Clearing feature flags cache.");
                    }
                    featureFlags.set(java.util.Collections.EMPTY_MAP);
                    return;
                }
                try {
                    java.util.HashMap hashMap = new java.util.HashMap();
                    if (bundle.keySet() != null) {
                        for (java.lang.String str : bundle.keySet()) {
                            java.lang.Object obj = bundle.get(str);
                            if (obj != null) {
                                hashMap.put(str, obj);
                            }
                        }
                    }
                    featureFlags.set(j$.util.DesugarCollections.unmodifiableMap(hashMap));
                    if (android.util.Log.isLoggable(TAG, 3)) {
                        java.lang.String valueOf = java.lang.String.valueOf(hashMap.keySet());
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 57);
                        sb.append("setFeatureFlagsBundle: Cache successfully updated. Keys: ");
                        sb.append(valueOf);
                        android.util.Log.d(TAG, sb.toString());
                    }
                } catch (java.lang.Throwable th) {
                    android.util.Log.w(TAG, "setFeatureFlagsBundle: Failed to unparcel features bundle. Falling back to empty cache.", th);
                    featureFlags.set(java.util.Collections.EMPTY_MAP);
                }
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }
}
