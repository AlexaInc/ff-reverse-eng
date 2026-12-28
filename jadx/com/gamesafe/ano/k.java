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
import android.widget.TextView;
import com.gamesafe.ano.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k implements g {

    /* renamed from: b, reason: collision with root package name */
    private Context f11592b;

    /* renamed from: c, reason: collision with root package name */
    private String f11593c;

    /* renamed from: d, reason: collision with root package name */
    private String f11594d;

    /* renamed from: e, reason: collision with root package name */
    private String f11595e;

    /* renamed from: f, reason: collision with root package name */
    private g.a f11596f;

    /* renamed from: a, reason: collision with root package name */
    AlertDialog f11591a = null;

    /* renamed from: g, reason: collision with root package name */
    private DialogInterface.OnDismissListener f11597g = new l(this);

    public k(Context context, String str, String str2, String str3, g.a aVar) {
        this.f11592b = context;
        this.f11594d = str;
        this.f11593c = str2;
        this.f11595e = str3;
        this.f11596f = aVar;
    }

    private int a(Context context, int i5) {
        return (int) ((i5 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private View d() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int a5 = a(this.f11592b, 10);
        int i5 = a5 / 2;
        layoutParams.setMargins(a5, i5, a5, i5);
        LinearLayout linearLayout = new LinearLayout(this.f11592b);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.addView(e());
        linearLayout.addView(f());
        return linearLayout;
    }

    private TextView e() {
        String str;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(this.f11592b);
        textView.setLayoutParams(layoutParams);
        textView.setText(this.f11594d);
        textView.setGravity(17);
        a(textView);
        String[] split = this.f11594d.split(":");
        if (split == null || split.length != 3) {
            return textView;
        }
        Drawable a5 = a(this.f11592b, split[1], true);
        if (a5 != null) {
            textView.setCompoundDrawables(a5, null, null, null);
            str = "  " + split[2];
        } else {
            str = split[2];
        }
        textView.setText(str);
        return textView;
    }

    private TextView f() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(this.f11592b);
        textView.setLayoutParams(layoutParams);
        textView.setText(this.f11593c);
        a(textView);
        return textView;
    }

    protected void b() {
        AlertDialog alertDialog;
        float f5;
        float f6;
        if (this.f11592b == null || (alertDialog = this.f11591a) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = alertDialog.getWindow().getAttributes();
        Display defaultDisplay = ((WindowManager) this.f11592b.getSystemService(a.a("rdiyjr"))).getDefaultDisplay();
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
        this.f11591a.getWindow().setAttributes(attributes);
        this.f11591a.getWindow().setGravity(17);
        this.f11591a.setCanceledOnTouchOutside(false);
    }

    @Override // com.gamesafe.ano.g
    public void c() {
        AlertDialog alertDialog = this.f11591a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f11591a = null;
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

    @Override // com.gamesafe.ano.g
    public void a() {
        TextView textView;
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f11592b, 1);
        builder.setCancelable(false);
        String str = this.f11594d;
        if (str == null || !str.startsWith("ICON:")) {
            TextView textView2 = new TextView(this.f11592b);
            textView2.setText(this.f11593c);
            a(textView2);
            textView = textView2;
        } else {
            textView = d();
        }
        builder.setView(textView);
        builder.setNeutralButton(this.f11595e, (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        this.f11591a = create;
        create.setOnDismissListener(this.f11597g);
        this.f11591a.setOnShowListener(new m(this));
        this.f11591a.show();
        b();
    }

    private void a(Context context, Drawable drawable) {
        if (drawable != null) {
            int a5 = a(context, 36);
            drawable.setBounds(0, 0, a5, a5);
        }
    }

    private void a(TextView textView) {
        int a5 = a(this.f11592b, 10);
        int a6 = a(this.f11592b, 6);
        int a7 = a(this.f11592b, 10);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(2, 18.0f);
        textView.setBackgroundColor(Color.parseColor("#000000"));
        textView.setPadding(a5, a6, a5, a7);
    }
}
