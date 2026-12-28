package com.facebook.gamingservices.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ContextCreateContent implements com.facebook.share.model.ShareModel {

    @org.jetbrains.annotations.NotNull
    public static final com.facebook.gamingservices.model.ContextCreateContent.a CREATOR = new com.facebook.gamingservices.model.ContextCreateContent.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14241a;

    public static final class a implements android.os.Parcelable.Creator {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.gamingservices.model.ContextCreateContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.gamingservices.model.ContextCreateContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.gamingservices.model.ContextCreateContent[] newArray(int i9) {
            return new com.facebook.gamingservices.model.ContextCreateContent[i9];
        }

        private a() {
        }
    }

    public ContextCreateContent(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14241a = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f14241a);
    }
}
