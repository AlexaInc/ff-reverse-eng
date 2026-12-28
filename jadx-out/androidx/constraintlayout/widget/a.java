package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends androidx.constraintlayout.widget.c {

    /* renamed from: i, reason: collision with root package name */
    private int f8520i;

    /* renamed from: j, reason: collision with root package name */
    private int f8521j;

    /* renamed from: k, reason: collision with root package name */
    private G.a f8522k;

    public a(android.content.Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void o(G.e eVar, int i9, boolean z9) {
        this.f8521j = i9;
        if (z9) {
            int i10 = this.f8520i;
            if (i10 == 5) {
                this.f8521j = 1;
            } else if (i10 == 6) {
                this.f8521j = 0;
            }
        } else {
            int i11 = this.f8520i;
            if (i11 == 5) {
                this.f8521j = 0;
            } else if (i11 == 6) {
                this.f8521j = 1;
            }
        }
        if (eVar instanceof G.a) {
            ((G.a) eVar).P0(this.f8521j);
        }
    }

    @Override // androidx.constraintlayout.widget.c
    protected void g(android.util.AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f8522k = new G.a();
        if (attributeSet != null) {
            android.content.res.TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8821a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == androidx.constraintlayout.widget.i.f8933q1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == androidx.constraintlayout.widget.i.f8926p1) {
                    this.f8522k.O0(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == androidx.constraintlayout.widget.i.f8940r1) {
                    this.f8522k.Q0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f8542d = this.f8522k;
        m();
    }

    public int getMargin() {
        return this.f8522k.M0();
    }

    public int getType() {
        return this.f8520i;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(G.e eVar, boolean z9) {
        o(eVar, this.f8520i, z9);
    }

    public boolean n() {
        return this.f8522k.K0();
    }

    public void setAllowsGoneWidget(boolean z9) {
        this.f8522k.O0(z9);
    }

    public void setDpMargin(int i9) {
        this.f8522k.Q0((int) ((i9 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i9) {
        this.f8522k.Q0(i9);
    }

    public void setType(int i9) {
        this.f8520i = i9;
    }
}
