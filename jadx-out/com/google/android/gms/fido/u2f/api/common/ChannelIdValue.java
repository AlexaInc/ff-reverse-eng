package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class ChannelIdValue extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.ChannelIdValue> CREATOR = new com.google.android.gms.fido.u2f.api.common.b();

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.fido.u2f.api.common.ChannelIdValue f16466d = new com.google.android.gms.fido.u2f.api.common.ChannelIdValue();

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.fido.u2f.api.common.ChannelIdValue f16467e = new com.google.android.gms.fido.u2f.api.common.ChannelIdValue(com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkCallbackEvent.Types.UNAVAILABLE);

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.fido.u2f.api.common.ChannelIdValue f16468f = new com.google.android.gms.fido.u2f.api.common.ChannelIdValue("unused");

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType f16469a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16470b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16471c;

    public enum ChannelIdValueType implements android.os.Parcelable {
        ABSENT(0),
        STRING(1),
        OBJECT(2);


        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType> CREATOR = new com.google.android.gms.fido.u2f.api.common.a();

        /* renamed from: a, reason: collision with root package name */
        private final int f16476a;

        ChannelIdValueType(int i9) {
            this.f16476a = i9;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeInt(this.f16476a);
        }
    }

    public static class a extends java.lang.Exception {
        public a(int i9) {
            super(java.lang.String.format("ChannelIdValueType %s not supported", java.lang.Integer.valueOf(i9)));
        }
    }

    private ChannelIdValue() {
        this.f16469a = com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType.ABSENT;
        this.f16471c = null;
        this.f16470b = null;
    }

    public static com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType L2(int i9) {
        for (com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType channelIdValueType : com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType.values()) {
            if (i9 == channelIdValueType.f16476a) {
                return channelIdValueType;
            }
        }
        throw new com.google.android.gms.fido.u2f.api.common.ChannelIdValue.a(i9);
    }

    public java.lang.String I2() {
        return this.f16471c;
    }

    public java.lang.String J2() {
        return this.f16470b;
    }

    public int K2() {
        return this.f16469a.f16476a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.ChannelIdValue)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.ChannelIdValue channelIdValue = (com.google.android.gms.fido.u2f.api.common.ChannelIdValue) obj;
        if (!this.f16469a.equals(channelIdValue.f16469a)) {
            return false;
        }
        int ordinal = this.f16469a.ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal == 1) {
            return this.f16470b.equals(channelIdValue.f16470b);
        }
        if (ordinal != 2) {
            return false;
        }
        return this.f16471c.equals(channelIdValue.f16471c);
    }

    public int hashCode() {
        int i9;
        int hashCode;
        int hashCode2 = this.f16469a.hashCode() + 31;
        int ordinal = this.f16469a.ordinal();
        if (ordinal == 1) {
            i9 = hashCode2 * 31;
            hashCode = this.f16470b.hashCode();
        } else {
            if (ordinal != 2) {
                return hashCode2;
            }
            i9 = hashCode2 * 31;
            hashCode = this.f16471c.hashCode();
        }
        return i9 + hashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, K2());
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a9);
    }

    ChannelIdValue(int i9, java.lang.String str, java.lang.String str2) {
        try {
            this.f16469a = L2(i9);
            this.f16470b = str;
            this.f16471c = str2;
        } catch (com.google.android.gms.fido.u2f.api.common.ChannelIdValue.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    private ChannelIdValue(java.lang.String str) {
        this.f16470b = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16469a = com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType.STRING;
        this.f16471c = null;
    }
}
