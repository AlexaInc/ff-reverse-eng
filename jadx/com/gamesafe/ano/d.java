package com.gamesafe.ano;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.gamesafe.ano.g;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d implements g {

    /* renamed from: b, reason: collision with root package name */
    private Context f11574b;

    /* renamed from: c, reason: collision with root package name */
    private String f11575c;

    /* renamed from: d, reason: collision with root package name */
    private String f11576d;

    /* renamed from: e, reason: collision with root package name */
    private String f11577e;

    /* renamed from: f, reason: collision with root package name */
    private int f11578f;

    /* renamed from: g, reason: collision with root package name */
    private int f11579g;

    /* renamed from: h, reason: collision with root package name */
    private int f11580h;

    /* renamed from: i, reason: collision with root package name */
    private g.a f11581i;

    /* renamed from: a, reason: collision with root package name */
    AlertDialog f11573a = null;

    /* renamed from: j, reason: collision with root package name */
    private DialogInterface.OnDismissListener f11582j = new e(this);

    public d(Context context, String str, String str2, String str3, int i5, int i6, g.a aVar) {
        this.f11574b = context;
        this.f11575c = str;
        this.f11576d = str2;
        this.f11577e = str3;
        this.f11578f = i5;
        this.f11579g = i6;
        this.f11581i = aVar;
    }

    private int a(Context context, int i5) {
        return (int) ((i5 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private View d() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int a5 = a(this.f11574b, 10);
        int i5 = a5 / 2;
        layoutParams.setMargins(a5, i5, a5, i5);
        LinearLayout linearLayout = new LinearLayout(this.f11574b);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.addView(e());
        linearLayout.addView(f());
        return linearLayout;
    }

    private TextView e() {
        String str;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(this.f11574b);
        textView.setLayoutParams(layoutParams);
        textView.setText(this.f11575c);
        textView.setGravity(17);
        a(textView);
        String[] split = this.f11575c.split(":");
        if (split == null || split.length != 3) {
            return textView;
        }
        Drawable a5 = a(this.f11574b, split[1], true);
        if (a5 != null) {
            textView.setCompoundDrawables(a5, null, null, null);
            str = "  " + split[2];
        } else {
            str = split[2];
        }
        textView.setText(str);
        return textView;
    }

    private View f() {
        LinearLayout linearLayout = new LinearLayout(this.f11574b);
        linearLayout.setOrientation(1);
        linearLayout.addView(a(this.f11576d));
        TextView a5 = a(String.format(Locale.ENGLISH, "%s%d", this.f11577e, 0));
        SeekBar seekBar = new SeekBar(this.f11574b);
        seekBar.setMax(this.f11578f);
        seekBar.setKeyProgressIncrement(1);
        a(seekBar);
        seekBar.setOnSeekBarChangeListener(new f(this, a5));
        linearLayout.addView(seekBar);
        linearLayout.addView(a5);
        return linearLayout;
    }

    protected void b() {
        AlertDialog alertDialog;
        float f5;
        float f6;
        if (this.f11574b == null || (alertDialog = this.f11573a) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = alertDialog.getWindow().getAttributes();
        Display defaultDisplay = ((WindowManager) this.f11574b.getSystemService(a.a("rdiyjr"))).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i5 = point.y;
        int i6 = point.x;
        if (i5 > i6) {
            f5 = i6;
            f6 = 0.9f;
        } else {
            f5 = i6;
            f6 = 0.6f;
        }
        attributes.width = (int) (f5 * f6);
        this.f11573a.getWindow().setAttributes(attributes);
        this.f11573a.getWindow().setGravity(17);
        this.f11573a.setCanceledOnTouchOutside(false);
    }

    @Override // com.gamesafe.ano.g
    public void c() {
        AlertDialog alertDialog = this.f11573a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f11573a = null;
        }
    }

    private Drawable a(Context context, String str, boolean z5) {
        PackageManager packageManager = context.getPackageManager();
        try {
            Drawable loadIcon = packageManager.getPackageInfo(str, 0).applicationInfo.loadIcon(packageManager);
            if (z5) {
                a(context, loadIcon);
            }
            return loadIcon;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private TextView a(String str) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(this.f11574b);
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        a(textView);
        return textView;
    }

    @Override // com.gamesafe.ano.g
    public void a() {
        if (this.f11576d == null || this.f11577e == null || this.f11578f < this.f11579g) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f11574b, 1);
        builder.setCancelable(false);
        builder.setView(d());
        AlertDialog create = builder.create();
        this.f11573a = create;
        create.setOnDismissListener(this.f11582j);
        this.f11573a.show();
        b();
    }

    private void a(Context context, Drawable drawable) {
        if (drawable != null) {
            int a5 = a(context, 36);
            drawable.setBounds(0, 0, a5, a5);
        }
    }

    private void a(SeekBar seekBar) {
        int a5 = a(this.f11574b, 20);
        int a6 = a(this.f11574b, 1);
        int a7 = a(this.f11574b, 5);
        seekBar.setBackgroundColor(Color.parseColor("#000000"));
        seekBar.setPadding(a5, a6, a5, a7);
    }

    private void a(TextView textView) {
        int a5 = a(this.f11574b, 20);
        int a6 = a(this.f11574b, 6);
        int a7 = a(this.f11574b, 10);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(2, 18.0f);
        textView.setBackgroundColor(Color.parseColor("#000000"));
        textView.setPadding(a5, a6, a5, a7);
    }
}
