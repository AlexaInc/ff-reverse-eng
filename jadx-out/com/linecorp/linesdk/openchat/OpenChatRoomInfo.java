package com.linecorp.linesdk.openchat;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class OpenChatRoomInfo implements android.os.Parcelable {

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.openchat.OpenChatRoomInfo> CREATOR = new com.linecorp.linesdk.openchat.OpenChatRoomInfo.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22697a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22698b;

    public static final class a implements android.os.Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.linecorp.linesdk.openchat.OpenChatRoomInfo createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.linecorp.linesdk.openchat.OpenChatRoomInfo(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final com.linecorp.linesdk.openchat.OpenChatRoomInfo[] newArray(int i9) {
            return new com.linecorp.linesdk.openchat.OpenChatRoomInfo[i9];
        }
    }

    public OpenChatRoomInfo(java.lang.String roomId, java.lang.String landingPageUrl) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(roomId, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(landingPageUrl, "landingPageUrl");
        this.f22697a = roomId;
        this.f22698b = landingPageUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.linecorp.linesdk.openchat.OpenChatRoomInfo)) {
            return false;
        }
        com.linecorp.linesdk.openchat.OpenChatRoomInfo openChatRoomInfo = (com.linecorp.linesdk.openchat.OpenChatRoomInfo) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f22697a, openChatRoomInfo.f22697a) && kotlin.jvm.internal.Intrinsics.a(this.f22698b, openChatRoomInfo.f22698b);
    }

    public int hashCode() {
        return (this.f22697a.hashCode() * 31) + this.f22698b.hashCode();
    }

    public java.lang.String toString() {
        return "OpenChatRoomInfo(roomId=" + this.f22697a + ", landingPageUrl=" + this.f22698b + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f22697a);
        out.writeString(this.f22698b);
    }
}
