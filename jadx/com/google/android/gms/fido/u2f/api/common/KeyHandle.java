package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import java.util.Arrays;
import java.util.List;
import z3.AbstractC2544i;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class KeyHandle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<KeyHandle> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final int f13405a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13406b;

    /* renamed from: c, reason: collision with root package name */
    private final ProtocolVersion f13407c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13408d;

    KeyHandle(int i5, byte[] bArr, String str, List list) {
        this.f13405a = i5;
        this.f13406b = bArr;
        try {
            this.f13407c = ProtocolVersion.l(str);
            this.f13408d = list;
        } catch (ProtocolVersion.a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public byte[] I2() {
        return this.f13406b;
    }

    public ProtocolVersion J2() {
        return this.f13407c;
    }

    public List K2() {
        return this.f13408d;
    }

    public int L2() {
        return this.f13405a;
    }

    public boolean equals(Object obj) {
        List list;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyHandle)) {
            return false;
        }
        KeyHandle keyHandle = (KeyHandle) obj;
        if (!Arrays.equals(this.f13406b, keyHandle.f13406b) || !this.f13407c.equals(keyHandle.f13407c)) {
            return false;
        }
        List list2 = this.f13408d;
        if (list2 == null && keyHandle.f13408d == null) {
            return true;
        }
        return list2 != null && (list = keyHandle.f13408d) != null && list2.containsAll(list) && keyHandle.f13408d.containsAll(this.f13408d);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(Arrays.hashCode(this.f13406b)), this.f13407c, this.f13408d);
    }

    public String toString() {
        List list = this.f13408d;
        return String.format("{keyHandle: %s, version: %s, transports: %s}", com.google.android.gms.common.util.c.a(this.f13406b), this.f13407c, list == null ? "null" : list.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, L2());
        A3.b.g(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, this.f13407c.toString(), false);
        A3.b.A(parcel, 4, K2(), false);
        A3.b.b(parcel, a5);
    }
}
