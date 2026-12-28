package com.google.android.play.deku.config;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class DekuFeatureFlags {
    private static final String TAG = "DekuFeatureFlags";
    private static final AtomicReference<Map<String, Object>> featureFlags = new AtomicReference<>(Collections.EMPTY_MAP);

    private DekuFeatureFlags() {
    }

    public static boolean isFeatureEnabled(@NonNull String str, boolean z5) {
        Map<String, Object> map = featureFlags.get();
        if (str != null && !map.isEmpty()) {
            Object obj = map.get(str);
            if (obj instanceof Boolean) {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (Log.isLoggable(TAG, 3)) {
                    StringBuilder sb = new StringBuilder(str.length() + 30 + String.valueOf(booleanValue).length());
                    sb.append("isFeatureEnabled: Key=");
                    sb.append(str);
                    sb.append(", Value=");
                    sb.append(booleanValue);
                    Log.d(TAG, sb.toString());
                }
                return booleanValue;
            }
        } else if (Log.isLoggable(TAG, 3)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(z5).length() + 61);
            sb2.append("isFeatureEnabled: Cache empty or null key. Returning default=");
            sb2.append(z5);
            Log.d(TAG, sb2.toString());
        }
        return z5;
    }

    public static synchronized void setFeatureFlagsBundle(@NonNull Bundle bundle) {
        synchronized (DekuFeatureFlags.class) {
            try {
                if (bundle == null) {
                    if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "setFeatureFlagsBundle: Bundle is null. Clearing feature flags cache.");
                    }
                    featureFlags.set(Collections.EMPTY_MAP);
                    return;
                }
                try {
                    HashMap hashMap = new HashMap();
                    if (bundle.keySet() != null) {
                        for (String str : bundle.keySet()) {
                            Object obj = bundle.get(str);
                            if (obj != null) {
                                hashMap.put(str, obj);
                            }
                        }
                    }
                    featureFlags.set(DesugarCollections.unmodifiableMap(hashMap));
                    if (Log.isLoggable(TAG, 3)) {
                        String valueOf = String.valueOf(hashMap.keySet());
                        StringBuilder sb = new StringBuilder(valueOf.length() + 57);
                        sb.append("setFeatureFlagsBundle: Cache successfully updated. Keys: ");
                        sb.append(valueOf);
                        Log.d(TAG, sb.toString());
                    }
                } catch (Throwable th) {
                    Log.w(TAG, "setFeatureFlagsBundle: Failed to unparcel features bundle. Falling back to empty cache.", th);
                    featureFlags.set(Collections.EMPTY_MAP);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
