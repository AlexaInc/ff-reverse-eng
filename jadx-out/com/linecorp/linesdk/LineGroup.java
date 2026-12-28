package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineGroup implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineGroup> CREATOR = new com.linecorp.linesdk.LineGroup.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22553a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22554b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f22555c;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineGroup createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineGroup(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineGroup[] newArray(int i9) {
            return new com.linecorp.linesdk.LineGroup[i9];
        }
    }

    /* synthetic */ LineGroup(android.os.Parcel parcel, com.linecorp.linesdk.LineGroup.a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.linecorp.linesdk.LineGroup lineGroup = (com.linecorp.linesdk.LineGroup) obj;
        if (!this.f22553a.equals(lineGroup.f22553a) || !this.f22554b.equals(lineGroup.f22554b)) {
            return false;
        }
        android.net.Uri uri = this.f22555c;
        android.net.Uri uri2 = lineGroup.f22555c;
        return uri == null ? uri2 == null : uri.equals(uri2);
    }

    public int hashCode() {
        int hashCode = ((this.f22553a.hashCode() * 31) + this.f22554b.hashCode()) * 31;
        android.net.Uri uri = this.f22555c;
        return hashCode + (uri != null ? uri.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "LineProfile{groupName='" + this.f22554b + "', groupId='" + this.f22553a + "', pictureUrl='" + this.f22555c + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22553a);
        parcel.writeString(this.f22554b);
        parcel.writeParcelable(this.f22555c, i9);
    }

    public LineGroup(java.lang.String str, java.lang.String str2, android.net.Uri uri) {
        this.f22553a = str;
        this.f22554b = str2;
        this.f22555c = uri;
    }

    private LineGroup(android.os.Parcel parcel) {
        this.f22553a = parcel.readString();
        this.f22554b = parcel.readString();
        this.f22555c = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
    }
}
