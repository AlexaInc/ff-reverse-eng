package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class CameraEffectArguments implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f14533a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.share.model.CameraEffectArguments.c f14532b = new com.facebook.share.model.CameraEffectArguments.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.CameraEffectArguments> CREATOR = new com.facebook.share.model.CameraEffectArguments.b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.os.Bundle f14534a = new android.os.Bundle();

        public com.facebook.share.model.CameraEffectArguments a() {
            return new com.facebook.share.model.CameraEffectArguments(this, null);
        }

        public final android.os.Bundle b() {
            return this.f14534a;
        }

        public final com.facebook.share.model.CameraEffectArguments.a c(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return d((com.facebook.share.model.CameraEffectArguments) parcel.readParcelable(com.facebook.share.model.CameraEffectArguments.class.getClassLoader()));
        }

        public com.facebook.share.model.CameraEffectArguments.a d(com.facebook.share.model.CameraEffectArguments cameraEffectArguments) {
            if (cameraEffectArguments != null) {
                this.f14534a.putAll(cameraEffectArguments.f14533a);
            }
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.CameraEffectArguments createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.CameraEffectArguments(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.CameraEffectArguments[] newArray(int i9) {
            return new com.facebook.share.model.CameraEffectArguments[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ CameraEffectArguments(com.facebook.share.model.CameraEffectArguments.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.Object l(java.lang.String str) {
        android.os.Bundle bundle = this.f14533a;
        if (bundle != null) {
            return bundle.get(str);
        }
        return null;
    }

    public final java.util.Set m() {
        android.os.Bundle bundle = this.f14533a;
        java.util.Set<java.lang.String> keySet = bundle != null ? bundle.keySet() : null;
        return keySet == null ? kotlin.collections.L.e() : keySet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeBundle(this.f14533a);
    }

    private CameraEffectArguments(com.facebook.share.model.CameraEffectArguments.a aVar) {
        this.f14533a = aVar.b();
    }

    public CameraEffectArguments(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14533a = parcel.readBundle(com.facebook.share.model.CameraEffectArguments.class.getClassLoader());
    }
}
