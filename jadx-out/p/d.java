package p;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends p.b {

    /* renamed from: v, reason: collision with root package name */
    private p.d.a f30111v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f30112w;

    static class a extends p.b.d {

        /* renamed from: J, reason: collision with root package name */
        int[][] f30113J;

        a(p.d.a aVar, p.d dVar, android.content.res.Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.f30113J = aVar.f30113J;
            } else {
                this.f30113J = new int[f()][];
            }
        }

        int A(int[] iArr) {
            int[][] iArr2 = this.f30113J;
            int h9 = h();
            for (int i9 = 0; i9 < h9; i9++) {
                if (android.util.StateSet.stateSetMatches(iArr2[i9], iArr)) {
                    return i9;
                }
            }
            return -1;
        }

        @Override // p.b.d
        public void o(int i9, int i10) {
            super.o(i9, i10);
            int[][] iArr = new int[i10][];
            java.lang.System.arraycopy(this.f30113J, 0, iArr, 0, i9);
            this.f30113J = iArr;
        }

        @Override // p.b.d
        abstract void r();

        int z(int[] iArr, android.graphics.drawable.Drawable drawable) {
            int a9 = a(drawable);
            this.f30113J[a9] = iArr;
            return a9;
        }
    }

    d(p.d.a aVar) {
        if (aVar != null) {
            h(aVar);
        }
    }

    @Override // p.b, android.graphics.drawable.Drawable
    public void applyTheme(android.content.res.Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // p.b
    void h(p.b.d dVar) {
        super.h(dVar);
        if (dVar instanceof p.d.a) {
            this.f30111v = (p.d.a) dVar;
        }
    }

    int[] j(android.util.AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i9 = 0;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i10);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i11 = i9 + 1;
                if (!attributeSet.getAttributeBooleanValue(i10, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i9] = attributeNameResource;
                i9 = i11;
            }
        }
        return android.util.StateSet.trimStateSet(iArr, i9);
    }

    @Override // p.b, android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable mutate() {
        if (!this.f30112w && super.mutate() == this) {
            this.f30111v.r();
            this.f30112w = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected abstract boolean onStateChange(int[] iArr);
}
