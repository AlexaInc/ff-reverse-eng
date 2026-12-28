package com.google.android.gms.common.images;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class ImageManager {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f15865a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.HashSet f15866b = new java.util.HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.android.gms.common.annotation.KeepName
    final class ImageReceiver extends android.os.ResultReceiver {

        /* renamed from: a, reason: collision with root package name */
        private final android.net.Uri f15867a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.ArrayList f15868b;

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i9, android.os.Bundle bundle) {
            android.os.ParcelFileDescriptor parcelFileDescriptor = (android.os.ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor");
            com.google.android.gms.common.images.ImageManager.h(null).execute(new com.google.android.gms.common.images.a(null, this.f15867a, parcelFileDescriptor != null ? new android.content.res.AssetFileDescriptor(parcelFileDescriptor, bundle.getLong("assetFdStartOffset", 0L), bundle.getLong("assetFdLength", -1L)) : null));
        }
    }

    static /* bridge */ /* synthetic */ android.content.Context a(com.google.android.gms.common.images.ImageManager imageManager) {
        throw null;
    }

    static /* bridge */ /* synthetic */ android.os.Handler b(com.google.android.gms.common.images.ImageManager imageManager) {
        throw null;
    }

    static /* bridge */ /* synthetic */ d4.e c(com.google.android.gms.common.images.ImageManager imageManager) {
        throw null;
    }

    static /* bridge */ /* synthetic */ java.util.Map f(com.google.android.gms.common.images.ImageManager imageManager) {
        throw null;
    }

    static /* bridge */ /* synthetic */ java.util.Map g(com.google.android.gms.common.images.ImageManager imageManager) {
        throw null;
    }

    static /* bridge */ /* synthetic */ java.util.concurrent.ExecutorService h(com.google.android.gms.common.images.ImageManager imageManager) {
        throw null;
    }
}
