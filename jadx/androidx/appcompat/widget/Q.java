package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import n.AbstractC2186a;
import n.AbstractC2191f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class Q extends a0.c implements View.OnClickListener {

    /* renamed from: W0, reason: collision with root package name */
    private int f4963W0;

    /* renamed from: X, reason: collision with root package name */
    private boolean f4964X;

    /* renamed from: X0, reason: collision with root package name */
    private int f4965X0;

    /* renamed from: Y, reason: collision with root package name */
    private int f4966Y;

    /* renamed from: Y0, reason: collision with root package name */
    private int f4967Y0;

    /* renamed from: Z, reason: collision with root package name */
    private ColorStateList f4968Z;

    /* renamed from: Z0, reason: collision with root package name */
    private int f4969Z0;

    /* renamed from: a1, reason: collision with root package name */
    private int f4970a1;

    /* renamed from: b1, reason: collision with root package name */
    private int f4971b1;

    /* renamed from: l, reason: collision with root package name */
    private final SearchView f4972l;

    /* renamed from: v, reason: collision with root package name */
    private final SearchableInfo f4973v;

    /* renamed from: w, reason: collision with root package name */
    private final Context f4974w;

    /* renamed from: x, reason: collision with root package name */
    private final WeakHashMap f4975x;

    /* renamed from: y, reason: collision with root package name */
    private final int f4976y;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final TextView f4977a;

        /* renamed from: b, reason: collision with root package name */
        public final TextView f4978b;

        /* renamed from: c, reason: collision with root package name */
        public final ImageView f4979c;

        /* renamed from: d, reason: collision with root package name */
        public final ImageView f4980d;

        /* renamed from: e, reason: collision with root package name */
        public final ImageView f4981e;

        public a(View view) {
            this.f4977a = (TextView) view.findViewById(R.id.text1);
            this.f4978b = (TextView) view.findViewById(R.id.text2);
            this.f4979c = (ImageView) view.findViewById(R.id.icon1);
            this.f4980d = (ImageView) view.findViewById(R.id.icon2);
            this.f4981e = (ImageView) view.findViewById(AbstractC2191f.f22043q);
        }
    }

    public Q(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f4964X = false;
        this.f4966Y = 1;
        this.f4963W0 = -1;
        this.f4965X0 = -1;
        this.f4967Y0 = -1;
        this.f4969Z0 = -1;
        this.f4970a1 = -1;
        this.f4971b1 = -1;
        this.f4972l = searchView;
        this.f4973v = searchableInfo;
        this.f4976y = searchView.getSuggestionCommitIconResId();
        this.f4974w = context;
        this.f4975x = weakHashMap;
    }

    private void A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f4975x.put(str, drawable.getConstantState());
        }
    }

    private void B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable k(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f4975x.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence l(CharSequence charSequence) {
        if (this.f4968Z == null) {
            TypedValue typedValue = new TypedValue();
            this.f4974w.getTheme().resolveAttribute(AbstractC2186a.f21915J, typedValue, true);
            this.f4968Z = this.f4974w.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f4968Z, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable m(ComponentName componentName) {
        PackageManager packageManager = this.f4974w.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e5) {
            Log.w("SuggestionsAdapter", e5.toString());
            return null;
        }
    }

    private Drawable n(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        if (!this.f4975x.containsKey(flattenToShortString)) {
            Drawable m5 = m(componentName);
            this.f4975x.put(flattenToShortString, m5 != null ? m5.getConstantState() : null);
            return m5;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f4975x.get(flattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f4974w.getResources());
    }

    public static String o(Cursor cursor, String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private Drawable p() {
        Drawable n5 = n(this.f4973v.getSearchActivity());
        return n5 != null ? n5 : this.f4974w.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.f4974w.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                try {
                    return createFromStream;
                } catch (IOException e5) {
                    return createFromStream;
                }
            } finally {
                try {
                    openInputStream.close();
                } catch (IOException e52) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e52);
                }
            }
        } catch (FileNotFoundException e6) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e6.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e6.getMessage());
        return null;
    }

    private Drawable s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f4974w.getPackageName() + "/" + parseInt;
            Drawable k5 = k(str2);
            if (k5 != null) {
                return k5;
            }
            Drawable f5 = androidx.core.content.b.f(this.f4974w, parseInt);
            A(str2, f5);
            return f5;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable k6 = k(str);
            if (k6 != null) {
                return k6;
            }
            Drawable q5 = q(Uri.parse(str));
            A(str, q5);
            return q5;
        }
    }

    private Drawable t(Cursor cursor) {
        int i5 = this.f4969Z0;
        if (i5 == -1) {
            return null;
        }
        Drawable s5 = s(cursor.getString(i5));
        return s5 != null ? s5 : p();
    }

    private Drawable u(Cursor cursor) {
        int i5 = this.f4970a1;
        if (i5 == -1) {
            return null;
        }
        return s(cursor.getString(i5));
    }

    private static String w(Cursor cursor, int i5) {
        if (i5 == -1) {
            return null;
        }
        try {
            return cursor.getString(i5);
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e5);
            return null;
        }
    }

    private void y(ImageView imageView, Drawable drawable, int i5) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i5);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // a0.AbstractC0432a, a0.b.a
    public void a(Cursor cursor) {
        if (this.f4964X) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f4963W0 = cursor.getColumnIndex("suggest_text_1");
                this.f4965X0 = cursor.getColumnIndex("suggest_text_2");
                this.f4967Y0 = cursor.getColumnIndex("suggest_text_2_url");
                this.f4969Z0 = cursor.getColumnIndex("suggest_icon_1");
                this.f4970a1 = cursor.getColumnIndex("suggest_icon_2");
                this.f4971b1 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e5);
        }
    }

    @Override // a0.AbstractC0432a, a0.b.a
    public CharSequence c(Cursor cursor) {
        String o5;
        String o6;
        if (cursor == null) {
            return null;
        }
        String o7 = o(cursor, "suggest_intent_query");
        if (o7 != null) {
            return o7;
        }
        if (this.f4973v.shouldRewriteQueryFromData() && (o6 = o(cursor, "suggest_intent_data")) != null) {
            return o6;
        }
        if (!this.f4973v.shouldRewriteQueryFromText() || (o5 = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return o5;
    }

    @Override // a0.b.a
    public Cursor d(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f4972l.getVisibility() == 0 && this.f4972l.getWindowVisibility() == 0) {
            try {
                Cursor v5 = v(this.f4973v, charSequence2, 50);
                if (v5 != null) {
                    v5.getCount();
                    return v5;
                }
            } catch (RuntimeException e5) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e5);
            }
        }
        return null;
    }

    @Override // a0.AbstractC0432a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i5 = this.f4971b1;
        int i6 = i5 != -1 ? cursor.getInt(i5) : 0;
        if (aVar.f4977a != null) {
            z(aVar.f4977a, w(cursor, this.f4963W0));
        }
        if (aVar.f4978b != null) {
            String w5 = w(cursor, this.f4967Y0);
            CharSequence l5 = w5 != null ? l(w5) : w(cursor, this.f4965X0);
            if (TextUtils.isEmpty(l5)) {
                TextView textView = aVar.f4977a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f4977a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f4977a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f4977a.setMaxLines(1);
                }
            }
            z(aVar.f4978b, l5);
        }
        ImageView imageView = aVar.f4979c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        ImageView imageView2 = aVar.f4980d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i7 = this.f4966Y;
        if (i7 != 2 && (i7 != 1 || (i6 & 1) == 0)) {
            aVar.f4981e.setVisibility(8);
            return;
        }
        aVar.f4981e.setVisibility(0);
        aVar.f4981e.setTag(aVar.f4977a.getText());
        aVar.f4981e.setOnClickListener(this);
    }

    @Override // a0.AbstractC0432a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i5, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i5, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View g5 = g(this.f4974w, b(), viewGroup);
            if (g5 != null) {
                ((a) g5.getTag()).f4977a.setText(e5.toString());
            }
            return g5;
        }
    }

    @Override // a0.AbstractC0432a, android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i5, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View h5 = h(this.f4974w, b(), viewGroup);
            if (h5 != null) {
                ((a) h5.getTag()).f4977a.setText(e5.toString());
            }
            return h5;
        }
    }

    @Override // a0.c, a0.AbstractC0432a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View h5 = super.h(context, cursor, viewGroup);
        h5.setTag(new a(h5));
        ((ImageView) h5.findViewById(AbstractC2191f.f22043q)).setImageResource(this.f4976y);
        return h5;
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
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f4972l.U((CharSequence) tag);
        }
    }

    Drawable r(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f4974w.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor v(SearchableInfo searchableInfo, String str, int i5) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i5 > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i5));
        }
        return this.f4974w.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    public void x(int i5) {
        this.f4966Y = i5;
    }
}
