package com.vk.silentauth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class SilentAuthInfo implements android.os.Parcelable {

    /* renamed from: X, reason: collision with root package name */
    private final int f23181X;

    /* renamed from: a, reason: collision with root package name */
    private final com.vk.dto.common.id.UserId f23182a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f23183b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f23184c;

    /* renamed from: d, reason: collision with root package name */
    private final long f23185d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f23186e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f23187f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f23188g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f23189h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f23190i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f23191j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f23192k;

    /* renamed from: l, reason: collision with root package name */
    private final android.os.Bundle f23193l;

    /* renamed from: v, reason: collision with root package name */
    private final int f23194v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f23195w;

    /* renamed from: x, reason: collision with root package name */
    private final java.lang.String f23196x;

    /* renamed from: y, reason: collision with root package name */
    private final java.util.List f23197y;

    /* renamed from: Y, reason: collision with root package name */
    public static final com.vk.silentauth.SilentAuthInfo.b f23179Y = new com.vk.silentauth.SilentAuthInfo.b(null);

    /* renamed from: Z, reason: collision with root package name */
    public static final int f23180Z = 8;

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.vk.silentauth.SilentAuthInfo> CREATOR = new com.vk.silentauth.SilentAuthInfo.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.vk.silentauth.SilentAuthInfo createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.vk.silentauth.SilentAuthInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.vk.silentauth.SilentAuthInfo[] newArray(int i9) {
            return new com.vk.silentauth.SilentAuthInfo[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public SilentAuthInfo(com.vk.dto.common.id.UserId userId, java.lang.String uuid, java.lang.String token, long j9, java.lang.String firstName, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String lastName, java.lang.String str4, java.lang.String str5, android.os.Bundle bundle, int i9, java.lang.String userHash, java.lang.String str6, java.util.List providerInfoItems, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uuid, "uuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firstName, "firstName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lastName, "lastName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userHash, "userHash");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(providerInfoItems, "providerInfoItems");
        this.f23182a = userId;
        this.f23183b = uuid;
        this.f23184c = token;
        this.f23185d = j9;
        this.f23186e = firstName;
        this.f23187f = str;
        this.f23188g = str2;
        this.f23189h = str3;
        this.f23190i = lastName;
        this.f23191j = str4;
        this.f23192k = str5;
        this.f23193l = bundle;
        this.f23194v = i9;
        this.f23195w = userHash;
        this.f23196x = str6;
        this.f23197y = providerInfoItems;
        this.f23181X = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.silentauth.SilentAuthInfo)) {
            return false;
        }
        com.vk.silentauth.SilentAuthInfo silentAuthInfo = (com.vk.silentauth.SilentAuthInfo) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f23182a, silentAuthInfo.f23182a) && kotlin.jvm.internal.Intrinsics.a(this.f23183b, silentAuthInfo.f23183b) && kotlin.jvm.internal.Intrinsics.a(this.f23184c, silentAuthInfo.f23184c) && this.f23185d == silentAuthInfo.f23185d && kotlin.jvm.internal.Intrinsics.a(this.f23186e, silentAuthInfo.f23186e) && kotlin.jvm.internal.Intrinsics.a(this.f23187f, silentAuthInfo.f23187f) && kotlin.jvm.internal.Intrinsics.a(this.f23188g, silentAuthInfo.f23188g) && kotlin.jvm.internal.Intrinsics.a(this.f23189h, silentAuthInfo.f23189h) && kotlin.jvm.internal.Intrinsics.a(this.f23190i, silentAuthInfo.f23190i) && kotlin.jvm.internal.Intrinsics.a(this.f23191j, silentAuthInfo.f23191j) && kotlin.jvm.internal.Intrinsics.a(this.f23192k, silentAuthInfo.f23192k) && kotlin.jvm.internal.Intrinsics.a(this.f23193l, silentAuthInfo.f23193l) && this.f23194v == silentAuthInfo.f23194v && kotlin.jvm.internal.Intrinsics.a(this.f23195w, silentAuthInfo.f23195w) && kotlin.jvm.internal.Intrinsics.a(this.f23196x, silentAuthInfo.f23196x) && kotlin.jvm.internal.Intrinsics.a(this.f23197y, silentAuthInfo.f23197y) && this.f23181X == silentAuthInfo.f23181X;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f23182a.hashCode() * 31) + this.f23183b.hashCode()) * 31) + this.f23184c.hashCode()) * 31) + Y0.u.a(this.f23185d)) * 31) + this.f23186e.hashCode()) * 31;
        java.lang.String str = this.f23187f;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.String str2 = this.f23188g;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.f23189h;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f23190i.hashCode()) * 31;
        java.lang.String str4 = this.f23191j;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        java.lang.String str5 = this.f23192k;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        android.os.Bundle bundle = this.f23193l;
        int hashCode7 = (((((hashCode6 + (bundle == null ? 0 : bundle.hashCode())) * 31) + this.f23194v) * 31) + this.f23195w.hashCode()) * 31;
        java.lang.String str6 = this.f23196x;
        return ((((hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f23197y.hashCode()) * 31) + this.f23181X;
    }

    public java.lang.String toString() {
        return "SilentAuthInfo(userId=" + this.f23182a + ", uuid=" + this.f23183b + ", token=" + this.f23184c + ", expireTime=" + this.f23185d + ", firstName=" + this.f23186e + ", photo50=" + this.f23187f + ", photo100=" + this.f23188g + ", photo200=" + this.f23189h + ", lastName=" + this.f23190i + ", phone=" + this.f23191j + ", serviceInfo=" + this.f23192k + ", extras=" + this.f23193l + ", weight=" + this.f23194v + ", userHash=" + this.f23195w + ", applicationProviderPackage=" + this.f23196x + ", providerInfoItems=" + this.f23197y + ", providerAppId=" + this.f23181X + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt((int) this.f23182a.getValue());
        dest.writeString(this.f23183b);
        dest.writeString(this.f23184c);
        dest.writeLong(this.f23185d);
        dest.writeString(this.f23186e);
        dest.writeString(this.f23187f);
        dest.writeString(this.f23188g);
        dest.writeString(this.f23189h);
        dest.writeString(this.f23190i);
        dest.writeString(this.f23191j);
        dest.writeString(this.f23192k);
        dest.writeParcelable(this.f23193l, 0);
        dest.writeInt(this.f23194v);
        dest.writeString(this.f23195w);
        dest.writeString(this.f23196x);
        dest.writeList(this.f23197y);
        dest.writeParcelable(this.f23182a, 0);
        dest.writeInt(this.f23181X);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SilentAuthInfo(int r21, java.lang.String r22, java.lang.String r23, long r24, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, android.os.Bundle r33, int r34, java.lang.String r35, java.lang.String r36, java.util.List r37, com.vk.dto.common.id.UserId r38, int r39) {
        /*
            r20 = this;
            java.lang.String r0 = "uuid"
            r3 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "token"
            r4 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "firstName"
            r7 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "lastName"
            r11 = r30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "userHash"
            r1 = r35
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "providerInfoItems"
            r2 = r37
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r38 != 0) goto L50
            com.vk.dto.common.id.UserId r0 = new com.vk.dto.common.id.UserId
            r5 = r21
            long r5 = (long) r5
            r0.<init>(r5)
            r18 = r2
            r2 = r0
        L37:
            r5 = r24
            r8 = r27
            r9 = r28
            r10 = r29
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r17 = r36
            r19 = r39
            r16 = r1
            r1 = r20
            goto L55
        L50:
            r18 = r2
            r2 = r38
            goto L37
        L55:
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.silentauth.SilentAuthInfo.<init>(int, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.os.Bundle, int, java.lang.String, java.lang.String, java.util.List, com.vk.dto.common.id.UserId, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SilentAuthInfo(android.os.Parcel r23) {
        /*
            r22 = this;
            r0 = r23
            java.lang.String r1 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            int r3 = r0.readInt()
            java.lang.String r4 = r0.readString()
            kotlin.jvm.internal.Intrinsics.c(r4)
            java.lang.String r5 = r0.readString()
            kotlin.jvm.internal.Intrinsics.c(r5)
            long r6 = r0.readLong()
            java.lang.String r8 = r0.readString()
            kotlin.jvm.internal.Intrinsics.c(r8)
            java.lang.String r9 = r0.readString()
            java.lang.String r10 = r0.readString()
            java.lang.String r11 = r0.readString()
            java.lang.String r12 = r0.readString()
            kotlin.jvm.internal.Intrinsics.c(r12)
            java.lang.String r13 = r0.readString()
            java.lang.String r14 = r0.readString()
            java.lang.Class<android.os.Bundle> r1 = android.os.Bundle.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r0.readParcelable(r1)
            r15 = r1
            android.os.Bundle r15 = (android.os.Bundle) r15
            int r16 = r0.readInt()
            java.lang.String r1 = r0.readString()
            if (r1 != 0) goto L58
            java.lang.String r1 = ""
        L58:
            r17 = r1
            java.lang.String r18 = r0.readString()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Class<com.vk.silentauth.SilentTokenProviderInfo> r2 = com.vk.silentauth.SilentTokenProviderInfo.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            r0.readList(r1, r2)
            kotlin.Unit r2 = kotlin.Unit.f27331a
            java.lang.Class<com.vk.dto.common.id.UserId> r2 = com.vk.dto.common.id.UserId.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r0.readParcelable(r2)
            r20 = r2
            com.vk.dto.common.id.UserId r20 = (com.vk.dto.common.id.UserId) r20
            int r21 = r0.readInt()
            r2 = r22
            r19 = r1
            r2.<init>(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.silentauth.SilentAuthInfo.<init>(android.os.Parcel):void");
    }
}
