package com.google.firebase;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FirebaseOptions {
    private static final java.lang.String API_KEY_RESOURCE_NAME = "google_api_key";
    private static final java.lang.String APP_ID_RESOURCE_NAME = "google_app_id";
    private static final java.lang.String DATABASE_URL_RESOURCE_NAME = "firebase_database_url";
    private static final java.lang.String GA_TRACKING_ID_RESOURCE_NAME = "ga_trackingId";
    private static final java.lang.String GCM_SENDER_ID_RESOURCE_NAME = "gcm_defaultSenderId";
    private static final java.lang.String PROJECT_ID_RESOURCE_NAME = "project_id";
    private static final java.lang.String STORAGE_BUCKET_RESOURCE_NAME = "google_storage_bucket";
    private final java.lang.String apiKey;
    private final java.lang.String applicationId;
    private final java.lang.String databaseUrl;
    private final java.lang.String gaTrackingId;
    private final java.lang.String gcmSenderId;
    private final java.lang.String projectId;
    private final java.lang.String storageBucket;

    public static final class Builder {
        private java.lang.String apiKey;
        private java.lang.String applicationId;
        private java.lang.String databaseUrl;
        private java.lang.String gaTrackingId;
        private java.lang.String gcmSenderId;
        private java.lang.String projectId;
        private java.lang.String storageBucket;

        public Builder() {
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions build() {
            return new com.google.firebase.FirebaseOptions(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setApiKey(@androidx.annotation.NonNull java.lang.String str) {
            this.apiKey = z3.AbstractC3519k.g(str, "ApiKey must be set.");
            return this;
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setApplicationId(@androidx.annotation.NonNull java.lang.String str) {
            this.applicationId = z3.AbstractC3519k.g(str, "ApplicationId must be set.");
            return this;
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setDatabaseUrl(java.lang.String str) {
            this.databaseUrl = str;
            return this;
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setGaTrackingId(java.lang.String str) {
            this.gaTrackingId = str;
            return this;
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setGcmSenderId(java.lang.String str) {
            this.gcmSenderId = str;
            return this;
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setProjectId(java.lang.String str) {
            this.projectId = str;
            return this;
        }

        @androidx.annotation.NonNull
        public com.google.firebase.FirebaseOptions.Builder setStorageBucket(java.lang.String str) {
            this.storageBucket = str;
            return this;
        }

        public Builder(@androidx.annotation.NonNull com.google.firebase.FirebaseOptions firebaseOptions) {
            this.applicationId = firebaseOptions.applicationId;
            this.apiKey = firebaseOptions.apiKey;
            this.databaseUrl = firebaseOptions.databaseUrl;
            this.gaTrackingId = firebaseOptions.gaTrackingId;
            this.gcmSenderId = firebaseOptions.gcmSenderId;
            this.storageBucket = firebaseOptions.storageBucket;
            this.projectId = firebaseOptions.projectId;
        }
    }

    public static com.google.firebase.FirebaseOptions fromResource(@androidx.annotation.NonNull android.content.Context context) {
        z3.C3521m c3521m = new z3.C3521m(context);
        java.lang.String a9 = c3521m.a(APP_ID_RESOURCE_NAME);
        if (android.text.TextUtils.isEmpty(a9)) {
            return null;
        }
        return new com.google.firebase.FirebaseOptions(a9, c3521m.a(API_KEY_RESOURCE_NAME), c3521m.a(DATABASE_URL_RESOURCE_NAME), c3521m.a(GA_TRACKING_ID_RESOURCE_NAME), c3521m.a(GCM_SENDER_ID_RESOURCE_NAME), c3521m.a(STORAGE_BUCKET_RESOURCE_NAME), c3521m.a(PROJECT_ID_RESOURCE_NAME));
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.firebase.FirebaseOptions)) {
            return false;
        }
        com.google.firebase.FirebaseOptions firebaseOptions = (com.google.firebase.FirebaseOptions) obj;
        return z3.AbstractC3517i.a(this.applicationId, firebaseOptions.applicationId) && z3.AbstractC3517i.a(this.apiKey, firebaseOptions.apiKey) && z3.AbstractC3517i.a(this.databaseUrl, firebaseOptions.databaseUrl) && z3.AbstractC3517i.a(this.gaTrackingId, firebaseOptions.gaTrackingId) && z3.AbstractC3517i.a(this.gcmSenderId, firebaseOptions.gcmSenderId) && z3.AbstractC3517i.a(this.storageBucket, firebaseOptions.storageBucket) && z3.AbstractC3517i.a(this.projectId, firebaseOptions.projectId);
    }

    @androidx.annotation.NonNull
    public java.lang.String getApiKey() {
        return this.apiKey;
    }

    @androidx.annotation.NonNull
    public java.lang.String getApplicationId() {
        return this.applicationId;
    }

    public java.lang.String getDatabaseUrl() {
        return this.databaseUrl;
    }

    public java.lang.String getGaTrackingId() {
        return this.gaTrackingId;
    }

    public java.lang.String getGcmSenderId() {
        return this.gcmSenderId;
    }

    public java.lang.String getProjectId() {
        return this.projectId;
    }

    public java.lang.String getStorageBucket() {
        return this.storageBucket;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
    }

    public java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("applicationId", this.applicationId).a("apiKey", this.apiKey).a("databaseUrl", this.databaseUrl).a("gcmSenderId", this.gcmSenderId).a("storageBucket", this.storageBucket).a("projectId", this.projectId).toString();
    }

    private FirebaseOptions(@androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
        z3.AbstractC3519k.q(!com.google.android.gms.common.util.r.a(str), "ApplicationId must be set.");
        this.applicationId = str;
        this.apiKey = str2;
        this.databaseUrl = str3;
        this.gaTrackingId = str4;
        this.gcmSenderId = str5;
        this.storageBucket = str6;
        this.projectId = str7;
    }
}
