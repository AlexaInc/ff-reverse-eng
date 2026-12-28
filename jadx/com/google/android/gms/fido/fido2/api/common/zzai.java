package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new R3.h();

    /* renamed from: a, reason: collision with root package name */
    private final byte[][] f13366a;

    public zzai(byte[][] bArr) {
        AbstractC2546k.a(bArr != null);
        AbstractC2546k.a(1 == ((bArr.length & 1) ^ 1));
        int i5 = 0;
        while (i5 < bArr.length) {
            AbstractC2546k.a(i5 == 0 || bArr[i5] != null);
            int i6 = i5 + 1;
            AbstractC2546k.a(bArr[i6] != null);
            int length = bArr[i6].length;
            AbstractC2546k.a(length == 32 || length == 64);
            i5 += 2;
        }
        this.f13366a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzai) {
            return Arrays.deepEquals(this.f13366a, ((zzai) obj).f13366a);
        }
        return false;
    }

    public final int hashCode() {
        int i5 = 0;
        for (byte[] bArr : this.f13366a) {
            i5 ^= AbstractC2544i.b(bArr);
        }
        return i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.h(parcel, 1, this.f13366a, false);
        A3.b.b(parcel, a5);
    }
}
