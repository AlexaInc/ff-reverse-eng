package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import org.json.JSONException;
import org.json.JSONObject;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RegisteredKey extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisteredKey> CREATOR = new S3.a();

    /* renamed from: a, reason: collision with root package name */
    private final KeyHandle f13429a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13430b;

    /* renamed from: c, reason: collision with root package name */
    String f13431c;

    public RegisteredKey(KeyHandle keyHandle, String str, String str2) {
        this.f13429a = (KeyHandle) AbstractC2546k.l(keyHandle);
        this.f13431c = str;
        this.f13430b = str2;
    }

    public String I2() {
        return this.f13430b;
    }

    public String J2() {
        return this.f13431c;
    }

    public KeyHandle K2() {
        return this.f13429a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisteredKey)) {
            return false;
        }
        RegisteredKey registeredKey = (RegisteredKey) obj;
        String str = this.f13431c;
        if (str == null) {
            if (registeredKey.f13431c != null) {
                return false;
            }
        } else if (!str.equals(registeredKey.f13431c)) {
            return false;
        }
        if (!this.f13429a.equals(registeredKey.f13429a)) {
            return false;
        }
        String str2 = this.f13430b;
        if (str2 == null) {
            if (registeredKey.f13430b != null) {
                return false;
            }
        } else if (!str2.equals(registeredKey.f13430b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f13431c;
        int hashCode = (((str == null ? 0 : str.hashCode()) + 31) * 31) + this.f13429a.hashCode();
        String str2 = this.f13430b;
        return (hashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(this.f13429a.I2(), 11));
            if (this.f13429a.J2() != ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", this.f13429a.J2().toString());
            }
            if (this.f13429a.K2() != null) {
                jSONObject.put("transports", this.f13429a.K2().toString());
            }
            String str = this.f13431c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.f13430b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, K2(), i5, false);
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a5);
    }
}
