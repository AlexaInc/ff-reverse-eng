package com.vk.silentauth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class SilentTokenProviderInfo implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final com.vk.dto.common.id.UserId f23200a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f23201b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f23202c;

    /* renamed from: d, reason: collision with root package name */
    private final long f23203d;

    /* renamed from: e, reason: collision with root package name */
    private final int f23204e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f23205f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.vk.silentauth.SilentTokenProviderInfo.b f23198g = new com.vk.silentauth.SilentTokenProviderInfo.b(null);

    /* renamed from: h, reason: collision with root package name */
    public static final int f23199h = 8;

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.vk.silentauth.SilentTokenProviderInfo> CREATOR = new com.vk.silentauth.SilentTokenProviderInfo.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.vk.silentauth.SilentTokenProviderInfo createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.vk.silentauth.SilentTokenProviderInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.vk.silentauth.SilentTokenProviderInfo[] newArray(int i9) {
            return new com.vk.silentauth.SilentTokenProviderInfo[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public SilentTokenProviderInfo(com.vk.dto.common.id.UserId userId, java.lang.String uuid, java.lang.String token, long j9, int i9, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uuid, "uuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        this.f23200a = userId;
        this.f23201b = uuid;
        this.f23202c = token;
        this.f23203d = j9;
        this.f23204e = i9;
        this.f23205f = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.silentauth.SilentTokenProviderInfo)) {
            return false;
        }
        com.vk.silentauth.SilentTokenProviderInfo silentTokenProviderInfo = (com.vk.silentauth.SilentTokenProviderInfo) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f23200a, silentTokenProviderInfo.f23200a) && kotlin.jvm.internal.Intrinsics.a(this.f23201b, silentTokenProviderInfo.f23201b) && kotlin.jvm.internal.Intrinsics.a(this.f23202c, silentTokenProviderInfo.f23202c) && this.f23203d == silentTokenProviderInfo.f23203d && this.f23204e == silentTokenProviderInfo.f23204e && kotlin.jvm.internal.Intrinsics.a(this.f23205f, silentTokenProviderInfo.f23205f);
    }

    public int hashCode() {
        int hashCode = ((((((((this.f23200a.hashCode() * 31) + this.f23201b.hashCode()) * 31) + this.f23202c.hashCode()) * 31) + Y0.u.a(this.f23203d)) * 31) + this.f23204e) * 31;
        java.lang.String str = this.f23205f;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public java.lang.String toString() {
        return "SilentTokenProviderInfo(userId=" + this.f23200a + ", uuid=" + this.f23201b + ", token=" + this.f23202c + ", expireTime=" + this.f23203d + ", weight=" + this.f23204e + ", applicationProviderPackage=" + this.f23205f + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.f23200a, 0);
        parcel.writeString(this.f23201b);
        parcel.writeString(this.f23202c);
        parcel.writeLong(this.f23203d);
        parcel.writeInt(this.f23204e);
        parcel.writeString(this.f23205f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SilentTokenProviderInfo(android.os.Parcel r10) {
        /*
            r9 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class<com.vk.dto.common.id.UserId> r0 = com.vk.dto.common.id.UserId.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r10.readParcelable(r0)
            kotlin.jvm.internal.Intrinsics.c(r0)
            r2 = r0
            com.vk.dto.common.id.UserId r2 = (com.vk.dto.common.id.UserId) r2
            java.lang.String r3 = r10.readString()
            kotlin.jvm.internal.Intrinsics.c(r3)
            java.lang.String r4 = r10.readString()
            kotlin.jvm.internal.Intrinsics.c(r4)
            long r5 = r10.readLong()
            int r7 = r10.readInt()
            java.lang.String r8 = r10.readString()
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.silentauth.SilentTokenProviderInfo.<init>(android.os.Parcel):void");
    }
}
