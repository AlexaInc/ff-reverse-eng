package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FitWindowsFrameLayout extends android.widget.FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private androidx.appcompat.widget.G f7811a;

    public FitWindowsFrameLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(android.graphics.Rect rect) {
        androidx.appcompat.widget.G g9 = this.f7811a;
        if (g9 != null) {
            g9.a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(androidx.appcompat.widget.G g9) {
        this.f7811a = g9;
    }
}
