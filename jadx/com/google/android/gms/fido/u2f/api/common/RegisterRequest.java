package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import java.util.Arrays;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RegisterRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    private final int f13414a;

    /* renamed from: b, reason: collision with root package name */
    private final ProtocolVersion f13415b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13416c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13417d;

    RegisterRequest(int i5, String str, byte[] bArr, String str2) {
        this.f13414a = i5;
        try {
            this.f13415b = ProtocolVersion.l(str);
            this.f13416c = bArr;
            this.f13417d = str2;
        } catch (ProtocolVersion.a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public String I2() {
        return this.f13417d;
    }

    public byte[] J2() {
        return this.f13416c;
    }

    public int K2() {
        return this.f13414a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) obj;
        if (!Arrays.equals(this.f13416c, registerRequest.f13416c) || this.f13415b != registerRequest.f13415b) {
            return false;
        }
        String str = this.f13417d;
        if (str == null) {
            if (registerRequest.f13417d != null) {
                return false;
            }
        } else if (!str.equals(registerRequest.f13417d)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = ((Arrays.hashCode(this.f13416c) + 31) * 31) + this.f13415b.hashCode();
        String str = this.f13417d;
        return (hashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.w(parcel, 2, this.f13415b.toString(), false);
        A3.b.g(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a5);
    }
}
