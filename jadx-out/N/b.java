package N;

/* loaded from: /home/user/ff_apk/classes.dex */
class b extends N.c {
    protected b(android.content.res.Resources resources, android.graphics.Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // N.c
    void c(int i9, int i10, int i11, android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.view.Gravity.apply(i9, i10, i11, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(android.graphics.Outline outline) {
        h();
        outline.setRoundRect(this.f2688h, b());
    }
}
