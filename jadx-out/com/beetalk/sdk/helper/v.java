package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class v extends android.os.AsyncTask<java.lang.String, java.lang.Void, android.graphics.Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private android.net.Uri f13394a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.ref.WeakReference f13395b;

    /* renamed from: c, reason: collision with root package name */
    private final android.graphics.drawable.Drawable f13396c;

    /* renamed from: d, reason: collision with root package name */
    private final com.beetalk.sdk.helper.C1076n f13397d;

    /* renamed from: e, reason: collision with root package name */
    private final float f13398e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f13399f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13400g;

    public static com.beetalk.sdk.helper.v.a b(android.net.Uri uri) {
        return new com.beetalk.sdk.helper.v.a(uri);
    }

    public static com.beetalk.sdk.helper.v.a c(java.lang.String str) {
        return new com.beetalk.sdk.helper.v.a(str);
    }

    private android.graphics.Bitmap e(java.lang.String str, java.lang.String str2) {
        android.graphics.Bitmap bitmap = null;
        try {
            if (android.text.TextUtils.isEmpty(str)) {
                if (!android.text.TextUtils.isEmpty(str2)) {
                    return android.graphics.BitmapFactory.decodeFile(str2);
                }
                android.net.Uri uri = this.f13394a;
                if (uri != null) {
                    return com.beetalk.sdk.plugin.impl.vk.l.f(uri);
                }
                return null;
            }
            java.io.InputStream openStream = new java.net.URL(str).openStream();
            if (openStream != null) {
                try {
                    bitmap = android.graphics.BitmapFactory.decodeStream(openStream);
                } finally {
                }
            }
            if (openStream != null) {
                openStream.close();
            }
            return bitmap;
        } catch (java.io.IOException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return bitmap;
        } catch (java.lang.OutOfMemoryError unused) {
            com.beetalk.sdk.helper.C1073k.c("ImageLoader failed to load image: out of memory", new java.lang.Object[0]);
            return bitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public android.graphics.Bitmap doInBackground(java.lang.String... strArr) {
        java.lang.String uri;
        java.lang.String str = strArr[0];
        java.lang.String str2 = strArr[1];
        if (!android.text.TextUtils.isEmpty(str)) {
            uri = str;
        } else if (android.text.TextUtils.isEmpty(str2)) {
            android.net.Uri uri2 = this.f13394a;
            uri = uri2 != null ? uri2.toString() : "";
        } else {
            uri = str2;
        }
        if (android.text.TextUtils.isEmpty(uri)) {
            return null;
        }
        android.graphics.Bitmap d9 = this.f13400g ? this.f13397d.d(uri) : null;
        if (d9 == null) {
            d9 = e(str, str2);
        }
        if (d9 != null && this.f13400g) {
            this.f13397d.f(uri, d9, 172800);
        }
        return d9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(android.graphics.Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        android.widget.ImageView imageView = (android.widget.ImageView) this.f13395b.get();
        if (imageView == null) {
            if (bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
            return;
        }
        float f9 = this.f13398e;
        if (f9 > 0.0f) {
            imageView.setImageDrawable(com.beetalk.sdk.helper.x.b(bitmap, f9));
        } else if (this.f13399f) {
            imageView.setImageDrawable(com.beetalk.sdk.helper.x.a(bitmap));
        } else {
            imageView.setImageBitmap(bitmap);
        }
        this.f13395b.clear();
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        android.widget.ImageView imageView = (android.widget.ImageView) this.f13395b.get();
        if (imageView != null) {
            imageView.setImageDrawable(this.f13396c);
        }
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f13401a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f13402b;

        /* renamed from: c, reason: collision with root package name */
        private int f13403c;

        /* renamed from: d, reason: collision with root package name */
        private android.graphics.drawable.Drawable f13404d;

        /* renamed from: e, reason: collision with root package name */
        private float f13405e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f13406f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f13407g;

        /* renamed from: h, reason: collision with root package name */
        private android.net.Uri f13408h;

        public void a(android.widget.ImageView imageView) {
            if (imageView == null) {
                return;
            }
            (this.f13403c == 0 ? new com.beetalk.sdk.helper.v(imageView, this.f13404d, this.f13405e, this.f13408h, this.f13406f, this.f13407g) : new com.beetalk.sdk.helper.v(imageView, this.f13403c, this.f13405e, this.f13408h, this.f13406f, this.f13407g)).executeOnExecutor(c1.i.f12275i, this.f13401a, this.f13402b);
        }

        public com.beetalk.sdk.helper.v.a b(int i9) {
            this.f13403c = i9;
            return this;
        }

        public com.beetalk.sdk.helper.v.a c(boolean z9) {
            this.f13407g = z9;
            return this;
        }

        public com.beetalk.sdk.helper.v.a d() {
            this.f13406f = true;
            return this;
        }

        public com.beetalk.sdk.helper.v.a e(float f9) {
            this.f13405e = f9;
            return this;
        }

        private a(java.lang.String str) {
            this.f13403c = 0;
            this.f13405e = 0.0f;
            this.f13406f = false;
            this.f13407g = true;
            this.f13401a = str;
        }

        private a(java.io.File file) {
            this.f13403c = 0;
            this.f13405e = 0.0f;
            this.f13406f = false;
            this.f13407g = true;
            this.f13402b = file.getAbsolutePath();
        }

        private a(android.net.Uri uri) {
            this.f13403c = 0;
            this.f13405e = 0.0f;
            this.f13406f = false;
            this.f13407g = true;
            this.f13408h = uri;
        }
    }

    private v(android.widget.ImageView imageView, int i9, float f9, android.net.Uri uri, boolean z9, boolean z10) {
        this(imageView, androidx.core.content.b.f(imageView.getContext(), i9), f9, uri, z9, z10);
    }

    private v(android.widget.ImageView imageView, android.graphics.drawable.Drawable drawable, float f9, android.net.Uri uri, boolean z9, boolean z10) {
        this.f13395b = new java.lang.ref.WeakReference(imageView);
        this.f13396c = drawable;
        this.f13397d = com.beetalk.sdk.helper.C1076n.a(imageView.getContext(), "cache_images");
        this.f13398e = f9;
        this.f13394a = uri;
        this.f13399f = z9;
        this.f13400g = z10;
    }
}
