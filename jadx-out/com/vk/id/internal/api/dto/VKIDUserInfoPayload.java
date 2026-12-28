package com.vk.id.internal.api.dto;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDUserInfoPayload {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String avatar;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String email;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String firstName;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String lastName;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String phone;

    public VKIDUserInfoPayload(@org.jetbrains.annotations.NotNull java.lang.String firstName, @org.jetbrains.annotations.NotNull java.lang.String lastName, @org.jetbrains.annotations.NotNull java.lang.String phone, @org.jetbrains.annotations.NotNull java.lang.String avatar, @org.jetbrains.annotations.NotNull java.lang.String email) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firstName, "firstName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lastName, "lastName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phone, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(avatar, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(email, "email");
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.avatar = avatar;
        this.email = email;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.internal.api.dto.VKIDUserInfoPayload)) {
            return false;
        }
        com.vk.id.internal.api.dto.VKIDUserInfoPayload vKIDUserInfoPayload = (com.vk.id.internal.api.dto.VKIDUserInfoPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.firstName, vKIDUserInfoPayload.firstName) && kotlin.jvm.internal.Intrinsics.a(this.lastName, vKIDUserInfoPayload.lastName) && kotlin.jvm.internal.Intrinsics.a(this.phone, vKIDUserInfoPayload.phone) && kotlin.jvm.internal.Intrinsics.a(this.avatar, vKIDUserInfoPayload.avatar) && kotlin.jvm.internal.Intrinsics.a(this.email, vKIDUserInfoPayload.email);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAvatar() {
        return this.avatar;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getEmail() {
        return this.email;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getFirstName() {
        return this.firstName;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getLastName() {
        return this.lastName;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        return (((((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.email.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VKIDUserInfoPayload(firstName=" + this.firstName + ", lastName=" + this.lastName + ", phone=" + this.phone + ", avatar=" + this.avatar + ", email=" + this.email + ")";
    }
}
