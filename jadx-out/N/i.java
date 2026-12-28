package N;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i extends android.graphics.drawable.Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    int f2702a;

    /* renamed from: b, reason: collision with root package name */
    android.graphics.drawable.Drawable.ConstantState f2703b;

    /* renamed from: c, reason: collision with root package name */
    android.content.res.ColorStateList f2704c;

    /* renamed from: d, reason: collision with root package name */
    android.graphics.PorterDuff.Mode f2705d;

    i(N.i iVar) {
        this.f2704c = null;
        this.f2705d = N.g.f2694g;
        if (iVar != null) {
            this.f2702a = iVar.f2702a;
            this.f2703b = iVar.f2703b;
            this.f2704c = iVar.f2704c;
            this.f2705d = iVar.f2705d;
        }
    }

    boolean a() {
        return this.f2703b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i9 = this.f2702a;
        android.graphics.drawable.Drawable.ConstantState constantState = this.f2703b;
        return i9 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public android.graphics.drawable.Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
        return new N.h(this, resources);
    }
}
