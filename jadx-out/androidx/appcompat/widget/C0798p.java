package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0798p {

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f8245c = {android.R.attr.indeterminateDrawable, android.R.attr.progressDrawable};

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.ProgressBar f8246a;

    /* renamed from: b, reason: collision with root package name */
    private android.graphics.Bitmap f8247b;

    /* renamed from: androidx.appcompat.widget.p$a */
    private static class a {
        public static void a(android.graphics.drawable.LayerDrawable layerDrawable, android.graphics.drawable.LayerDrawable layerDrawable2, int i9) {
            layerDrawable2.setLayerGravity(i9, layerDrawable.getLayerGravity(i9));
            layerDrawable2.setLayerWidth(i9, layerDrawable.getLayerWidth(i9));
            layerDrawable2.setLayerHeight(i9, layerDrawable.getLayerHeight(i9));
            layerDrawable2.setLayerInsetLeft(i9, layerDrawable.getLayerInsetLeft(i9));
            layerDrawable2.setLayerInsetRight(i9, layerDrawable.getLayerInsetRight(i9));
            layerDrawable2.setLayerInsetTop(i9, layerDrawable.getLayerInsetTop(i9));
            layerDrawable2.setLayerInsetBottom(i9, layerDrawable.getLayerInsetBottom(i9));
            layerDrawable2.setLayerInsetStart(i9, layerDrawable.getLayerInsetStart(i9));
            layerDrawable2.setLayerInsetEnd(i9, layerDrawable.getLayerInsetEnd(i9));
        }
    }

    C0798p(android.widget.ProgressBar progressBar) {
        this.f8246a = progressBar;
    }

    private android.graphics.drawable.shapes.Shape a() {
        return new android.graphics.drawable.shapes.RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    private android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable drawable) {
        if (!(drawable instanceof android.graphics.drawable.AnimationDrawable)) {
            return drawable;
        }
        android.graphics.drawable.AnimationDrawable animationDrawable = (android.graphics.drawable.AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        android.graphics.drawable.AnimationDrawable animationDrawable2 = new android.graphics.drawable.AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i9 = 0; i9 < numberOfFrames; i9++) {
            android.graphics.drawable.Drawable d9 = d(animationDrawable.getFrame(i9), true);
            d9.setLevel(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
            animationDrawable2.addFrame(d9, animationDrawable.getDuration(i9));
        }
        animationDrawable2.setLevel(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
        return animationDrawable2;
    }

    android.graphics.Bitmap b() {
        return this.f8247b;
    }

    void c(android.util.AttributeSet attributeSet, int i9) {
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(this.f8246a.getContext(), attributeSet, f8245c, i9, 0);
        android.graphics.drawable.Drawable h9 = v9.h(0);
        if (h9 != null) {
            this.f8246a.setIndeterminateDrawable(e(h9));
        }
        android.graphics.drawable.Drawable h10 = v9.h(1);
        if (h10 != null) {
            this.f8246a.setProgressDrawable(d(h10, false));
        }
        v9.x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    android.graphics.drawable.Drawable d(android.graphics.drawable.Drawable drawable, boolean z9) {
        if (drawable instanceof N.f) {
            N.f fVar = (N.f) drawable;
            android.graphics.drawable.Drawable b9 = fVar.b();
            if (b9 != null) {
                fVar.a(d(b9, z9));
                return drawable;
            }
        } else {
            if (drawable instanceof android.graphics.drawable.LayerDrawable) {
                android.graphics.drawable.LayerDrawable layerDrawable = (android.graphics.drawable.LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                android.graphics.drawable.Drawable[] drawableArr = new android.graphics.drawable.Drawable[numberOfLayers];
                for (int i9 = 0; i9 < numberOfLayers; i9++) {
                    int id = layerDrawable.getId(i9);
                    drawableArr[i9] = d(layerDrawable.getDrawable(i9), id == 16908301 || id == 16908303);
                }
                android.graphics.drawable.LayerDrawable layerDrawable2 = new android.graphics.drawable.LayerDrawable(drawableArr);
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    layerDrawable2.setId(i10, layerDrawable.getId(i10));
                    if (android.os.Build.VERSION.SDK_INT >= 23) {
                        androidx.appcompat.widget.C0798p.a.a(layerDrawable, layerDrawable2, i10);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof android.graphics.drawable.BitmapDrawable) {
                android.graphics.drawable.BitmapDrawable bitmapDrawable = (android.graphics.drawable.BitmapDrawable) drawable;
                android.graphics.Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f8247b == null) {
                    this.f8247b = bitmap;
                }
                android.graphics.drawable.ShapeDrawable shapeDrawable = new android.graphics.drawable.ShapeDrawable(a());
                shapeDrawable.getPaint().setShader(new android.graphics.BitmapShader(bitmap, android.graphics.Shader.TileMode.REPEAT, android.graphics.Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z9 ? new android.graphics.drawable.ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
