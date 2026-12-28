package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class FastSafeParcelableJsonResponse extends com.google.android.gms.common.server.response.FastJsonResponse implements com.google.android.gms.common.internal.safeparcel.SafeParcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        com.google.android.gms.common.server.response.FastJsonResponse fastJsonResponse = (com.google.android.gms.common.server.response.FastJsonResponse) obj;
        for (com.google.android.gms.common.server.response.FastJsonResponse.Field field : i().values()) {
            if (n(field)) {
                if (!fastJsonResponse.n(field) || !z3.AbstractC3517i.a(l(field), fastJsonResponse.l(field))) {
                    return false;
                }
            } else if (fastJsonResponse.n(field)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i9 = 0;
        for (com.google.android.gms.common.server.response.FastJsonResponse.Field field : i().values()) {
            if (n(field)) {
                i9 = (i9 * 31) + z3.AbstractC3519k.l(l(field)).hashCode();
            }
        }
        return i9;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public java.lang.Object m(java.lang.String str) {
        return null;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean o(java.lang.String str) {
        return false;
    }
}
