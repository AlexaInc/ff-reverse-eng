package com.vk.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDUser implements android.os.Parcelable {

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.vk.id.VKIDUser> CREATOR = new com.vk.id.VKIDUser.Creator();
    private final java.lang.String email;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String firstName;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String lastName;
    private final java.lang.String phone;
    private final java.lang.String photo100;
    private final java.lang.String photo200;
    private final java.lang.String photo50;

    @kotlin.Metadata
    public static final class Creator implements android.os.Parcelable.Creator<com.vk.id.VKIDUser> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.vk.id.VKIDUser createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.vk.id.VKIDUser(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.vk.id.VKIDUser[] newArray(int i9) {
            return new com.vk.id.VKIDUser[i9];
        }
    }

    public VKIDUser(@org.jetbrains.annotations.NotNull java.lang.String firstName, @org.jetbrains.annotations.NotNull java.lang.String lastName, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firstName, "firstName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lastName, "lastName");
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = str;
        this.photo50 = str2;
        this.photo100 = str3;
        this.photo200 = str4;
        this.email = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.vk.id.VKIDUser.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type com.vk.id.VKIDUser");
        com.vk.id.VKIDUser vKIDUser = (com.vk.id.VKIDUser) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.firstName, vKIDUser.firstName) && kotlin.jvm.internal.Intrinsics.a(this.lastName, vKIDUser.lastName) && kotlin.jvm.internal.Intrinsics.a(this.phone, vKIDUser.phone) && kotlin.jvm.internal.Intrinsics.a(this.photo50, vKIDUser.photo50) && kotlin.jvm.internal.Intrinsics.a(this.photo100, vKIDUser.photo100) && kotlin.jvm.internal.Intrinsics.a(this.photo200, vKIDUser.photo200) && kotlin.jvm.internal.Intrinsics.a(this.email, vKIDUser.email);
    }

    public int hashCode() {
        int hashCode = ((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31;
        java.lang.String str = this.phone;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        java.lang.String str2 = this.photo50;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        java.lang.String str3 = this.photo100;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        java.lang.String str4 = this.photo200;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        java.lang.String str5 = this.email;
        return hashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VKIDUser(firstName='" + this.firstName + "', lastName='" + this.lastName + "', phone=" + this.phone + ", photo50=" + this.photo50 + ", photo100=" + this.photo100 + ", photo200=" + this.photo200 + ", email=" + this.email + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@org.jetbrains.annotations.NotNull android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.phone);
        dest.writeString(this.photo50);
        dest.writeString(this.photo100);
        dest.writeString(this.photo200);
        dest.writeString(this.email);
    }

    public /* synthetic */ VKIDUser(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i9 & 4) != 0 ? null : str3, (i9 & 8) != 0 ? null : str4, (i9 & 16) != 0 ? null : str5, (i9 & 32) != 0 ? null : str6, (i9 & 64) != 0 ? null : str7);
    }
}
