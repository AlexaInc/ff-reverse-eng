package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j extends androidx.constraintlayout.widget.c {

    /* renamed from: i, reason: collision with root package name */
    private boolean f8997i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8998j;

    public j(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.c
    protected void g(android.util.AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            android.content.res.TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8821a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == androidx.constraintlayout.widget.i.f8870h1) {
                    this.f8997i = true;
                } else if (index == androidx.constraintlayout.widget.i.f8919o1) {
                    this.f8998j = true;
                }
            }
        }
    }

    public abstract void n(G.l lVar, int i9, int i10);

    @Override // androidx.constraintlayout.widget.c, android.view.View
    public void onAttachedToWindow() {
        android.view.ViewParent parent;
        super.onAttachedToWindow();
        if ((this.f8997i || this.f8998j) && (parent = getParent()) != null && (parent instanceof androidx.constraintlayout.widget.ConstraintLayout)) {
            androidx.constraintlayout.widget.ConstraintLayout constraintLayout = (androidx.constraintlayout.widget.ConstraintLayout) parent;
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i9 = 0; i9 < this.f8540b; i9++) {
                android.view.View h9 = constraintLayout.h(this.f8539a[i9]);
                if (h9 != null) {
                    if (this.f8997i) {
                        h9.setVisibility(visibility);
                    }
                    if (this.f8998j && elevation > 0.0f) {
                        h9.setTranslationZ(h9.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        c();
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        c();
    }
}
