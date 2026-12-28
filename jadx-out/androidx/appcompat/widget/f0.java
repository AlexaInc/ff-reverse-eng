package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f8195a;

    /* renamed from: b, reason: collision with root package name */
    private final android.view.View f8196b;

    /* renamed from: c, reason: collision with root package name */
    private final android.widget.TextView f8197c;

    /* renamed from: d, reason: collision with root package name */
    private final android.view.WindowManager.LayoutParams f8198d;

    /* renamed from: e, reason: collision with root package name */
    private final android.graphics.Rect f8199e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f8200f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f8201g;

    f0(android.content.Context context) {
        android.view.WindowManager.LayoutParams layoutParams = new android.view.WindowManager.LayoutParams();
        this.f8198d = layoutParams;
        this.f8199e = new android.graphics.Rect();
        this.f8200f = new int[2];
        this.f8201g = new int[2];
        this.f8195a = context;
        android.view.View inflate = android.view.LayoutInflater.from(context).inflate(n.AbstractC2966g.f29079s, (android.view.ViewGroup) null);
        this.f8196b = inflate;
        this.f8197c = (android.widget.TextView) inflate.findViewById(n.AbstractC2965f.f29053s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = n.AbstractC2968i.f29095a;
        layoutParams.flags = 24;
    }

    private void a(android.view.View view, int i9, int i10, boolean z9, android.view.WindowManager.LayoutParams layoutParams) {
        int height;
        int i11;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f8195a.getResources().getDimensionPixelOffset(n.AbstractC2963d.f28971k);
        if (view.getWidth() < dimensionPixelOffset) {
            i9 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f8195a.getResources().getDimensionPixelOffset(n.AbstractC2963d.f28970j);
            height = i10 + dimensionPixelOffset2;
            i11 = i10 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i11 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f8195a.getResources().getDimensionPixelOffset(z9 ? n.AbstractC2963d.f28973m : n.AbstractC2963d.f28972l);
        android.view.View b9 = b(view);
        if (b9 == null) {
            android.util.Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b9.getWindowVisibleDisplayFrame(this.f8199e);
        android.graphics.Rect rect = this.f8199e;
        if (rect.left < 0 && rect.top < 0) {
            android.content.res.Resources resources = this.f8195a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f8199e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b9.getLocationOnScreen(this.f8201g);
        view.getLocationOnScreen(this.f8200f);
        int[] iArr = this.f8200f;
        int i12 = iArr[0];
        int[] iArr2 = this.f8201g;
        int i13 = i12 - iArr2[0];
        iArr[0] = i13;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i13 + i9) - (b9.getWidth() / 2);
        int makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f8196b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f8196b.getMeasuredHeight();
        int i14 = this.f8200f[1];
        int i15 = ((i11 + i14) - dimensionPixelOffset3) - measuredHeight;
        int i16 = i14 + height + dimensionPixelOffset3;
        if (z9) {
            if (i15 >= 0) {
                layoutParams.y = i15;
                return;
            } else {
                layoutParams.y = i16;
                return;
            }
        }
        if (measuredHeight + i16 <= this.f8199e.height()) {
            layoutParams.y = i16;
        } else {
            layoutParams.y = i15;
        }
    }

    private static android.view.View b(android.view.View view) {
        android.view.View rootView = view.getRootView();
        android.view.ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof android.view.WindowManager.LayoutParams) || ((android.view.WindowManager.LayoutParams) layoutParams).type != 2) {
            for (android.content.Context context = view.getContext(); context instanceof android.content.ContextWrapper; context = ((android.content.ContextWrapper) context).getBaseContext()) {
                if (context instanceof android.app.Activity) {
                    return ((android.app.Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((android.view.WindowManager) this.f8195a.getSystemService("window")).removeView(this.f8196b);
        }
    }

    boolean d() {
        return this.f8196b.getParent() != null;
    }

    void e(android.view.View view, int i9, int i10, boolean z9, java.lang.CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f8197c.setText(charSequence);
        a(view, i9, i10, z9, this.f8198d);
        ((android.view.WindowManager) this.f8195a.getSystemService("window")).addView(this.f8196b, this.f8198d);
    }
}
