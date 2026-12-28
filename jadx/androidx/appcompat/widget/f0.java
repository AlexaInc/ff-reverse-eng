package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import n.AbstractC2189d;
import n.AbstractC2191f;
import n.AbstractC2192g;
import n.AbstractC2194i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5252a;

    /* renamed from: b, reason: collision with root package name */
    private final View f5253b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f5254c;

    /* renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f5255d;

    /* renamed from: e, reason: collision with root package name */
    private final Rect f5256e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f5257f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f5258g;

    f0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f5255d = layoutParams;
        this.f5256e = new Rect();
        this.f5257f = new int[2];
        this.f5258g = new int[2];
        this.f5252a = context;
        View inflate = LayoutInflater.from(context).inflate(AbstractC2192g.f22071s, (ViewGroup) null);
        this.f5253b = inflate;
        this.f5254c = (TextView) inflate.findViewById(AbstractC2191f.f22045s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = AbstractC2194i.f22087a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i5, int i6, boolean z5, WindowManager.LayoutParams layoutParams) {
        int height;
        int i7;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f5252a.getResources().getDimensionPixelOffset(AbstractC2189d.f21963k);
        if (view.getWidth() < dimensionPixelOffset) {
            i5 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f5252a.getResources().getDimensionPixelOffset(AbstractC2189d.f21962j);
            height = i6 + dimensionPixelOffset2;
            i7 = i6 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i7 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f5252a.getResources().getDimensionPixelOffset(z5 ? AbstractC2189d.f21965m : AbstractC2189d.f21964l);
        View b5 = b(view);
        if (b5 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b5.getWindowVisibleDisplayFrame(this.f5256e);
        Rect rect = this.f5256e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f5252a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f5256e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b5.getLocationOnScreen(this.f5258g);
        view.getLocationOnScreen(this.f5257f);
        int[] iArr = this.f5257f;
        int i8 = iArr[0];
        int[] iArr2 = this.f5258g;
        int i9 = i8 - iArr2[0];
        iArr[0] = i9;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i9 + i5) - (b5.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f5253b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f5253b.getMeasuredHeight();
        int i10 = this.f5257f[1];
        int i11 = ((i7 + i10) - dimensionPixelOffset3) - measuredHeight;
        int i12 = i10 + height + dimensionPixelOffset3;
        if (z5) {
            if (i11 >= 0) {
                layoutParams.y = i11;
                return;
            } else {
                layoutParams.y = i12;
                return;
            }
        }
        if (measuredHeight + i12 <= this.f5256e.height()) {
            layoutParams.y = i12;
        } else {
            layoutParams.y = i11;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((WindowManager) this.f5252a.getSystemService("window")).removeView(this.f5253b);
        }
    }

    boolean d() {
        return this.f5253b.getParent() != null;
    }

    void e(View view, int i5, int i6, boolean z5, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f5254c.setText(charSequence);
        a(view, i5, i6, z5, this.f5255d);
        ((WindowManager) this.f5252a.getSystemService("window")).addView(this.f5253b, this.f5255d);
    }
}
