package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class ConnectionResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final int f15722a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15723b;

    /* renamed from: c, reason: collision with root package name */
    private final android.app.PendingIntent f15724c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f15725d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Integer f15726e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.common.ConnectionResult f15721f = new com.google.android.gms.common.ConnectionResult(0);

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.ConnectionResult> CREATOR = new com.google.android.gms.common.u();

    ConnectionResult(int i9, int i10, android.app.PendingIntent pendingIntent, java.lang.String str, java.lang.Integer num) {
        this.f15722a = i9;
        this.f15723b = i10;
        this.f15724c = pendingIntent;
        this.f15725d = str;
        this.f15726e = num;
    }

    static java.lang.String O2(int i9) {
        if (i9 == 99) {
            return "UNFINISHED";
        }
        if (i9 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i9) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i9) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        return "API_DISABLED";
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        return "API_INSTALL_REQUIRED";
                    default:
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i9).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i9);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public java.lang.Integer I2() {
        return this.f15726e;
    }

    public int J2() {
        return this.f15723b;
    }

    public java.lang.String K2() {
        return this.f15725d;
    }

    public android.app.PendingIntent L2() {
        return this.f15724c;
    }

    public boolean M2() {
        return (this.f15723b == 0 || this.f15724c == null) ? false : true;
    }

    public boolean N2() {
        return this.f15723b == 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.common.ConnectionResult)) {
            return false;
        }
        com.google.android.gms.common.ConnectionResult connectionResult = (com.google.android.gms.common.ConnectionResult) obj;
        return this.f15723b == connectionResult.f15723b && z3.AbstractC3517i.a(this.f15724c, connectionResult.f15724c) && z3.AbstractC3517i.a(this.f15725d, connectionResult.f15725d) && z3.AbstractC3517i.a(this.f15726e, connectionResult.f15726e);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f15723b), this.f15724c, this.f15725d, this.f15726e);
    }

    public java.lang.String toString() {
        z3.AbstractC3517i.a c9 = z3.AbstractC3517i.c(this);
        c9.a("statusCode", O2(this.f15723b));
        c9.a("resolution", this.f15724c);
        c9.a("message", this.f15725d);
        c9.a("clientMethodKey", this.f15726e);
        return c9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15722a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.n(parcel, 2, J2());
        A3.b.u(parcel, 3, L2(), i9, false);
        A3.b.w(parcel, 4, K2(), false);
        A3.b.q(parcel, 5, I2(), false);
        A3.b.b(parcel, a9);
    }

    public ConnectionResult(int i9) {
        this(i9, null, null);
    }

    public ConnectionResult(int i9, android.app.PendingIntent pendingIntent) {
        this(i9, pendingIntent, null);
    }

    public ConnectionResult(int i9, android.app.PendingIntent pendingIntent, java.lang.String str) {
        this(1, i9, pendingIntent, str, null);
    }
}
