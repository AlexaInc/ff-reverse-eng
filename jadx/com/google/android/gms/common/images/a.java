package com.google.android.gms.common.images;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import z3.AbstractC2537b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f12790a;

    /* renamed from: b, reason: collision with root package name */
    private final AssetFileDescriptor f12791b;

    public a(ImageManager imageManager, Uri uri, AssetFileDescriptor assetFileDescriptor) {
        this.f12790a = uri;
        this.f12791b = assetFileDescriptor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        Bitmap bitmap;
        AbstractC2537b.b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        AssetFileDescriptor assetFileDescriptor = this.f12791b;
        Bitmap bitmap2 = null;
        if (assetFileDescriptor != null) {
            try {
                FileInputStream createInputStream = assetFileDescriptor.createInputStream();
                if (createInputStream != null) {
                    try {
                        bitmap2 = BitmapFactory.decodeStream(createInputStream);
                    } finally {
                    }
                }
                if (createInputStream != null) {
                    createInputStream.close();
                }
            } catch (IOException | OutOfMemoryError e5) {
                Log.e("ImageManager", "Error loading bitmap for uri: ".concat(String.valueOf(this.f12790a)), e5);
                z5 = e5 instanceof OutOfMemoryError;
                bitmap = bitmap2;
            }
        }
        bitmap = bitmap2;
        z5 = false;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ImageManager.b(null).post(new b(null, this.f12790a, bitmap, z5, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Log.w("ImageManager", "Latch interrupted while posting ".concat(String.valueOf(this.f12790a)));
        }
    }
}
