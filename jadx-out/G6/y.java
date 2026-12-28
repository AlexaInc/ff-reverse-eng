package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class y extends android.view.View implements android.view.PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public android.graphics.Bitmap f1224a;

    public y(android.content.Context context) {
        super(context);
    }

    public final void a(android.view.SurfaceView surfaceView) {
        android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
        this.f1224a = createBitmap;
        android.view.PixelCopy.request(surfaceView, createBitmap, this, new android.os.Handler(android.os.Looper.getMainLooper()));
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i9) {
        if (i9 == 0) {
            setBackground(new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{new android.graphics.drawable.ColorDrawable(-16777216), new android.graphics.drawable.BitmapDrawable(getResources(), this.f1224a)}));
        }
    }
}
