package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.dts.freefireth.network.FFNetworkConnectionManager;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ChannelIdValue extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = new b();

    /* renamed from: d, reason: collision with root package name */
    public static final ChannelIdValue f13383d = new ChannelIdValue();

    /* renamed from: e, reason: collision with root package name */
    public static final ChannelIdValue f13384e = new ChannelIdValue(FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkCallbackEvent.Types.UNAVAILABLE);

    /* renamed from: f, reason: collision with root package name */
    public static final ChannelIdValue f13385f = new ChannelIdValue("unused");

    /* renamed from: a, reason: collision with root package name */
    private final ChannelIdValueType f13386a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13387b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13388c;

    public enum ChannelIdValueType implements Parcelable {
        ABSENT(0),
        STRING(1),
        OBJECT(2);


        @NonNull
        public static final Parcelable.Creator<ChannelIdValueType> CREATOR = new com.google.android.gms.fido.u2f.api.common.a();

        /* renamed from: a, reason: collision with root package name */
        private final int f13393a;

        ChannelIdValueType(int i5) {
            this.f13393a = i5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f13393a);
        }
    }

    public static class a extends Exception {
        public a(int i5) {
            super(String.format("ChannelIdValueType %s not supported", Integer.valueOf(i5)));
        }
    }

    private ChannelIdValue() {
        this.f13386a = ChannelIdValueType.ABSENT;
        this.f13388c = null;
        this.f13387b = null;
    }

    public static ChannelIdValueType L2(int i5) {
        for (ChannelIdValueType channelIdValueType : ChannelIdValueType.values()) {
            if (i5 == channelIdValueType.f13393a) {
                return channelIdValueType;
            }
        }
        throw new a(i5);
    }

    public String I2() {
        return this.f13388c;
    }

    public String J2() {
        return this.f13387b;
    }

    public int K2() {
        return this.f13386a.f13393a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelIdValue)) {
            return false;
        }
        ChannelIdValue channelIdValue = (ChannelIdValue) obj;
        if (!this.f13386a.equals(channelIdValue.f13386a)) {
            return false;
        }
        int ordinal = this.f13386a.ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal == 1) {
            return this.f13387b.equals(channelIdValue.f13387b);
        }
        if (ordinal != 2) {
            return false;
        }
        return this.f13388c.equals(channelIdValue.f13388c);
    }

    public int hashCode() {
        int i5;
        int hashCode;
        int hashCode2 = this.f13386a.hashCode() + 31;
        int ordinal = this.f13386a.ordinal();
        if (ordinal == 1) {
            i5 = hashCode2 * 31;
            hashCode = this.f13387b.hashCode();
        } else {
            if (ordinal != 2) {
                return hashCode2;
            }
            i5 = hashCode2 * 31;
            hashCode = this.f13388c.hashCode();
        }
        return i5 + hashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, K2());
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a5);
    }

    ChannelIdValue(int i5, String str, String str2) {
        try {
            this.f13386a = L2(i5);
            this.f13387b = str;
            this.f13388c = str2;
        } catch (a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    private ChannelIdValue(String str) {
        this.f13387b = (String) AbstractC2546k.l(str);
        this.f13386a = ChannelIdValueType.STRING;
        this.f13388c = null;
    }
}
