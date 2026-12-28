package com.google.android.gms.common.images;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final android.net.Uri f15875a;

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Bitmap f15876b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.CountDownLatch f15877c;

    public b(com.google.android.gms.common.images.ImageManager imageManager, android.net.Uri uri, android.graphics.Bitmap bitmap, boolean z9, java.util.concurrent.CountDownLatch countDownLatch) {
        this.f15875a = uri;
        this.f15876b = bitmap;
        this.f15877c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        java.util.HashSet hashSet;
        java.util.ArrayList arrayList;
        z3.AbstractC3510b.a("OnBitmapLoadedRunnable must be executed in the main thread");
        com.google.android.gms.common.images.ImageManager.ImageReceiver imageReceiver = (com.google.android.gms.common.images.ImageManager.ImageReceiver) com.google.android.gms.common.images.ImageManager.g(null).remove(this.f15875a);
        if (imageReceiver != null) {
            arrayList = imageReceiver.f15868b;
            if (arrayList.size() > 0) {
                android.support.v4.media.session.b.a(arrayList.get(0));
                if (this.f15876b != null) {
                    com.google.android.gms.common.images.ImageManager.a(null);
                    throw null;
                }
                com.google.android.gms.common.images.ImageManager.f(null).put(this.f15875a, java.lang.Long.valueOf(android.os.SystemClock.elapsedRealtime()));
                com.google.android.gms.common.images.ImageManager.a(null);
                com.google.android.gms.common.images.ImageManager.c(null);
                throw null;
            }
        }
        this.f15877c.countDown();
        obj = com.google.android.gms.common.images.ImageManager.f15865a;
        synchronized (obj) {
            hashSet = com.google.android.gms.common.images.ImageManager.f15866b;
            hashSet.remove(this.f15875a);
        }
    }
}
