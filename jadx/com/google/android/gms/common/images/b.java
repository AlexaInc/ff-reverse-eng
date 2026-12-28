package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import z3.AbstractC2537b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f12792a;

    /* renamed from: b, reason: collision with root package name */
    private final Bitmap f12793b;

    /* renamed from: c, reason: collision with root package name */
    private final CountDownLatch f12794c;

    public b(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z5, CountDownLatch countDownLatch) {
        this.f12792a = uri;
        this.f12793b = bitmap;
        this.f12794c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        HashSet hashSet;
        ArrayList arrayList;
        AbstractC2537b.a("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.g(null).remove(this.f12792a);
        if (imageReceiver != null) {
            arrayList = imageReceiver.f12785b;
            if (arrayList.size() > 0) {
                android.support.v4.media.session.b.a(arrayList.get(0));
                if (this.f12793b != null) {
                    ImageManager.a(null);
                    throw null;
                }
                ImageManager.f(null).put(this.f12792a, Long.valueOf(SystemClock.elapsedRealtime()));
                ImageManager.a(null);
                ImageManager.c(null);
                throw null;
            }
        }
        this.f12794c.countDown();
        obj = ImageManager.f12782a;
        synchronized (obj) {
            hashSet = ImageManager.f12783b;
            hashSet.remove(this.f12792a);
        }
    }
}
