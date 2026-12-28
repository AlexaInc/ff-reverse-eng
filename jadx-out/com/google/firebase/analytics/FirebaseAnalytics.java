package com.google.firebase.analytics;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FirebaseAnalytics {
    private static volatile com.google.firebase.analytics.FirebaseAnalytics zza;
    private final com.google.android.gms.internal.measurement.zzff zzb;
    private java.util.concurrent.ExecutorService zzc;

    public enum ConsentStatus {
        GRANTED,
        DENIED
    }

    public enum ConsentType {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(com.google.android.gms.internal.measurement.zzff zzffVar) {
        z3.AbstractC3519k.l(zzffVar);
        this.zzb = zzffVar;
    }

    @androidx.annotation.NonNull
    @androidx.annotation.Keep
    public static com.google.firebase.analytics.FirebaseAnalytics getInstance(@androidx.annotation.NonNull android.content.Context context) {
        if (zza == null) {
            synchronized (com.google.firebase.analytics.FirebaseAnalytics.class) {
                try {
                    if (zza == null) {
                        zza = new com.google.firebase.analytics.FirebaseAnalytics(com.google.android.gms.internal.measurement.zzff.z(context, null, null, null, null));
                    }
                } finally {
                }
            }
        }
        return zza;
    }

    @androidx.annotation.Keep
    public static com.google.android.gms.measurement.internal.zzlx getScionFrontendApiImplementation(android.content.Context context, android.os.Bundle bundle) {
        com.google.android.gms.internal.measurement.zzff z9 = com.google.android.gms.internal.measurement.zzff.z(context, null, null, null, bundle);
        if (z9 == null) {
            return null;
        }
        return new com.google.firebase.analytics.d(z9);
    }

    private final java.util.concurrent.ExecutorService zzb() {
        com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics;
        synchronized (com.google.firebase.analytics.FirebaseAnalytics.class) {
            try {
                try {
                    if (this.zzc == null) {
                        firebaseAnalytics = this;
                        firebaseAnalytics.zzc = new com.google.firebase.analytics.a(firebaseAnalytics, 0, 1, 30L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.ArrayBlockingQueue(100));
                    } else {
                        firebaseAnalytics = this;
                    }
                    return firebaseAnalytics.zzc;
                } catch (java.lang.Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @androidx.annotation.NonNull
    public com.google.android.gms.tasks.Task<java.lang.String> getAppInstanceId() {
        try {
            return com.google.android.gms.tasks.AbstractC1789c.c(zzb(), new com.google.firebase.analytics.b(this));
        } catch (java.lang.RuntimeException e9) {
            this.zzb.a(5, "Failed to schedule task for getAppInstanceId", null, null, null);
            return com.google.android.gms.tasks.AbstractC1789c.e(e9);
        }
    }

    @androidx.annotation.NonNull
    @androidx.annotation.Keep
    public java.lang.String getFirebaseInstanceId() {
        try {
            return (java.lang.String) com.google.android.gms.tasks.AbstractC1789c.b(com.google.firebase.installations.c.p().getId(), 30000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.InterruptedException e9) {
            throw new java.lang.IllegalStateException(e9);
        } catch (java.util.concurrent.ExecutionException e10) {
            throw new java.lang.IllegalStateException(e10.getCause());
        } catch (java.util.concurrent.TimeoutException unused) {
            throw new java.lang.IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @androidx.annotation.NonNull
    public com.google.android.gms.tasks.Task<java.lang.Long> getSessionId() {
        try {
            return com.google.android.gms.tasks.AbstractC1789c.c(zzb(), new com.google.firebase.analytics.c(this));
        } catch (java.lang.RuntimeException e9) {
            this.zzb.a(5, "Failed to schedule task for getSessionId", null, null, null);
            return com.google.android.gms.tasks.AbstractC1789c.e(e9);
        }
    }

    public void logEvent(@androidx.annotation.NonNull java.lang.String str, android.os.Bundle bundle) {
        this.zzb.P(str, bundle);
    }

    public void resetAnalyticsData() {
        this.zzb.c();
    }

    public void setAnalyticsCollectionEnabled(boolean z9) {
        this.zzb.j(java.lang.Boolean.valueOf(z9));
    }

    public void setConsent(@androidx.annotation.NonNull java.util.Map<com.google.firebase.analytics.FirebaseAnalytics.ConsentType, com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus> map) {
        android.os.Bundle bundle = new android.os.Bundle();
        com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus consentStatus = map.get(com.google.firebase.analytics.FirebaseAnalytics.ConsentType.AD_STORAGE);
        if (consentStatus != null) {
            int ordinal = consentStatus.ordinal();
            if (ordinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (ordinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus consentStatus2 = map.get(com.google.firebase.analytics.FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE);
        if (consentStatus2 != null) {
            int ordinal2 = consentStatus2.ordinal();
            if (ordinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (ordinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus consentStatus3 = map.get(com.google.firebase.analytics.FirebaseAnalytics.ConsentType.AD_USER_DATA);
        if (consentStatus3 != null) {
            int ordinal3 = consentStatus3.ordinal();
            if (ordinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (ordinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus consentStatus4 = map.get(com.google.firebase.analytics.FirebaseAnalytics.ConsentType.AD_PERSONALIZATION);
        if (consentStatus4 != null) {
            int ordinal4 = consentStatus4.ordinal();
            if (ordinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (ordinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.zzb.f(bundle);
    }

    @androidx.annotation.Keep
    @java.lang.Deprecated
    public void setCurrentScreen(@androidx.annotation.NonNull android.app.Activity activity, java.lang.String str, java.lang.String str2) {
        this.zzb.g(com.google.android.gms.internal.measurement.zzdj.I2(activity), str, str2);
    }

    public void setDefaultEventParameters(android.os.Bundle bundle) {
        if (bundle != null) {
            bundle = new android.os.Bundle(bundle);
        }
        this.zzb.i(bundle);
    }

    public void setSessionTimeoutDuration(long j9) {
        this.zzb.k(j9);
    }

    public void setUserId(java.lang.String str) {
        this.zzb.l(str);
    }

    public void setUserProperty(@androidx.annotation.NonNull java.lang.String str, java.lang.String str2) {
        this.zzb.m(null, str, str2, false);
    }
}
