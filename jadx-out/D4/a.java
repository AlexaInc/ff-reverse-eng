package D4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements android.view.View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Dialog f550a;

    /* renamed from: b, reason: collision with root package name */
    private final int f551b;

    /* renamed from: c, reason: collision with root package name */
    private final int f552c;

    /* renamed from: d, reason: collision with root package name */
    private final int f553d;

    public a(android.app.Dialog dialog, android.graphics.Rect rect) {
        this.f550a = dialog;
        this.f551b = rect.left;
        this.f552c = rect.top;
        this.f553d = android.view.ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        android.view.View findViewById = view.findViewById(android.R.id.content);
        int left = this.f551b + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        if (new android.graphics.RectF(left, this.f552c + findViewById.getTop(), width, findViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        android.view.MotionEvent obtain = android.view.MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (android.os.Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i9 = this.f553d;
            obtain.setLocation((-i9) - 1, (-i9) - 1);
        }
        view.performClick();
        return this.f550a.onTouchEvent(obtain);
    }
}
