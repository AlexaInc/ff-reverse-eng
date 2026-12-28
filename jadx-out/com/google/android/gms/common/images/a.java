package com.google.android.gms.common.images;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final android.net.Uri f15873a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.res.AssetFileDescriptor f15874b;

    public a(com.google.android.gms.common.images.ImageManager imageManager, android.net.Uri uri, android.content.res.AssetFileDescriptor assetFileDescriptor) {
        this.f15873a = uri;
        this.f15874b = assetFileDescriptor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z9;
        android.graphics.Bitmap bitmap;
        z3.AbstractC3510b.b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        android.content.res.AssetFileDescriptor assetFileDescriptor = this.f15874b;
        android.graphics.Bitmap bitmap2 = null;
        if (assetFileDescriptor != null) {
            try {
                java.io.FileInputStream createInputStream = assetFileDescriptor.createInputStream();
                if (createInputStream != null) {
                    try {
                        bitmap2 = android.graphics.BitmapFactory.decodeStream(createInputStream);
                    } finally {
                    }
                }
                if (createInputStream != null) {
                    createInputStream.close();
                }
            } catch (java.io.IOException | java.lang.OutOfMemoryError e9) {
                android.util.Log.e("ImageManager", "Error loading bitmap for uri: ".concat(java.lang.String.valueOf(this.f15873a)), e9);
                z9 = e9 instanceof java.lang.OutOfMemoryError;
                bitmap = bitmap2;
            }
        }
        bitmap = bitmap2;
        z9 = false;
        java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        com.google.android.gms.common.images.ImageManager.b(null).post(new com.google.android.gms.common.images.b(null, this.f15873a, bitmap, z9, countDownLatch));
        try {
            countDownLatch.await();
        } catch (java.lang.InterruptedException unused) {
            android.util.Log.w("ImageManager", "Latch interrupted while posting ".concat(java.lang.String.valueOf(this.f15873a)));
        }
    }
}
