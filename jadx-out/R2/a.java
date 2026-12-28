package R2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.RelativeLayout f3789a;

    /* renamed from: b, reason: collision with root package name */
    public final android.widget.ImageView f3790b;

    /* renamed from: c, reason: collision with root package name */
    public final android.widget.ImageView f3791c;

    /* renamed from: d, reason: collision with root package name */
    public final android.widget.TextView f3792d;

    /* renamed from: e, reason: collision with root package name */
    public final android.view.View f3793e;

    /* renamed from: f, reason: collision with root package name */
    public final android.widget.ImageView f3794f;

    /* renamed from: g, reason: collision with root package name */
    public final android.widget.TextView f3795g;

    /* renamed from: h, reason: collision with root package name */
    public final android.widget.TextView f3796h;

    /* renamed from: i, reason: collision with root package name */
    public final android.widget.EditText f3797i;

    /* renamed from: j, reason: collision with root package name */
    public final android.widget.ImageView f3798j;

    /* renamed from: k, reason: collision with root package name */
    public final android.widget.TextView f3799k;

    private a(android.widget.RelativeLayout relativeLayout, android.widget.ImageView imageView, android.widget.ImageView imageView2, android.widget.TextView textView, android.view.View view, android.widget.ImageView imageView3, android.widget.TextView textView2, android.widget.TextView textView3, android.widget.EditText editText, android.widget.ImageView imageView4, android.widget.TextView textView4) {
        this.f3789a = relativeLayout;
        this.f3790b = imageView;
        this.f3791c = imageView2;
        this.f3792d = textView;
        this.f3793e = view;
        this.f3794f = imageView3;
        this.f3795g = textView2;
        this.f3796h = textView3;
        this.f3797i = editText;
        this.f3798j = imageView4;
        this.f3799k = textView4;
    }

    public static R2.a a(android.view.View view) {
        android.view.View a9;
        int i9 = Q2.d.f3507a;
        android.widget.ImageView imageView = (android.widget.ImageView) M0.a.a(view, i9);
        if (imageView != null) {
            i9 = Q2.d.f3509c;
            android.widget.ImageView imageView2 = (android.widget.ImageView) M0.a.a(view, i9);
            if (imageView2 != null) {
                i9 = Q2.d.f3512f;
                android.widget.TextView textView = (android.widget.TextView) M0.a.a(view, i9);
                if (textView != null && (a9 = M0.a.a(view, (i9 = Q2.d.f3513g))) != null) {
                    i9 = Q2.d.f3514h;
                    android.widget.ImageView imageView3 = (android.widget.ImageView) M0.a.a(view, i9);
                    if (imageView3 != null) {
                        i9 = Q2.d.f3521o;
                        android.widget.TextView textView2 = (android.widget.TextView) M0.a.a(view, i9);
                        if (textView2 != null) {
                            i9 = Q2.d.f3522p;
                            android.widget.TextView textView3 = (android.widget.TextView) M0.a.a(view, i9);
                            if (textView3 != null) {
                                i9 = Q2.d.f3523q;
                                android.widget.EditText editText = (android.widget.EditText) M0.a.a(view, i9);
                                if (editText != null) {
                                    i9 = Q2.d.f3524r;
                                    android.widget.ImageView imageView4 = (android.widget.ImageView) M0.a.a(view, i9);
                                    if (imageView4 != null) {
                                        i9 = Q2.d.f3526t;
                                        android.widget.TextView textView4 = (android.widget.TextView) M0.a.a(view, i9);
                                        if (textView4 != null) {
                                            return new R2.a((android.widget.RelativeLayout) view, imageView, imageView2, textView, a9, imageView3, textView2, textView3, editText, imageView4, textView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static R2.a c(android.view.LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static R2.a d(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, boolean z9) {
        android.view.View inflate = layoutInflater.inflate(Q2.e.f3533f, viewGroup, false);
        if (z9) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public android.widget.RelativeLayout b() {
        return this.f3789a;
    }
}
