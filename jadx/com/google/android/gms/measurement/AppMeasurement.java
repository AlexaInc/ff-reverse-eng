package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.zzdh;
import com.google.android.gms.measurement.internal.X2;
import com.google.android.gms.measurement.internal.zzlx;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r4.G;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AppMeasurement {

    /* renamed from: b, reason: collision with root package name */
    private static volatile AppMeasurement f15694b;

    /* renamed from: a, reason: collision with root package name */
    private final c f15695a;

    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @NonNull
        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @NonNull
        @Keep
        public String mExpiredEventName;

        @NonNull
        @Keep
        public Bundle mExpiredEventParams;

        @NonNull
        @Keep
        public String mName;

        @NonNull
        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @NonNull
        @Keep
        public String mTimedOutEventName;

        @NonNull
        @Keep
        public Bundle mTimedOutEventParams;

        @NonNull
        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @NonNull
        @Keep
        public String mTriggeredEventName;

        @NonNull
        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @NonNull
        @Keep
        public Object mValue;

        ConditionalUserProperty(Bundle bundle) {
            AbstractC2546k.l(bundle);
            this.mAppId = (String) G.a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) G.a(bundle, "origin", String.class, null);
            this.mName = (String) G.a(bundle, "name", String.class, null);
            this.mValue = G.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) G.a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) G.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) G.a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) G.a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) G.a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) G.a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) G.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) G.a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) G.a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) G.a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) G.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) G.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(X2 x22) {
        this.f15695a = new a(x22);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @NonNull
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(@NonNull Context context) {
        if (f15694b == null) {
            synchronized (AppMeasurement.class) {
                if (f15694b == null) {
                    zzlx zzlxVar = (zzlx) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (zzlxVar != null) {
                        f15694b = new AppMeasurement(zzlxVar);
                    } else {
                        f15694b = new AppMeasurement(X2.J(context, new zzdh(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return f15694b;
    }

    @Keep
    public void beginAdUnitExposure(@NonNull String str) {
        this.f15695a.i(str);
    }

    @Keep
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f15695a.j(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(@NonNull String str) {
        this.f15695a.k(str);
    }

    @Keep
    public long generateEventId() {
        return this.f15695a.zzb();
    }

    @NonNull
    @Keep
    public String getAppInstanceId() {
        return this.f15695a.d();
    }

    @NonNull
    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @NonNull String str2) {
        List b5 = this.f15695a.b(str, str2);
        ArrayList arrayList = new ArrayList(b5 == null ? 0 : b5.size());
        Iterator it = b5.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @NonNull
    @Keep
    public String getCurrentScreenClass() {
        return this.f15695a.g();
    }

    @NonNull
    @Keep
    public String getCurrentScreenName() {
        return this.f15695a.h();
    }

    @NonNull
    @Keep
    public String getGmpAppId() {
        return this.f15695a.n();
    }

    @Keep
    public int getMaxUserProperties(@NonNull String str) {
        return this.f15695a.a(str);
    }

    @NonNull
    @Keep
    protected Map<String, Object> getUserProperties(@NonNull String str, @NonNull String str2, boolean z5) {
        return this.f15695a.c(str, str2, z5);
    }

    @Keep
    public void logEventInternal(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f15695a.f(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        AbstractC2546k.l(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            G.b(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        c cVar = this.f15695a;
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        cVar.e(bundle);
    }

    public AppMeasurement(zzlx zzlxVar) {
        this.f15695a = new b(zzlxVar);
    }
}
