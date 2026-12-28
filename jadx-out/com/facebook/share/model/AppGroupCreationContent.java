package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AppGroupCreationContent implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14525a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f14526b;

    /* renamed from: c, reason: collision with root package name */
    private final com.facebook.share.model.AppGroupCreationContent.a f14527c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.facebook.share.model.AppGroupCreationContent.c f14524d = new com.facebook.share.model.AppGroupCreationContent.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.AppGroupCreationContent> CREATOR = new com.facebook.share.model.AppGroupCreationContent.b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final com.facebook.share.model.AppGroupCreationContent.a f14528a = new com.facebook.share.model.AppGroupCreationContent.a("Open", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.share.model.AppGroupCreationContent.a f14529b = new com.facebook.share.model.AppGroupCreationContent.a("Closed", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ com.facebook.share.model.AppGroupCreationContent.a[] f14530c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f14531d;

        static {
            com.facebook.share.model.AppGroupCreationContent.a[] a9 = a();
            f14530c = a9;
            f14531d = y7.AbstractC3489b.a(a9);
        }

        private a(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.facebook.share.model.AppGroupCreationContent.a[] a() {
            return new com.facebook.share.model.AppGroupCreationContent.a[]{f14528a, f14529b};
        }

        public static com.facebook.share.model.AppGroupCreationContent.a valueOf(java.lang.String str) {
            return (com.facebook.share.model.AppGroupCreationContent.a) java.lang.Enum.valueOf(com.facebook.share.model.AppGroupCreationContent.a.class, str);
        }

        public static com.facebook.share.model.AppGroupCreationContent.a[] values() {
            return (com.facebook.share.model.AppGroupCreationContent.a[]) f14530c.clone();
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.AppGroupCreationContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.AppGroupCreationContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.AppGroupCreationContent[] newArray(int i9) {
            return new com.facebook.share.model.AppGroupCreationContent[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public AppGroupCreationContent(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14525a = parcel.readString();
        this.f14526b = parcel.readString();
        this.f14527c = (com.facebook.share.model.AppGroupCreationContent.a) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f14525a);
        out.writeString(this.f14526b);
        out.writeSerializable(this.f14527c);
    }
}
