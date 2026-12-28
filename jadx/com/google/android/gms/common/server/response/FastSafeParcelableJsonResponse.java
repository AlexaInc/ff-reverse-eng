package com.google.android.gms.common.server.response;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        FastJsonResponse fastJsonResponse = (FastJsonResponse) obj;
        for (FastJsonResponse.Field field : i().values()) {
            if (n(field)) {
                if (!fastJsonResponse.n(field) || !AbstractC2544i.a(l(field), fastJsonResponse.l(field))) {
                    return false;
                }
            } else if (fastJsonResponse.n(field)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i5 = 0;
        for (FastJsonResponse.Field field : i().values()) {
            if (n(field)) {
                i5 = (i5 * 31) + AbstractC2546k.l(l(field)).hashCode();
            }
        }
        return i5;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Object m(String str) {
        return null;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean o(String str) {
        return false;
    }
}
