package p;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import p.b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d extends b {

    /* renamed from: v, reason: collision with root package name */
    private a f22783v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f22784w;

    static class a extends b.d {

        /* renamed from: J, reason: collision with root package name */
        int[][] f22785J;

        a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.f22785J = aVar.f22785J;
            } else {
                this.f22785J = new int[f()][];
            }
        }

        int A(int[] iArr) {
            int[][] iArr2 = this.f22785J;
            int h5 = h();
            for (int i5 = 0; i5 < h5; i5++) {
                if (StateSet.stateSetMatches(iArr2[i5], iArr)) {
                    return i5;
                }
            }
            return -1;
        }

        @Override // p.b.d
        public void o(int i5, int i6) {
            super.o(i5, i6);
            int[][] iArr = new int[i6][];
            System.arraycopy(this.f22785J, 0, iArr, 0, i5);
            this.f22785J = iArr;
        }

        @Override // p.b.d
        abstract void r();

        int z(int[] iArr, Drawable drawable) {
            int a5 = a(drawable);
            this.f22785J[a5] = iArr;
            return a5;
        }
    }

    d(a aVar) {
        if (aVar != null) {
            h(aVar);
        }
    }

    @Override // p.b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // p.b
    void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof a) {
            this.f22783v = (a) dVar;
        }
    }

    int[] j(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i5 = 0;
        for (int i6 = 0; i6 < attributeCount; i6++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i6);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i7 = i5 + 1;
                if (!attributeSet.getAttributeBooleanValue(i6, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i5] = attributeNameResource;
                i5 = i7;
            }
        }
        return StateSet.trimStateSet(iArr, i5);
    }

    @Override // p.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f22784w && super.mutate() == this) {
            this.f22783v.r();
            this.f22784w = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected abstract boolean onStateChange(int[] iArr);
}
