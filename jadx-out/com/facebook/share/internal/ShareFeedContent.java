package com.facebook.share.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareFeedContent extends com.facebook.share.model.ShareContent<com.facebook.share.internal.ShareFeedContent, java.lang.Object> {

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f14517g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f14518h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f14519i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f14520j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f14521k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f14522l;

    /* renamed from: v, reason: collision with root package name */
    private final java.lang.String f14523v;

    /* renamed from: w, reason: collision with root package name */
    public static final com.facebook.share.internal.ShareFeedContent.b f14516w = new com.facebook.share.internal.ShareFeedContent.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.internal.ShareFeedContent> CREATOR = new com.facebook.share.internal.ShareFeedContent.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.internal.ShareFeedContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.internal.ShareFeedContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.internal.ShareFeedContent[] newArray(int i9) {
            return new com.facebook.share.internal.ShareFeedContent[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFeedContent(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14517g = parcel.readString();
        this.f14518h = parcel.readString();
        this.f14519i = parcel.readString();
        this.f14520j = parcel.readString();
        this.f14521k = parcel.readString();
        this.f14522l = parcel.readString();
        this.f14523v = parcel.readString();
    }

    public final java.lang.String B() {
        return this.f14522l;
    }

    public final java.lang.String C() {
        return this.f14517g;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String r() {
        return this.f14518h;
    }

    public final java.lang.String v() {
        return this.f14520j;
    }

    public final java.lang.String w() {
        return this.f14521k;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i9);
        out.writeString(this.f14517g);
        out.writeString(this.f14518h);
        out.writeString(this.f14519i);
        out.writeString(this.f14520j);
        out.writeString(this.f14521k);
        out.writeString(this.f14522l);
        out.writeString(this.f14523v);
    }

    public final java.lang.String y() {
        return this.f14519i;
    }

    public final java.lang.String z() {
        return this.f14523v;
    }
}
