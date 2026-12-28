package N;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    int f1599a;

    /* renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f1600b;

    /* renamed from: c, reason: collision with root package name */
    ColorStateList f1601c;

    /* renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f1602d;

    i(i iVar) {
        this.f1601c = null;
        this.f1602d = g.f1591g;
        if (iVar != null) {
            this.f1599a = iVar.f1599a;
            this.f1600b = iVar.f1600b;
            this.f1601c = iVar.f1601c;
            this.f1602d = iVar.f1602d;
        }
    }

    boolean a() {
        return this.f1600b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i5 = this.f1599a;
        Drawable.ConstantState constantState = this.f1600b;
        return i5 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new h(this, resources);
    }
}
