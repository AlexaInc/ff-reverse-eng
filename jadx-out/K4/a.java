package K4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends android.graphics.drawable.Drawable implements M4.n, N.e {

    /* renamed from: a, reason: collision with root package name */
    private K4.a.b f1958a;

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public K4.a mutate() {
        this.f1958a = new K4.a.b(this.f1958a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        K4.a.b bVar = this.f1958a;
        if (bVar.f1960b) {
            bVar.f1959a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable.ConstantState getConstantState() {
        return this.f1958a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f1958a.f1959a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        super.onBoundsChange(rect);
        this.f1958a.f1959a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f1958a.f1959a.setState(iArr)) {
            onStateChange = true;
        }
        boolean f9 = K4.b.f(iArr);
        K4.a.b bVar = this.f1958a;
        if (bVar.f1960b == f9) {
            return onStateChange;
        }
        bVar.f1960b = f9;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        this.f1958a.f1959a.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        this.f1958a.f1959a.setColorFilter(colorFilter);
    }

    @Override // M4.n
    public void setShapeAppearanceModel(M4.k kVar) {
        this.f1958a.f1959a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i9) {
        this.f1958a.f1959a.setTint(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        this.f1958a.f1959a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f1958a.f1959a.setTintMode(mode);
    }

    public a(M4.k kVar) {
        this(new K4.a.b(new M4.g(kVar)));
    }

    static final class b extends android.graphics.drawable.Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        M4.g f1959a;

        /* renamed from: b, reason: collision with root package name */
        boolean f1960b;

        public b(M4.g gVar) {
            this.f1959a = gVar;
            this.f1960b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public K4.a newDrawable() {
            return new K4.a(new K4.a.b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(K4.a.b bVar) {
            this.f1959a = (M4.g) bVar.f1959a.getConstantState().newDrawable();
            this.f1960b = bVar.f1960b;
        }
    }

    private a(K4.a.b bVar) {
        this.f1958a = bVar;
    }
}
