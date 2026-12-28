package androidx.core.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {

    static class a {
        static int a(android.widget.TextView textView) {
            return textView.getBreakStrategy();
        }

        static int b(android.widget.TextView textView) {
            return textView.getHyphenationFrequency();
        }

        static void c(android.widget.TextView textView, int i9) {
            textView.setBreakStrategy(i9);
        }

        static void d(android.widget.TextView textView, android.content.res.ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        static void e(android.widget.TextView textView, android.graphics.PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        static void f(android.widget.TextView textView, int i9) {
            textView.setHyphenationFrequency(i9);
        }
    }

    static class b {
        static android.icu.text.DecimalFormatSymbols a(java.util.Locale locale) {
            return android.icu.text.DecimalFormatSymbols.getInstance(locale);
        }
    }

    static class c {
        static java.lang.CharSequence a(android.text.PrecomputedText precomputedText) {
            return precomputedText;
        }

        static java.lang.String[] b(android.icu.text.DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        static android.text.PrecomputedText.Params c(android.widget.TextView textView) {
            return textView.getTextMetricsParams();
        }

        static void d(android.widget.TextView textView, int i9) {
            textView.setFirstBaselineToTopHeight(i9);
        }
    }

    static class d {
        public static void a(android.widget.TextView textView, int i9, float f9) {
            textView.setLineHeight(i9, f9);
        }
    }

    private static class e implements android.view.ActionMode.Callback {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.ActionMode.Callback f9313a;

        /* renamed from: b, reason: collision with root package name */
        private final android.widget.TextView f9314b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Class f9315c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.reflect.Method f9316d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f9317e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f9318f = false;

        e(android.view.ActionMode.Callback callback, android.widget.TextView textView) {
            this.f9313a = callback;
            this.f9314b = textView;
        }

        private android.content.Intent a() {
            return new android.content.Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        private android.content.Intent b(android.content.pm.ResolveInfo resolveInfo, android.widget.TextView textView) {
            android.content.Intent putExtra = a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !e(textView));
            android.content.pm.ActivityInfo activityInfo = resolveInfo.activityInfo;
            return putExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        private java.util.List c(android.content.Context context, android.content.pm.PackageManager packageManager) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            if (context instanceof android.app.Activity) {
                for (android.content.pm.ResolveInfo resolveInfo : packageManager.queryIntentActivities(a(), 0)) {
                    if (f(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        private boolean e(android.widget.TextView textView) {
            return (textView instanceof android.text.Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        private boolean f(android.content.pm.ResolveInfo resolveInfo, android.content.Context context) {
            int checkSelfPermission;
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            android.content.pm.ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            java.lang.String str = activityInfo.permission;
            if (str != null) {
                checkSelfPermission = context.checkSelfPermission(str);
                if (checkSelfPermission != 0) {
                    return false;
                }
            }
            return true;
        }

        private void g(android.view.Menu menu) {
            android.content.Context context = this.f9314b.getContext();
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            boolean z9 = this.f9318f;
            java.lang.Class<?> cls = java.lang.Integer.TYPE;
            if (!z9) {
                this.f9318f = true;
                try {
                    java.lang.Class<?> cls2 = java.lang.Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f9315c = cls2;
                    this.f9316d = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.f9317e = true;
                } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException unused) {
                    this.f9315c = null;
                    this.f9316d = null;
                    this.f9317e = false;
                }
            }
            try {
                java.lang.reflect.Method declaredMethod = (this.f9317e && this.f9315c.isInstance(menu)) ? this.f9316d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    android.view.MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, java.lang.Integer.valueOf(size));
                    }
                }
                java.util.List c9 = c(context, packageManager);
                for (int i9 = 0; i9 < c9.size(); i9++) {
                    android.content.pm.ResolveInfo resolveInfo = (android.content.pm.ResolveInfo) c9.get(i9);
                    menu.add(0, 0, i9 + 100, resolveInfo.loadLabel(packageManager)).setIntent(b(resolveInfo, this.f9314b)).setShowAsAction(1);
                }
            } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused2) {
            }
        }

        android.view.ActionMode.Callback d() {
            return this.f9313a;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(android.view.ActionMode actionMode, android.view.MenuItem menuItem) {
            return this.f9313a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(android.view.ActionMode actionMode, android.view.Menu menu) {
            return this.f9313a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(android.view.ActionMode actionMode) {
            this.f9313a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(android.view.ActionMode actionMode, android.view.Menu menu) {
            g(menu);
            return this.f9313a.onPrepareActionMode(actionMode, menu);
        }
    }

    public static android.graphics.drawable.Drawable[] a(android.widget.TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int b(android.widget.TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int c(android.widget.TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    private static int d(android.text.TextDirectionHeuristic textDirectionHeuristic) {
        android.text.TextDirectionHeuristic textDirectionHeuristic2;
        android.text.TextDirectionHeuristic textDirectionHeuristic3 = android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == android.text.TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == android.text.TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == android.text.TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == android.text.TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    private static android.text.TextDirectionHeuristic e(android.widget.TextView textView) {
        if (textView.getTransformationMethod() instanceof android.text.method.PasswordTransformationMethod) {
            return android.text.TextDirectionHeuristics.LTR;
        }
        if (android.os.Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = java.lang.Character.getDirectionality(androidx.core.widget.i.c.b(androidx.core.widget.i.b.a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? android.text.TextDirectionHeuristics.RTL : android.text.TextDirectionHeuristics.LTR;
        }
        boolean z9 = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                if (!z9) {
                    break;
                } else {
                    break;
                }
        }
        return android.text.TextDirectionHeuristics.LTR;
    }

    public static androidx.core.text.PrecomputedTextCompat.Params f(android.widget.TextView textView) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            return new androidx.core.text.PrecomputedTextCompat.Params(androidx.core.widget.i.c.c(textView));
        }
        androidx.core.text.PrecomputedTextCompat.Params.a aVar = new androidx.core.text.PrecomputedTextCompat.Params.a(new android.text.TextPaint(textView.getPaint()));
        if (i9 >= 23) {
            aVar.b(androidx.core.widget.i.a.a(textView));
            aVar.c(androidx.core.widget.i.a.b(textView));
        }
        aVar.d(e(textView));
        return aVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g(android.widget.TextView textView, android.content.res.ColorStateList colorStateList) {
        V.g.g(textView);
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            androidx.core.widget.i.a.d(textView, colorStateList);
        } else if (textView instanceof androidx.core.widget.m) {
            ((androidx.core.widget.m) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(android.widget.TextView textView, android.graphics.PorterDuff.Mode mode) {
        V.g.g(textView);
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            androidx.core.widget.i.a.e(textView, mode);
        } else if (textView instanceof androidx.core.widget.m) {
            ((androidx.core.widget.m) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    public static void i(android.widget.TextView textView, android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, android.graphics.drawable.Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public static void j(android.widget.TextView textView, int i9) {
        V.g.d(i9);
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            androidx.core.widget.i.c.d(textView, i9);
            return;
        }
        android.graphics.Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i9 > java.lang.Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), i9 + i10, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void k(android.widget.TextView textView, int i9) {
        V.g.d(i9);
        android.graphics.Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i9 > java.lang.Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i9 - i10);
        }
    }

    public static void l(android.widget.TextView textView, int i9) {
        V.g.d(i9);
        if (i9 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i9 - r0, 1.0f);
        }
    }

    public static void m(android.widget.TextView textView, int i9, float f9) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            androidx.core.widget.i.d.a(textView, i9, f9);
        } else {
            l(textView, java.lang.Math.round(android.util.TypedValue.applyDimension(i9, f9, textView.getResources().getDisplayMetrics())));
        }
    }

    public static void n(android.widget.TextView textView, androidx.core.text.PrecomputedTextCompat precomputedTextCompat) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            textView.setText(androidx.core.widget.i.c.a(precomputedTextCompat.b()));
        } else {
            if (!f(textView).a(precomputedTextCompat.a())) {
                throw new java.lang.IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(precomputedTextCompat);
        }
    }

    public static void o(android.widget.TextView textView, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i9);
        } else {
            textView.setTextAppearance(textView.getContext(), i9);
        }
    }

    public static void p(android.widget.TextView textView, androidx.core.text.PrecomputedTextCompat.Params params) {
        textView.setTextDirection(d(params.d()));
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            textView.getPaint().set(params.e());
            androidx.core.widget.i.a.c(textView, params.b());
            androidx.core.widget.i.a.f(textView, params.c());
        } else {
            float textScaleX = params.e().getTextScaleX();
            textView.getPaint().set(params.e());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
        }
    }

    public static android.view.ActionMode.Callback q(android.view.ActionMode.Callback callback) {
        return (!(callback instanceof androidx.core.widget.i.e) || android.os.Build.VERSION.SDK_INT < 26) ? callback : ((androidx.core.widget.i.e) callback).d();
    }

    public static android.view.ActionMode.Callback r(android.widget.TextView textView, android.view.ActionMode.Callback callback) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        return (i9 < 26 || i9 > 27 || (callback instanceof androidx.core.widget.i.e) || callback == null) ? callback : new androidx.core.widget.i.e(callback, textView);
    }
}
