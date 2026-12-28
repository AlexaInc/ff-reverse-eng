package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final int f12639a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12640b;

    /* renamed from: c, reason: collision with root package name */
    private final PendingIntent f12641c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12642d;

    /* renamed from: e, reason: collision with root package name */
    private final Integer f12643e;

    /* renamed from: f, reason: collision with root package name */
    public static final ConnectionResult f12638f = new ConnectionResult(0);

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new u();

    ConnectionResult(int i5, int i6, PendingIntent pendingIntent, String str, Integer num) {
        this.f12639a = i5;
        this.f12640b = i6;
        this.f12641c = pendingIntent;
        this.f12642d = str;
        this.f12643e = num;
    }

    static String O2(int i5) {
        if (i5 == 99) {
            return "UNFINISHED";
        }
        if (i5 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i5) {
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
                switch (i5) {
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
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        return "API_DISABLED";
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i5);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public Integer I2() {
        return this.f12643e;
    }

    public int J2() {
        return this.f12640b;
    }

    public String K2() {
        return this.f12642d;
    }

    public PendingIntent L2() {
        return this.f12641c;
    }

    public boolean M2() {
        return (this.f12640b == 0 || this.f12641c == null) ? false : true;
    }

    public boolean N2() {
        return this.f12640b == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f12640b == connectionResult.f12640b && AbstractC2544i.a(this.f12641c, connectionResult.f12641c) && AbstractC2544i.a(this.f12642d, connectionResult.f12642d) && AbstractC2544i.a(this.f12643e, connectionResult.f12643e);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f12640b), this.f12641c, this.f12642d, this.f12643e);
    }

    public String toString() {
        AbstractC2544i.a c5 = AbstractC2544i.c(this);
        c5.a("statusCode", O2(this.f12640b));
        c5.a("resolution", this.f12641c);
        c5.a("message", this.f12642d);
        c5.a("clientMethodKey", this.f12643e);
        return c5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12639a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.n(parcel, 2, J2());
        A3.b.u(parcel, 3, L2(), i5, false);
        A3.b.w(parcel, 4, K2(), false);
        A3.b.q(parcel, 5, I2(), false);
        A3.b.b(parcel, a5);
    }

    public ConnectionResult(int i5) {
        this(i5, null, null);
    }

    public ConnectionResult(int i5, PendingIntent pendingIntent) {
        this(i5, pendingIntent, null);
    }

    public ConnectionResult(int i5, PendingIntent pendingIntent, String str) {
        this(1, i5, pendingIntent, str, null);
    }
}
