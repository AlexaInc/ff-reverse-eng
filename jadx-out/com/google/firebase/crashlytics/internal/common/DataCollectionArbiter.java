package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DataCollectionArbiter {
    private static final java.lang.String FIREBASE_CRASHLYTICS_COLLECTION_ENABLED = "firebase_crashlytics_collection_enabled";
    private java.lang.Boolean crashlyticsDataCollectionEnabled;
    com.google.android.gms.tasks.TaskCompletionSource dataCollectionEnabledTask;
    private final com.google.android.gms.tasks.TaskCompletionSource dataCollectionExplicitlyApproved;
    private final com.google.firebase.FirebaseApp firebaseApp;
    private boolean setInManifest;
    private final android.content.SharedPreferences sharedPreferences;
    private final java.lang.Object taskLock;
    boolean taskResolved;

    public DataCollectionArbiter(com.google.firebase.FirebaseApp firebaseApp) {
        java.lang.Object obj = new java.lang.Object();
        this.taskLock = obj;
        this.dataCollectionEnabledTask = new com.google.android.gms.tasks.TaskCompletionSource();
        this.taskResolved = false;
        this.setInManifest = false;
        this.dataCollectionExplicitlyApproved = new com.google.android.gms.tasks.TaskCompletionSource();
        android.content.Context applicationContext = firebaseApp.getApplicationContext();
        this.firebaseApp = firebaseApp;
        this.sharedPreferences = com.google.firebase.crashlytics.internal.common.AbstractC1843h.q(applicationContext);
        java.lang.Boolean dataCollectionValueFromSharedPreferences = getDataCollectionValueFromSharedPreferences();
        this.crashlyticsDataCollectionEnabled = dataCollectionValueFromSharedPreferences == null ? getDataCollectionValueFromManifest(applicationContext) : dataCollectionValueFromSharedPreferences;
        synchronized (obj) {
            try {
                if (isAutomaticDataCollectionEnabled()) {
                    this.dataCollectionEnabledTask.e(null);
                    this.taskResolved = true;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private java.lang.Boolean getDataCollectionValueFromManifest(android.content.Context context) {
        java.lang.Boolean readCrashlyticsDataCollectionEnabledFromManifest = readCrashlyticsDataCollectionEnabledFromManifest(context);
        if (readCrashlyticsDataCollectionEnabledFromManifest == null) {
            this.setInManifest = false;
            return null;
        }
        this.setInManifest = true;
        return java.lang.Boolean.valueOf(java.lang.Boolean.TRUE.equals(readCrashlyticsDataCollectionEnabledFromManifest));
    }

    private java.lang.Boolean getDataCollectionValueFromSharedPreferences() {
        if (!this.sharedPreferences.contains(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
            return null;
        }
        this.setInManifest = false;
        return java.lang.Boolean.valueOf(this.sharedPreferences.getBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED, true));
    }

    private boolean isFirebaseDataCollectionDefaultEnabled() {
        try {
            return this.firebaseApp.isDataCollectionDefaultEnabled();
        } catch (java.lang.IllegalStateException unused) {
            return false;
        }
    }

    private void logDataCollectionState(boolean z9) {
        s5.f.f().b(java.lang.String.format("Crashlytics automatic data collection %s by %s.", z9 ? "ENABLED" : "DISABLED", this.crashlyticsDataCollectionEnabled == null ? "global Firebase setting" : this.setInManifest ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    private static java.lang.Boolean readCrashlyticsDataCollectionEnabledFromManifest(android.content.Context context) {
        android.content.pm.ApplicationInfo applicationInfo;
        android.os.Bundle bundle;
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
                return null;
            }
            return java.lang.Boolean.valueOf(applicationInfo.metaData.getBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED));
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            s5.f.f().e("Could not read data collection permission from manifest", e9);
            return null;
        }
    }

    @android.annotation.SuppressLint({"ApplySharedPref"})
    private static void storeDataCollectionValueInSharedPreferences(android.content.SharedPreferences sharedPreferences, java.lang.Boolean bool) {
        android.content.SharedPreferences.Editor edit = sharedPreferences.edit();
        if (bool != null) {
            edit.putBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED, bool.booleanValue());
        } else {
            edit.remove(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED);
        }
        edit.apply();
    }

    public void grantDataCollectionPermission(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalStateException("An invalid data collection token was used.");
        }
        this.dataCollectionExplicitlyApproved.e(null);
    }

    public synchronized boolean isAutomaticDataCollectionEnabled() {
        boolean booleanValue;
        try {
            java.lang.Boolean bool = this.crashlyticsDataCollectionEnabled;
            booleanValue = bool != null ? bool.booleanValue() : isFirebaseDataCollectionDefaultEnabled();
            logDataCollectionState(booleanValue);
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return booleanValue;
    }

    public synchronized void setCrashlyticsDataCollectionEnabled(java.lang.Boolean bool) {
        if (bool != null) {
            try {
                this.setInManifest = false;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        this.crashlyticsDataCollectionEnabled = bool != null ? bool : getDataCollectionValueFromManifest(this.firebaseApp.getApplicationContext());
        storeDataCollectionValueInSharedPreferences(this.sharedPreferences, bool);
        synchronized (this.taskLock) {
            try {
                if (isAutomaticDataCollectionEnabled()) {
                    if (!this.taskResolved) {
                        this.dataCollectionEnabledTask.e(null);
                        this.taskResolved = true;
                    }
                } else if (this.taskResolved) {
                    this.dataCollectionEnabledTask = new com.google.android.gms.tasks.TaskCompletionSource();
                    this.taskResolved = false;
                }
            } finally {
            }
        }
    }

    public com.google.android.gms.tasks.Task<java.lang.Void> waitForAutomaticDataCollectionEnabled() {
        com.google.android.gms.tasks.Task<java.lang.Void> a9;
        synchronized (this.taskLock) {
            a9 = this.dataCollectionEnabledTask.a();
        }
        return a9;
    }

    public com.google.android.gms.tasks.Task<java.lang.Void> waitForDataCollectionPermission() {
        return v5.AbstractC3345b.b(this.dataCollectionExplicitlyApproved.a(), waitForAutomaticDataCollectionEnabled());
    }
}
