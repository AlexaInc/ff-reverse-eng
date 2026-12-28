package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FitWindowsLinearLayout extends android.widget.LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private androidx.appcompat.widget.G f7812a;

    public FitWindowsLinearLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(android.graphics.Rect rect) {
        androidx.appcompat.widget.G g9 = this.f7812a;
        if (g9 != null) {
            g9.a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(androidx.appcompat.widget.G g9) {
        this.f7812a = g9;
    }
}
