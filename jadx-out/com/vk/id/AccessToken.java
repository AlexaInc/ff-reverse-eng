package com.vk.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AccessToken implements android.os.Parcelable {

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.vk.id.AccessToken> CREATOR = new com.vk.id.AccessToken.Creator();
    private final long expireTime;
    private final java.lang.String idToken;
    private final java.util.Set<java.lang.String> scopes;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String token;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.VKIDUser userData;
    private final long userID;

    @kotlin.Metadata
    public static final class Creator implements android.os.Parcelable.Creator<com.vk.id.AccessToken> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.vk.id.AccessToken createFromParcel(android.os.Parcel parcel) {
            java.util.LinkedHashSet linkedHashSet;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            java.lang.String readString = parcel.readString();
            java.lang.String readString2 = parcel.readString();
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            com.vk.id.VKIDUser createFromParcel = com.vk.id.VKIDUser.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                linkedHashSet = null;
            } else {
                int readInt = parcel.readInt();
                java.util.LinkedHashSet linkedHashSet2 = new java.util.LinkedHashSet(readInt);
                for (int i9 = 0; i9 != readInt; i9++) {
                    linkedHashSet2.add(parcel.readString());
                }
                linkedHashSet = linkedHashSet2;
            }
            return new com.vk.id.AccessToken(readString, readString2, readLong, readLong2, createFromParcel, linkedHashSet);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.vk.id.AccessToken[] newArray(int i9) {
            return new com.vk.id.AccessToken[i9];
        }
    }

    public AccessToken(@org.jetbrains.annotations.NotNull java.lang.String token, java.lang.String str, long j9, long j10, @org.jetbrains.annotations.NotNull com.vk.id.VKIDUser userData, java.util.Set<java.lang.String> set) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userData, "userData");
        this.token = token;
        this.idToken = str;
        this.userID = j9;
        this.expireTime = j10;
        this.userData = userData;
        this.scopes = set;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.vk.id.AccessToken.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type com.vk.id.AccessToken");
        com.vk.id.AccessToken accessToken = (com.vk.id.AccessToken) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.token, accessToken.token) && this.userID == accessToken.userID && this.expireTime == accessToken.expireTime && kotlin.jvm.internal.Intrinsics.a(this.userData, accessToken.userData);
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final java.lang.String getIdToken() {
        return this.idToken;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getToken() {
        return this.token;
    }

    public final long getUserID() {
        return this.userID;
    }

    public int hashCode() {
        return (((((this.token.hashCode() * 31) + Y0.u.a(this.userID)) * 31) + Y0.u.a(this.expireTime)) * 31) + this.userData.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@org.jetbrains.annotations.NotNull android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.token);
        dest.writeString(this.idToken);
        dest.writeLong(this.userID);
        dest.writeLong(this.expireTime);
        this.userData.writeToParcel(dest, i9);
        java.util.Set<java.lang.String> set = this.scopes;
        if (set == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(set.size());
        java.util.Iterator<java.lang.String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
    }
}
