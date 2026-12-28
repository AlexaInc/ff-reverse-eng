package androidx.constraintlayout.helper.widget;

import G.e;
import G.g;
import G.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.i;
import androidx.constraintlayout.widget.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Flow extends j {

    /* renamed from: k, reason: collision with root package name */
    private g f5476k;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.j, androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f5476k = new g();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f5877a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                if (index == i.f5883b1) {
                    this.f5476k.S1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f5889c1) {
                    this.f5476k.Y0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5949m1) {
                    this.f5476k.d1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5955n1) {
                    this.f5476k.a1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5895d1) {
                    this.f5476k.b1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5901e1) {
                    this.f5476k.e1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5907f1) {
                    this.f5476k.c1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5913g1) {
                    this.f5476k.Z0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5788L1) {
                    this.f5476k.X1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f5728B1) {
                    this.f5476k.M1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f5782K1) {
                    this.f5476k.W1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f6003v1) {
                    this.f5476k.G1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f5740D1) {
                    this.f5476k.O1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f6015x1) {
                    this.f5476k.I1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f5752F1) {
                    this.f5476k.Q1(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f6027z1) {
                    this.f5476k.K1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f5997u1) {
                    this.f5476k.F1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f5734C1) {
                    this.f5476k.N1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f6009w1) {
                    this.f5476k.H1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f5746E1) {
                    this.f5476k.P1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f5770I1) {
                    this.f5476k.U1(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f6021y1) {
                    this.f5476k.J1(obtainStyledAttributes.getInt(index, 2));
                } else if (index == i.f5764H1) {
                    this.f5476k.T1(obtainStyledAttributes.getInt(index, 2));
                } else if (index == i.f5722A1) {
                    this.f5476k.L1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5776J1) {
                    this.f5476k.V1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f5758G1) {
                    this.f5476k.R1(obtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.f5599d = this.f5476k;
        m();
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(e eVar, boolean z5) {
        this.f5476k.K0(z5);
    }

    @Override // androidx.constraintlayout.widget.j
    public void n(l lVar, int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        if (lVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            lVar.S0(mode, size, mode2, size2);
            setMeasuredDimension(lVar.N0(), lVar.M0());
        }
    }

    @Override // androidx.constraintlayout.widget.c, android.view.View
    protected void onMeasure(int i5, int i6) {
        n(this.f5476k, i5, i6);
    }

    public void setFirstHorizontalBias(float f5) {
        this.f5476k.F1(f5);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i5) {
        this.f5476k.G1(i5);
        requestLayout();
    }

    public void setFirstVerticalBias(float f5) {
        this.f5476k.H1(f5);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i5) {
        this.f5476k.I1(i5);
        requestLayout();
    }

    public void setHorizontalAlign(int i5) {
        this.f5476k.J1(i5);
        requestLayout();
    }

    public void setHorizontalBias(float f5) {
        this.f5476k.K1(f5);
        requestLayout();
    }

    public void setHorizontalGap(int i5) {
        this.f5476k.L1(i5);
        requestLayout();
    }

    public void setHorizontalStyle(int i5) {
        this.f5476k.M1(i5);
        requestLayout();
    }

    public void setMaxElementsWrap(int i5) {
        this.f5476k.R1(i5);
        requestLayout();
    }

    public void setOrientation(int i5) {
        this.f5476k.S1(i5);
        requestLayout();
    }

    public void setPadding(int i5) {
        this.f5476k.Y0(i5);
        requestLayout();
    }

    public void setPaddingBottom(int i5) {
        this.f5476k.Z0(i5);
        requestLayout();
    }

    public void setPaddingLeft(int i5) {
        this.f5476k.b1(i5);
        requestLayout();
    }

    public void setPaddingRight(int i5) {
        this.f5476k.c1(i5);
        requestLayout();
    }

    public void setPaddingTop(int i5) {
        this.f5476k.e1(i5);
        requestLayout();
    }

    public void setVerticalAlign(int i5) {
        this.f5476k.T1(i5);
        requestLayout();
    }

    public void setVerticalBias(float f5) {
        this.f5476k.U1(f5);
        requestLayout();
    }

    public void setVerticalGap(int i5) {
        this.f5476k.V1(i5);
        requestLayout();
    }

    public void setVerticalStyle(int i5) {
        this.f5476k.W1(i5);
        requestLayout();
    }

    public void setWrapMode(int i5) {
        this.f5476k.X1(i5);
        requestLayout();
    }
}
