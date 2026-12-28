package com.facebook.gamingservices.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ContextChooseContent implements com.facebook.share.model.ShareModel {

    @org.jetbrains.annotations.NotNull
    public static final com.facebook.gamingservices.model.ContextChooseContent.a CREATOR = new com.facebook.gamingservices.model.ContextChooseContent.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f14238a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Integer f14239b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Integer f14240c;

    public static final class a implements android.os.Parcelable.Creator {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.gamingservices.model.ContextChooseContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.gamingservices.model.ContextChooseContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.gamingservices.model.ContextChooseContent[] newArray(int i9) {
            return new com.facebook.gamingservices.model.ContextChooseContent[i9];
        }

        private a() {
        }
    }

    public ContextChooseContent(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14238a = parcel.createStringArrayList();
        this.f14239b = java.lang.Integer.valueOf(parcel.readInt());
        this.f14240c = java.lang.Integer.valueOf(parcel.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeStringList(this.f14238a);
        java.lang.Integer num = this.f14239b;
        out.writeInt(num == null ? 0 : num.intValue());
        java.lang.Integer num2 = this.f14240c;
        out.writeInt(num2 != null ? num2.intValue() : 0);
    }
}
