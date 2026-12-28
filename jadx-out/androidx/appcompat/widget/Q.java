package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class Q extends a0.c implements android.view.View.OnClickListener {

    /* renamed from: W0, reason: collision with root package name */
    private int f7906W0;

    /* renamed from: X, reason: collision with root package name */
    private boolean f7907X;

    /* renamed from: X0, reason: collision with root package name */
    private int f7908X0;

    /* renamed from: Y, reason: collision with root package name */
    private int f7909Y;

    /* renamed from: Y0, reason: collision with root package name */
    private int f7910Y0;

    /* renamed from: Z, reason: collision with root package name */
    private android.content.res.ColorStateList f7911Z;

    /* renamed from: Z0, reason: collision with root package name */
    private int f7912Z0;

    /* renamed from: a1, reason: collision with root package name */
    private int f7913a1;

    /* renamed from: b1, reason: collision with root package name */
    private int f7914b1;

    /* renamed from: l, reason: collision with root package name */
    private final androidx.appcompat.widget.SearchView f7915l;

    /* renamed from: v, reason: collision with root package name */
    private final android.app.SearchableInfo f7916v;

    /* renamed from: w, reason: collision with root package name */
    private final android.content.Context f7917w;

    /* renamed from: x, reason: collision with root package name */
    private final java.util.WeakHashMap f7918x;

    /* renamed from: y, reason: collision with root package name */
    private final int f7919y;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final android.widget.TextView f7920a;

        /* renamed from: b, reason: collision with root package name */
        public final android.widget.TextView f7921b;

        /* renamed from: c, reason: collision with root package name */
        public final android.widget.ImageView f7922c;

        /* renamed from: d, reason: collision with root package name */
        public final android.widget.ImageView f7923d;

        /* renamed from: e, reason: collision with root package name */
        public final android.widget.ImageView f7924e;

        public a(android.view.View view) {
            this.f7920a = (android.widget.TextView) view.findViewById(android.R.id.text1);
            this.f7921b = (android.widget.TextView) view.findViewById(android.R.id.text2);
            this.f7922c = (android.widget.ImageView) view.findViewById(android.R.id.icon1);
            this.f7923d = (android.widget.ImageView) view.findViewById(android.R.id.icon2);
            this.f7924e = (android.widget.ImageView) view.findViewById(n.AbstractC2965f.f29051q);
        }
    }

    public Q(android.content.Context context, androidx.appcompat.widget.SearchView searchView, android.app.SearchableInfo searchableInfo, java.util.WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f7907X = false;
        this.f7909Y = 1;
        this.f7906W0 = -1;
        this.f7908X0 = -1;
        this.f7910Y0 = -1;
        this.f7912Z0 = -1;
        this.f7913a1 = -1;
        this.f7914b1 = -1;
        this.f7915l = searchView;
        this.f7916v = searchableInfo;
        this.f7919y = searchView.getSuggestionCommitIconResId();
        this.f7917w = context;
        this.f7918x = weakHashMap;
    }

    private void A(java.lang.String str, android.graphics.drawable.Drawable drawable) {
        if (drawable != null) {
            this.f7918x.put(str, drawable.getConstantState());
        }
    }

    private void B(android.database.Cursor cursor) {
        android.os.Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private android.graphics.drawable.Drawable k(java.lang.String str) {
        android.graphics.drawable.Drawable.ConstantState constantState = (android.graphics.drawable.Drawable.ConstantState) this.f7918x.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private java.lang.CharSequence l(java.lang.CharSequence charSequence) {
        if (this.f7911Z == null) {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            this.f7917w.getTheme().resolveAttribute(n.AbstractC2960a.f28923J, typedValue, true);
            this.f7911Z = this.f7917w.getResources().getColorStateList(typedValue.resourceId);
        }
        android.text.SpannableString spannableString = new android.text.SpannableString(charSequence);
        spannableString.setSpan(new android.text.style.TextAppearanceSpan(null, 0, 0, this.f7911Z, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private android.graphics.drawable.Drawable m(android.content.ComponentName componentName) {
        android.content.pm.PackageManager packageManager = this.f7917w.getPackageManager();
        try {
            android.content.pm.ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            android.graphics.drawable.Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            android.util.Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            android.util.Log.w("SuggestionsAdapter", e9.toString());
            return null;
        }
    }

    private android.graphics.drawable.Drawable n(android.content.ComponentName componentName) {
        java.lang.String flattenToShortString = componentName.flattenToShortString();
        if (!this.f7918x.containsKey(flattenToShortString)) {
            android.graphics.drawable.Drawable m9 = m(componentName);
            this.f7918x.put(flattenToShortString, m9 != null ? m9.getConstantState() : null);
            return m9;
        }
        android.graphics.drawable.Drawable.ConstantState constantState = (android.graphics.drawable.Drawable.ConstantState) this.f7918x.get(flattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f7917w.getResources());
    }

    public static java.lang.String o(android.database.Cursor cursor, java.lang.String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private android.graphics.drawable.Drawable p() {
        android.graphics.drawable.Drawable n9 = n(this.f7916v.getSearchActivity());
        return n9 != null ? n9 : this.f7917w.getPackageManager().getDefaultActivityIcon();
    }

    private android.graphics.drawable.Drawable q(android.net.Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (android.content.res.Resources.NotFoundException unused) {
                    throw new java.io.FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            java.io.InputStream openInputStream = this.f7917w.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new java.io.FileNotFoundException("Failed to open " + uri);
            }
            try {
                android.graphics.drawable.Drawable createFromStream = android.graphics.drawable.Drawable.createFromStream(openInputStream, null);
                try {
                    return createFromStream;
                } catch (java.io.IOException e9) {
                    return createFromStream;
                }
            } finally {
                try {
                    openInputStream.close();
                } catch (java.io.IOException e92) {
                    android.util.Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e92);
                }
            }
        } catch (java.io.FileNotFoundException e10) {
            android.util.Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e10.getMessage());
            return null;
        }
        android.util.Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e10.getMessage());
        return null;
    }

    private android.graphics.drawable.Drawable s(java.lang.String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = java.lang.Integer.parseInt(str);
            java.lang.String str2 = "android.resource://" + this.f7917w.getPackageName() + "/" + parseInt;
            android.graphics.drawable.Drawable k9 = k(str2);
            if (k9 != null) {
                return k9;
            }
            android.graphics.drawable.Drawable f9 = androidx.core.content.b.f(this.f7917w, parseInt);
            A(str2, f9);
            return f9;
        } catch (android.content.res.Resources.NotFoundException unused) {
            android.util.Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (java.lang.NumberFormatException unused2) {
            android.graphics.drawable.Drawable k10 = k(str);
            if (k10 != null) {
                return k10;
            }
            android.graphics.drawable.Drawable q9 = q(android.net.Uri.parse(str));
            A(str, q9);
            return q9;
        }
    }

    private android.graphics.drawable.Drawable t(android.database.Cursor cursor) {
        int i9 = this.f7912Z0;
        if (i9 == -1) {
            return null;
        }
        android.graphics.drawable.Drawable s9 = s(cursor.getString(i9));
        return s9 != null ? s9 : p();
    }

    private android.graphics.drawable.Drawable u(android.database.Cursor cursor) {
        int i9 = this.f7913a1;
        if (i9 == -1) {
            return null;
        }
        return s(cursor.getString(i9));
    }

    private static java.lang.String w(android.database.Cursor cursor, int i9) {
        if (i9 == -1) {
            return null;
        }
        try {
            return cursor.getString(i9);
        } catch (java.lang.Exception e9) {
            android.util.Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e9);
            return null;
        }
    }

    private void y(android.widget.ImageView imageView, android.graphics.drawable.Drawable drawable, int i9) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i9);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(android.widget.TextView textView, java.lang.CharSequence charSequence) {
        textView.setText(charSequence);
        if (android.text.TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // a0.AbstractC0747a, a0.b.a
    public void a(android.database.Cursor cursor) {
        if (this.f7907X) {
            android.util.Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f7906W0 = cursor.getColumnIndex("suggest_text_1");
                this.f7908X0 = cursor.getColumnIndex("suggest_text_2");
                this.f7910Y0 = cursor.getColumnIndex("suggest_text_2_url");
                this.f7912Z0 = cursor.getColumnIndex("suggest_icon_1");
                this.f7913a1 = cursor.getColumnIndex("suggest_icon_2");
                this.f7914b1 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (java.lang.Exception e9) {
            android.util.Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e9);
        }
    }

    @Override // a0.AbstractC0747a, a0.b.a
    public java.lang.CharSequence c(android.database.Cursor cursor) {
        java.lang.String o9;
        java.lang.String o10;
        if (cursor == null) {
            return null;
        }
        java.lang.String o11 = o(cursor, "suggest_intent_query");
        if (o11 != null) {
            return o11;
        }
        if (this.f7916v.shouldRewriteQueryFromData() && (o10 = o(cursor, "suggest_intent_data")) != null) {
            return o10;
        }
        if (!this.f7916v.shouldRewriteQueryFromText() || (o9 = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return o9;
    }

    @Override // a0.b.a
    public android.database.Cursor d(java.lang.CharSequence charSequence) {
        java.lang.String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f7915l.getVisibility() == 0 && this.f7915l.getWindowVisibility() == 0) {
            try {
                android.database.Cursor v9 = v(this.f7916v, charSequence2, 50);
                if (v9 != null) {
                    v9.getCount();
                    return v9;
                }
            } catch (java.lang.RuntimeException e9) {
                android.util.Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e9);
            }
        }
        return null;
    }

    @Override // a0.AbstractC0747a
    public void e(android.view.View view, android.content.Context context, android.database.Cursor cursor) {
        androidx.appcompat.widget.Q.a aVar = (androidx.appcompat.widget.Q.a) view.getTag();
        int i9 = this.f7914b1;
        int i10 = i9 != -1 ? cursor.getInt(i9) : 0;
        if (aVar.f7920a != null) {
            z(aVar.f7920a, w(cursor, this.f7906W0));
        }
        if (aVar.f7921b != null) {
            java.lang.String w9 = w(cursor, this.f7910Y0);
            java.lang.CharSequence l9 = w9 != null ? l(w9) : w(cursor, this.f7908X0);
            if (android.text.TextUtils.isEmpty(l9)) {
                android.widget.TextView textView = aVar.f7920a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f7920a.setMaxLines(2);
                }
            } else {
                android.widget.TextView textView2 = aVar.f7920a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f7920a.setMaxLines(1);
                }
            }
            z(aVar.f7921b, l9);
        }
        android.widget.ImageView imageView = aVar.f7922c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        android.widget.ImageView imageView2 = aVar.f7923d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i11 = this.f7909Y;
        if (i11 != 2 && (i11 != 1 || (i10 & 1) == 0)) {
            aVar.f7924e.setVisibility(8);
            return;
        }
        aVar.f7924e.setVisibility(0);
        aVar.f7924e.setTag(aVar.f7920a.getText());
        aVar.f7924e.setOnClickListener(this);
    }

    @Override // a0.AbstractC0747a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public android.view.View getDropDownView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i9, view, viewGroup);
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e9);
            android.view.View g9 = g(this.f7917w, b(), viewGroup);
            if (g9 != null) {
                ((androidx.appcompat.widget.Q.a) g9.getTag()).f7920a.setText(e9.toString());
            }
            return g9;
        }
    }

    @Override // a0.AbstractC0747a, android.widget.Adapter
    public android.view.View getView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
        try {
            return super.getView(i9, view, viewGroup);
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e9);
            android.view.View h9 = h(this.f7917w, b(), viewGroup);
            if (h9 != null) {
                ((androidx.appcompat.widget.Q.a) h9.getTag()).f7920a.setText(e9.toString());
            }
            return h9;
        }
    }

    @Override // a0.c, a0.AbstractC0747a
    public android.view.View h(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup) {
        android.view.View h9 = super.h(context, cursor, viewGroup);
        h9.setTag(new androidx.appcompat.widget.Q.a(h9));
        ((android.widget.ImageView) h9.findViewById(n.AbstractC2965f.f29051q)).setImageResource(this.f7919y);
        return h9;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        B(b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        B(b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View view) {
        java.lang.Object tag = view.getTag();
        if (tag instanceof java.lang.CharSequence) {
            this.f7915l.U((java.lang.CharSequence) tag);
        }
    }

    android.graphics.drawable.Drawable r(android.net.Uri uri) {
        int parseInt;
        java.lang.String authority = uri.getAuthority();
        if (android.text.TextUtils.isEmpty(authority)) {
            throw new java.io.FileNotFoundException("No authority: " + uri);
        }
        try {
            android.content.res.Resources resourcesForApplication = this.f7917w.getPackageManager().getResourcesForApplication(authority);
            java.util.List<java.lang.String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new java.io.FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = java.lang.Integer.parseInt(pathSegments.get(0));
                } catch (java.lang.NumberFormatException unused) {
                    throw new java.io.FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new java.io.FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new java.io.FileNotFoundException("No resource found for: " + uri);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused2) {
            throw new java.io.FileNotFoundException("No package found for authority: " + uri);
        }
    }

    android.database.Cursor v(android.app.SearchableInfo searchableInfo, java.lang.String str, int i9) {
        java.lang.String suggestAuthority;
        java.lang.String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        android.net.Uri.Builder fragment = new android.net.Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        java.lang.String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        java.lang.String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new java.lang.String[]{str};
        } else {
            fragment.appendPath(str);
        }
        java.lang.String[] strArr2 = strArr;
        if (i9 > 0) {
            fragment.appendQueryParameter("limit", java.lang.String.valueOf(i9));
        }
        return this.f7917w.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    public void x(int i9) {
        this.f7909Y = i9;
    }
}
