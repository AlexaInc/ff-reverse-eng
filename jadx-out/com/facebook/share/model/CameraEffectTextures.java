package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class CameraEffectTextures implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f14536a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.share.model.CameraEffectTextures.c f14535b = new com.facebook.share.model.CameraEffectTextures.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.CameraEffectTextures> CREATOR = new com.facebook.share.model.CameraEffectTextures.b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.os.Bundle f14537a = new android.os.Bundle();

        public com.facebook.share.model.CameraEffectTextures a() {
            return new com.facebook.share.model.CameraEffectTextures(this, null);
        }

        public final android.os.Bundle b() {
            return this.f14537a;
        }

        public final com.facebook.share.model.CameraEffectTextures.a c(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return d((com.facebook.share.model.CameraEffectTextures) parcel.readParcelable(com.facebook.share.model.CameraEffectTextures.class.getClassLoader()));
        }

        public com.facebook.share.model.CameraEffectTextures.a d(com.facebook.share.model.CameraEffectTextures cameraEffectTextures) {
            if (cameraEffectTextures != null) {
                this.f14537a.putAll(cameraEffectTextures.f14536a);
            }
            return this;
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.CameraEffectTextures createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.CameraEffectTextures(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.CameraEffectTextures[] newArray(int i9) {
            return new com.facebook.share.model.CameraEffectTextures[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ CameraEffectTextures(com.facebook.share.model.CameraEffectTextures.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final android.graphics.Bitmap l(java.lang.String str) {
        android.os.Bundle bundle = this.f14536a;
        java.lang.Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof android.graphics.Bitmap) {
            return (android.graphics.Bitmap) obj;
        }
        return null;
    }

    public final android.net.Uri m(java.lang.String str) {
        android.os.Bundle bundle = this.f14536a;
        java.lang.Object obj = bundle != null ? bundle.get(str) : null;
        if (obj instanceof android.net.Uri) {
            return (android.net.Uri) obj;
        }
        return null;
    }

    public final java.util.Set n() {
        android.os.Bundle bundle = this.f14536a;
        java.util.Set<java.lang.String> keySet = bundle != null ? bundle.keySet() : null;
        return keySet == null ? kotlin.collections.L.e() : keySet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeBundle(this.f14536a);
    }

    private CameraEffectTextures(com.facebook.share.model.CameraEffectTextures.a aVar) {
        this.f14536a = aVar.b();
    }

    public CameraEffectTextures(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14536a = parcel.readBundle(com.facebook.share.model.CameraEffectTextures.class.getClassLoader());
    }
}
