package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Comparator f20759a = new com.google.android.material.internal.t.a();

    class a implements java.util.Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(android.view.View view, android.view.View view2) {
            return view.getTop() - view2.getTop();
        }
    }

    private static android.widget.ImageView a(androidx.appcompat.widget.Toolbar toolbar, android.graphics.drawable.Drawable drawable) {
        android.widget.ImageView imageView;
        android.graphics.drawable.Drawable drawable2;
        if (drawable == null) {
            return null;
        }
        for (int i9 = 0; i9 < toolbar.getChildCount(); i9++) {
            android.view.View childAt = toolbar.getChildAt(i9);
            if ((childAt instanceof android.widget.ImageView) && (drawable2 = (imageView = (android.widget.ImageView) childAt).getDrawable()) != null && drawable2.getConstantState() != null && drawable2.getConstantState().equals(drawable.getConstantState())) {
                return imageView;
            }
        }
        return null;
    }

    public static android.widget.ImageView b(androidx.appcompat.widget.Toolbar toolbar) {
        return a(toolbar, toolbar.getLogo());
    }

    public static android.widget.TextView c(androidx.appcompat.widget.Toolbar toolbar) {
        java.util.List d9 = d(toolbar, toolbar.getSubtitle());
        if (d9.isEmpty()) {
            return null;
        }
        return (android.widget.TextView) java.util.Collections.max(d9, f20759a);
    }

    private static java.util.List d(androidx.appcompat.widget.Toolbar toolbar, java.lang.CharSequence charSequence) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < toolbar.getChildCount(); i9++) {
            android.view.View childAt = toolbar.getChildAt(i9);
            if (childAt instanceof android.widget.TextView) {
                android.widget.TextView textView = (android.widget.TextView) childAt;
                if (android.text.TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static android.widget.TextView e(androidx.appcompat.widget.Toolbar toolbar) {
        java.util.List d9 = d(toolbar, toolbar.getTitle());
        if (d9.isEmpty()) {
            return null;
        }
        return (android.widget.TextView) java.util.Collections.min(d9, f20759a);
    }
}
