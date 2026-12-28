package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g extends android.view.View {
    public g(android.content.Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(android.graphics.Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i9) {
        androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) getLayoutParams();
        bVar.f8470a = i9;
        setLayoutParams(bVar);
    }

    public void setGuidelineEnd(int i9) {
        androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) getLayoutParams();
        bVar.f8472b = i9;
        setLayoutParams(bVar);
    }

    public void setGuidelinePercent(float f9) {
        androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) getLayoutParams();
        bVar.f8474c = f9;
        setLayoutParams(bVar);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
    }
}
