package K4;

import M4.g;
import M4.k;
import M4.n;
import N.e;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends Drawable implements n, e {

    /* renamed from: a, reason: collision with root package name */
    private b f1170a;

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f1170a = new b(this.f1170a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f1170a;
        if (bVar.f1172b) {
            bVar.f1171a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f1170a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f1170a.f1171a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1170a.f1171a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f1170a.f1171a.setState(iArr)) {
            onStateChange = true;
        }
        boolean f5 = K4.b.f(iArr);
        b bVar = this.f1170a;
        if (bVar.f1172b == f5) {
            return onStateChange;
        }
        bVar.f1172b = f5;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        this.f1170a.f1171a.setAlpha(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1170a.f1171a.setColorFilter(colorFilter);
    }

    @Override // M4.n
    public void setShapeAppearanceModel(k kVar) {
        this.f1170a.f1171a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i5) {
        this.f1170a.f1171a.setTint(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1170a.f1171a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1170a.f1171a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    static final class b extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        g f1171a;

        /* renamed from: b, reason: collision with root package name */
        boolean f1172b;

        public b(g gVar) {
            this.f1171a = gVar;
            this.f1172b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f1171a = (g) bVar.f1171a.getConstantState().newDrawable();
            this.f1172b = bVar.f1172b;
        }
    }

    private a(b bVar) {
        this.f1170a = bVar;
    }
}
