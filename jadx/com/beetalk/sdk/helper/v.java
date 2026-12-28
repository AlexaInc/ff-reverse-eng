package com.beetalk.sdk.helper;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.widget.ImageView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class v extends AsyncTask<String, Void, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private Uri f10311a;

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f10312b;

    /* renamed from: c, reason: collision with root package name */
    private final Drawable f10313c;

    /* renamed from: d, reason: collision with root package name */
    private final C0716n f10314d;

    /* renamed from: e, reason: collision with root package name */
    private final float f10315e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f10316f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f10317g;

    public static a b(Uri uri) {
        return new a(uri);
    }

    public static a c(String str) {
        return new a(str);
    }

    private Bitmap e(String str, String str2) {
        Bitmap bitmap = null;
        try {
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    return BitmapFactory.decodeFile(str2);
                }
                Uri uri = this.f10311a;
                if (uri != null) {
                    return com.beetalk.sdk.plugin.impl.vk.l.f(uri);
                }
                return null;
            }
            InputStream openStream = new URL(str).openStream();
            if (openStream != null) {
                try {
                    bitmap = BitmapFactory.decodeStream(openStream);
                } finally {
                }
            }
            if (openStream != null) {
                openStream.close();
            }
            return bitmap;
        } catch (IOException e5) {
            C0713k.b(e5);
            return bitmap;
        } catch (OutOfMemoryError unused) {
            C0713k.c("ImageLoader failed to load image: out of memory", new Object[0]);
            return bitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap doInBackground(String... strArr) {
        String uri;
        String str = strArr[0];
        String str2 = strArr[1];
        if (!TextUtils.isEmpty(str)) {
            uri = str;
        } else if (TextUtils.isEmpty(str2)) {
            Uri uri2 = this.f10311a;
            uri = uri2 != null ? uri2.toString() : "";
        } else {
            uri = str2;
        }
        if (TextUtils.isEmpty(uri)) {
            return null;
        }
        Bitmap d5 = this.f10317g ? this.f10314d.d(uri) : null;
        if (d5 == null) {
            d5 = e(str, str2);
        }
        if (d5 != null && this.f10317g) {
            this.f10314d.f(uri, d5, 172800);
        }
        return d5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        ImageView imageView = (ImageView) this.f10312b.get();
        if (imageView == null) {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
            return;
        }
        float f5 = this.f10315e;
        if (f5 > 0.0f) {
            imageView.setImageDrawable(x.b(bitmap, f5));
        } else if (this.f10316f) {
            imageView.setImageDrawable(x.a(bitmap));
        } else {
            imageView.setImageBitmap(bitmap);
        }
        this.f10312b.clear();
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        ImageView imageView = (ImageView) this.f10312b.get();
        if (imageView != null) {
            imageView.setImageDrawable(this.f10313c);
        }
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f10318a;

        /* renamed from: b, reason: collision with root package name */
        private String f10319b;

        /* renamed from: c, reason: collision with root package name */
        private int f10320c;

        /* renamed from: d, reason: collision with root package name */
        private Drawable f10321d;

        /* renamed from: e, reason: collision with root package name */
        private float f10322e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f10323f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f10324g;

        /* renamed from: h, reason: collision with root package name */
        private Uri f10325h;

        public void a(ImageView imageView) {
            if (imageView == null) {
                return;
            }
            (this.f10320c == 0 ? new v(imageView, this.f10321d, this.f10322e, this.f10325h, this.f10323f, this.f10324g) : new v(imageView, this.f10320c, this.f10322e, this.f10325h, this.f10323f, this.f10324g)).executeOnExecutor(c1.i.f9283i, this.f10318a, this.f10319b);
        }

        public a b(int i5) {
            this.f10320c = i5;
            return this;
        }

        public a c(boolean z5) {
            this.f10324g = z5;
            return this;
        }

        public a d() {
            this.f10323f = true;
            return this;
        }

        public a e(float f5) {
            this.f10322e = f5;
            return this;
        }

        private a(String str) {
            this.f10320c = 0;
            this.f10322e = 0.0f;
            this.f10323f = false;
            this.f10324g = true;
            this.f10318a = str;
        }

        private a(File file) {
            this.f10320c = 0;
            this.f10322e = 0.0f;
            this.f10323f = false;
            this.f10324g = true;
            this.f10319b = file.getAbsolutePath();
        }

        private a(Uri uri) {
            this.f10320c = 0;
            this.f10322e = 0.0f;
            this.f10323f = false;
            this.f10324g = true;
            this.f10325h = uri;
        }
    }

    private v(ImageView imageView, int i5, float f5, Uri uri, boolean z5, boolean z6) {
        this(imageView, androidx.core.content.b.f(imageView.getContext(), i5), f5, uri, z5, z6);
    }

    private v(ImageView imageView, Drawable drawable, float f5, Uri uri, boolean z5, boolean z6) {
        this.f10312b = new WeakReference(imageView);
        this.f10313c = drawable;
        this.f10314d = C0716n.a(imageView.getContext(), "cache_images");
        this.f10315e = f5;
        this.f10311a = uri;
        this.f10316f = z5;
        this.f10317g = z6;
    }
}
