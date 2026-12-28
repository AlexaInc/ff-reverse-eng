package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class ShareMedia<M extends com.facebook.share.model.ShareMedia<M, B>, B extends com.facebook.share.model.ShareMedia.a> implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f14590a;

    public static abstract class a {

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.share.model.ShareMedia.a.C0242a f14591b = new com.facebook.share.model.ShareMedia.a.C0242a(null);

        /* renamed from: a, reason: collision with root package name */
        private android.os.Bundle f14592a = new android.os.Bundle();

        /* renamed from: com.facebook.share.model.ShareMedia$a$a, reason: collision with other inner class name */
        public static final class C0242a {
            public /* synthetic */ C0242a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final java.util.List a(android.os.Parcel parcel) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
                android.os.Parcelable[] readParcelableArray = parcel.readParcelableArray(com.facebook.share.model.ShareMedia.class.getClassLoader());
                if (readParcelableArray == null) {
                    return kotlin.collections.CollectionsKt.k();
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                for (android.os.Parcelable parcelable : readParcelableArray) {
                    if (parcelable instanceof com.facebook.share.model.ShareMedia) {
                        arrayList.add(parcelable);
                    }
                }
                return arrayList;
            }

            private C0242a() {
            }
        }

        public final android.os.Bundle a() {
            return this.f14592a;
        }

        public com.facebook.share.model.ShareMedia.a b(com.facebook.share.model.ShareMedia shareMedia) {
            if (shareMedia != null) {
                return c(shareMedia.f14590a);
            }
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }

        public final com.facebook.share.model.ShareMedia.a c(android.os.Bundle parameters) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f14592a.putAll(parameters);
            kotlin.jvm.internal.Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final com.facebook.share.model.ShareMedia.b f14593a = new com.facebook.share.model.ShareMedia.b("PHOTO", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.share.model.ShareMedia.b f14594b = new com.facebook.share.model.ShareMedia.b("VIDEO", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ com.facebook.share.model.ShareMedia.b[] f14595c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f14596d;

        static {
            com.facebook.share.model.ShareMedia.b[] a9 = a();
            f14595c = a9;
            f14596d = y7.AbstractC3489b.a(a9);
        }

        private b(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.facebook.share.model.ShareMedia.b[] a() {
            return new com.facebook.share.model.ShareMedia.b[]{f14593a, f14594b};
        }

        public static com.facebook.share.model.ShareMedia.b valueOf(java.lang.String str) {
            return (com.facebook.share.model.ShareMedia.b) java.lang.Enum.valueOf(com.facebook.share.model.ShareMedia.b.class, str);
        }

        public static com.facebook.share.model.ShareMedia.b[] values() {
            return (com.facebook.share.model.ShareMedia.b[]) f14595c.clone();
        }
    }

    protected ShareMedia(com.facebook.share.model.ShareMedia.a builder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        this.f14590a = new android.os.Bundle(builder.a());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract com.facebook.share.model.ShareMedia.b l();

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeBundle(this.f14590a);
    }

    public ShareMedia(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        android.os.Bundle readBundle = parcel.readBundle(getClass().getClassLoader());
        this.f14590a = readBundle == null ? new android.os.Bundle() : readBundle;
    }
}
