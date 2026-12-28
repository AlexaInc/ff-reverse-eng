package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends c {

    /* renamed from: i, reason: collision with root package name */
    private int f5577i;

    /* renamed from: j, reason: collision with root package name */
    private int f5578j;

    /* renamed from: k, reason: collision with root package name */
    private G.a f5579k;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void o(G.e eVar, int i5, boolean z5) {
        this.f5578j = i5;
        if (z5) {
            int i6 = this.f5577i;
            if (i6 == 5) {
                this.f5578j = 1;
            } else if (i6 == 6) {
                this.f5578j = 0;
            }
        } else {
            int i7 = this.f5577i;
            if (i7 == 5) {
                this.f5578j = 0;
            } else if (i7 == 6) {
                this.f5578j = 1;
            }
        }
        if (eVar instanceof G.a) {
            ((G.a) eVar).P0(this.f5578j);
        }
    }

    @Override // androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f5579k = new G.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f5877a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                if (index == i.f5973q1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f5967p1) {
                    this.f5579k.O0(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == i.f5979r1) {
                    this.f5579k.Q0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f5599d = this.f5579k;
        m();
    }

    public int getMargin() {
        return this.f5579k.M0();
    }

    public int getType() {
        return this.f5577i;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(G.e eVar, boolean z5) {
        o(eVar, this.f5577i, z5);
    }

    public boolean n() {
        return this.f5579k.K0();
    }

    public void setAllowsGoneWidget(boolean z5) {
        this.f5579k.O0(z5);
    }

    public void setDpMargin(int i5) {
        this.f5579k.Q0((int) ((i5 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i5) {
        this.f5579k.Q0(i5);
    }

    public void setType(int i5) {
        this.f5577i = i5;
    }
}
