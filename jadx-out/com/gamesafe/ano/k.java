package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class k implements com.gamesafe.ano.g {

    /* renamed from: b, reason: collision with root package name */
    private android.content.Context f14675b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f14676c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f14677d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f14678e;

    /* renamed from: f, reason: collision with root package name */
    private com.gamesafe.ano.g.a f14679f;

    /* renamed from: a, reason: collision with root package name */
    android.app.AlertDialog f14674a = null;

    /* renamed from: g, reason: collision with root package name */
    private android.content.DialogInterface.OnDismissListener f14680g = new com.gamesafe.ano.l(this);

    public k(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, com.gamesafe.ano.g.a aVar) {
        this.f14675b = context;
        this.f14677d = str;
        this.f14676c = str2;
        this.f14678e = str3;
        this.f14679f = aVar;
    }

    private int a(android.content.Context context, int i9) {
        return (int) ((i9 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private android.view.View d() {
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        int a9 = a(this.f14675b, 10);
        int i9 = a9 / 2;
        layoutParams.setMargins(a9, i9, a9, i9);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.f14675b);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.addView(e());
        linearLayout.addView(f());
        return linearLayout;
    }

    private android.widget.TextView e() {
        java.lang.String str;
        android.view.ViewGroup.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
        android.widget.TextView textView = new android.widget.TextView(this.f14675b);
        textView.setLayoutParams(layoutParams);
        textView.setText(this.f14677d);
        textView.setGravity(17);
        a(textView);
        java.lang.String[] split = this.f14677d.split(":");
        if (split == null || split.length != 3) {
            return textView;
        }
        android.graphics.drawable.Drawable a9 = a(this.f14675b, split[1], true);
        if (a9 != null) {
            textView.setCompoundDrawables(a9, null, null, null);
            str = "  " + split[2];
        } else {
            str = split[2];
        }
        textView.setText(str);
        return textView;
    }

    private android.widget.TextView f() {
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
        android.widget.TextView textView = new android.widget.TextView(this.f14675b);
        textView.setLayoutParams(layoutParams);
        textView.setText(this.f14676c);
        a(textView);
        return textView;
    }

    protected void b() {
        android.app.AlertDialog alertDialog;
        float f9;
        float f10;
        if (this.f14675b == null || (alertDialog = this.f14674a) == null) {
            return;
        }
        android.view.WindowManager.LayoutParams attributes = alertDialog.getWindow().getAttributes();
        android.view.Display defaultDisplay = ((android.view.WindowManager) this.f14675b.getSystemService(com.gamesafe.ano.a.a("rdiyjr"))).getDefaultDisplay();
        android.graphics.Point point = new android.graphics.Point();
        defaultDisplay.getSize(point);
        int i9 = point.y;
        int i10 = point.x;
        if (i9 > i10) {
            f9 = i10;
            f10 = 0.9f;
        } else {
            f9 = i10;
            f10 = 0.6f;
        }
        attributes.width = (int) (f9 * f10);
        this.f14674a.getWindow().setAttributes(attributes);
        this.f14674a.getWindow().setGravity(17);
        this.f14674a.setCanceledOnTouchOutside(false);
    }

    @Override // com.gamesafe.ano.g
    public void c() {
        android.app.AlertDialog alertDialog = this.f14674a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14674a = null;
        }
    }

    private android.graphics.drawable.Drawable a(android.content.Context context, java.lang.String str, boolean z9) {
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        try {
            android.graphics.drawable.Drawable loadIcon = packageManager.getPackageInfo(str, 0).applicationInfo.loadIcon(packageManager);
            if (z9) {
                a(context, loadIcon);
            }
            return loadIcon;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // com.gamesafe.ano.g
    public void a() {
        android.widget.TextView textView;
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this.f14675b, 1);
        builder.setCancelable(false);
        java.lang.String str = this.f14677d;
        if (str == null || !str.startsWith("ICON:")) {
            android.widget.TextView textView2 = new android.widget.TextView(this.f14675b);
            textView2.setText(this.f14676c);
            a(textView2);
            textView = textView2;
        } else {
            textView = d();
        }
        builder.setView(textView);
        builder.setNeutralButton(this.f14678e, (android.content.DialogInterface.OnClickListener) null);
        android.app.AlertDialog create = builder.create();
        this.f14674a = create;
        create.setOnDismissListener(this.f14680g);
        this.f14674a.setOnShowListener(new com.gamesafe.ano.m(this));
        this.f14674a.show();
        b();
    }

    private void a(android.content.Context context, android.graphics.drawable.Drawable drawable) {
        if (drawable != null) {
            int a9 = a(context, 36);
            drawable.setBounds(0, 0, a9, a9);
        }
    }

    private void a(android.widget.TextView textView) {
        int a9 = a(this.f14675b, 10);
        int a10 = a(this.f14675b, 6);
        int a11 = a(this.f14675b, 10);
        textView.setTextColor(android.graphics.Color.parseColor("#FFFFFF"));
        textView.setTextSize(2, 18.0f);
        textView.setBackgroundColor(android.graphics.Color.parseColor("#000000"));
        textView.setPadding(a9, a10, a9, a11);
    }
}
