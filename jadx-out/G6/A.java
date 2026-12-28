package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class A extends android.widget.RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public android.widget.Button f1105a;

    /* renamed from: b, reason: collision with root package name */
    public final android.widget.EditText f1106b;

    /* renamed from: c, reason: collision with root package name */
    public final android.content.Context f1107c;

    /* renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f1108d;

    /* renamed from: e, reason: collision with root package name */
    public final android.graphics.Rect f1109e;

    public A(android.content.Context context, android.widget.EditText editText) {
        super(context);
        this.f1106b = editText;
        this.f1107c = context;
        this.f1108d = new android.graphics.Rect(16, 16, 16, 16);
        boolean z9 = false;
        this.f1109e = new android.graphics.Rect(0, 0, 0, 0);
        a();
        try {
            if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                z9 = true;
            }
        } catch (java.lang.Throwable unused) {
        }
        setBackgroundColor(z9 ? -16777216 : -1);
        editText.setBackgroundColor(z9 ? -16777216 : -1);
        editText.setTextColor(z9 ? -1 : -16777216);
    }

    public void a() {
        setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
        android.widget.Button button = new android.widget.Button(this.f1107c);
        this.f1105a = button;
        button.setId(android.view.View.generateViewId());
        this.f1105a.setText(this.f1107c.getResources().getIdentifier("ok", "string", "android"));
        android.widget.RelativeLayout.LayoutParams layoutParams = new android.widget.RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(11);
        this.f1105a.setLayoutParams(layoutParams);
        this.f1105a.setBackgroundColor(0);
        addView(this.f1105a);
        this.f1106b.setId(android.view.View.generateViewId());
        android.widget.RelativeLayout.LayoutParams layoutParams2 = new android.widget.RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, this.f1105a.getId());
        this.f1106b.setLayoutParams(layoutParams2);
        addView(this.f1106b);
        android.graphics.Rect rect = this.f1108d;
        setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.view.View
    public final void setOnClickListener(android.view.View.OnClickListener onClickListener) {
        this.f1105a.setOnClickListener(onClickListener);
    }
}
