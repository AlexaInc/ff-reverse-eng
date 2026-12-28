package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d implements com.gamesafe.ano.g {

    /* renamed from: b, reason: collision with root package name */
    private android.content.Context f14657b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f14658c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f14659d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f14660e;

    /* renamed from: f, reason: collision with root package name */
    private int f14661f;

    /* renamed from: g, reason: collision with root package name */
    private int f14662g;

    /* renamed from: h, reason: collision with root package name */
    private int f14663h;

    /* renamed from: i, reason: collision with root package name */
    private com.gamesafe.ano.g.a f14664i;

    /* renamed from: a, reason: collision with root package name */
    android.app.AlertDialog f14656a = null;

    /* renamed from: j, reason: collision with root package name */
    private android.content.DialogInterface.OnDismissListener f14665j = new com.gamesafe.ano.e(this);

    public d(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, int i10, com.gamesafe.ano.g.a aVar) {
        this.f14657b = context;
        this.f14658c = str;
        this.f14659d = str2;
        this.f14660e = str3;
        this.f14661f = i9;
        this.f14662g = i10;
        this.f14664i = aVar;
    }

    private int a(android.content.Context context, int i9) {
        return (int) ((i9 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private android.view.View d() {
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        int a9 = a(this.f14657b, 10);
        int i9 = a9 / 2;
        layoutParams.setMargins(a9, i9, a9, i9);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.f14657b);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.addView(e());
        linearLayout.addView(f());
        return linearLayout;
    }

    private android.widget.TextView e() {
        java.lang.String str;
        android.view.ViewGroup.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
        android.widget.TextView textView = new android.widget.TextView(this.f14657b);
        textView.setLayoutParams(layoutParams);
        textView.setText(this.f14658c);
        textView.setGravity(17);
        a(textView);
        java.lang.String[] split = this.f14658c.split(":");
        if (split == null || split.length != 3) {
            return textView;
        }
        android.graphics.drawable.Drawable a9 = a(this.f14657b, split[1], true);
        if (a9 != null) {
            textView.setCompoundDrawables(a9, null, null, null);
            str = "  " + split[2];
        } else {
            str = split[2];
        }
        textView.setText(str);
        return textView;
    }

    private android.view.View f() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.f14657b);
        linearLayout.setOrientation(1);
        linearLayout.addView(a(this.f14659d));
        android.widget.TextView a9 = a(java.lang.String.format(java.util.Locale.ENGLISH, "%s%d", this.f14660e, 0));
        android.widget.SeekBar seekBar = new android.widget.SeekBar(this.f14657b);
        seekBar.setMax(this.f14661f);
        seekBar.setKeyProgressIncrement(1);
        a(seekBar);
        seekBar.setOnSeekBarChangeListener(new com.gamesafe.ano.f(this, a9));
        linearLayout.addView(seekBar);
        linearLayout.addView(a9);
        return linearLayout;
    }

    protected void b() {
        android.app.AlertDialog alertDialog;
        float f9;
        float f10;
        if (this.f14657b == null || (alertDialog = this.f14656a) == null) {
            return;
        }
        android.view.WindowManager.LayoutParams attributes = alertDialog.getWindow().getAttributes();
        android.view.Display defaultDisplay = ((android.view.WindowManager) this.f14657b.getSystemService(com.gamesafe.ano.a.a("rdiyjr"))).getDefaultDisplay();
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
        this.f14656a.getWindow().setAttributes(attributes);
        this.f14656a.getWindow().setGravity(17);
        this.f14656a.setCanceledOnTouchOutside(false);
    }

    @Override // com.gamesafe.ano.g
    public void c() {
        android.app.AlertDialog alertDialog = this.f14656a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14656a = null;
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

    private android.widget.TextView a(java.lang.String str) {
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
        android.widget.TextView textView = new android.widget.TextView(this.f14657b);
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        a(textView);
        return textView;
    }

    @Override // com.gamesafe.ano.g
    public void a() {
        if (this.f14659d == null || this.f14660e == null || this.f14661f < this.f14662g) {
            return;
        }
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this.f14657b, 1);
        builder.setCancelable(false);
        builder.setView(d());
        android.app.AlertDialog create = builder.create();
        this.f14656a = create;
        create.setOnDismissListener(this.f14665j);
        this.f14656a.show();
        b();
    }

    private void a(android.content.Context context, android.graphics.drawable.Drawable drawable) {
        if (drawable != null) {
            int a9 = a(context, 36);
            drawable.setBounds(0, 0, a9, a9);
        }
    }

    private void a(android.widget.SeekBar seekBar) {
        int a9 = a(this.f14657b, 20);
        int a10 = a(this.f14657b, 1);
        int a11 = a(this.f14657b, 5);
        seekBar.setBackgroundColor(android.graphics.Color.parseColor("#000000"));
        seekBar.setPadding(a9, a10, a9, a11);
    }

    private void a(android.widget.TextView textView) {
        int a9 = a(this.f14657b, 20);
        int a10 = a(this.f14657b, 6);
        int a11 = a(this.f14657b, 10);
        textView.setTextColor(android.graphics.Color.parseColor("#FFFFFF"));
        textView.setTextSize(2, 18.0f);
        textView.setBackgroundColor(android.graphics.Color.parseColor("#000000"));
        textView.setPadding(a9, a10, a9, a11);
    }
}
