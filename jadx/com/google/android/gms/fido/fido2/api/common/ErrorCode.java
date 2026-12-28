package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum ErrorCode implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);


    @NonNull
    public static final Parcelable.Creator<ErrorCode> CREATOR = new Parcelable.Creator() { // from class: com.google.android.gms.fido.fido2.api.common.x
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            try {
                return ErrorCode.m(parcel.readInt());
            } catch (ErrorCode.a e5) {
                throw new IllegalArgumentException(e5);
            }
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i5) {
            return new ErrorCode[i5];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f13291a;

    public static class a extends Exception {
        public a(int i5) {
            super(String.format(Locale.US, "Error code %d is not supported", Integer.valueOf(i5)));
        }
    }

    ErrorCode(int i5) {
        this.f13291a = i5;
    }

    public static ErrorCode m(int i5) {
        for (ErrorCode errorCode : values()) {
            if (i5 == errorCode.f13291a) {
                return errorCode;
            }
        }
        throw new a(i5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int l() {
        return this.f13291a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f13291a);
    }
}
