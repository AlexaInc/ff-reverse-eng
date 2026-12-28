package androidx.appcompat.widget;

import a0.AbstractC0432a;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import n.AbstractC2186a;
import n.AbstractC2189d;
import n.AbstractC2191f;
import n.AbstractC2192g;
import n.AbstractC2193h;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SearchView extends I implements androidx.appcompat.view.c {

    /* renamed from: Q1, reason: collision with root package name */
    static final o f4992Q1;

    /* renamed from: A1, reason: collision with root package name */
    private boolean f4993A1;

    /* renamed from: B1, reason: collision with root package name */
    private CharSequence f4994B1;

    /* renamed from: C1, reason: collision with root package name */
    private CharSequence f4995C1;

    /* renamed from: D1, reason: collision with root package name */
    private boolean f4996D1;

    /* renamed from: E1, reason: collision with root package name */
    private int f4997E1;

    /* renamed from: F1, reason: collision with root package name */
    SearchableInfo f4998F1;

    /* renamed from: G1, reason: collision with root package name */
    private Bundle f4999G1;

    /* renamed from: H1, reason: collision with root package name */
    private final Runnable f5000H1;

    /* renamed from: I1, reason: collision with root package name */
    private Runnable f5001I1;

    /* renamed from: J1, reason: collision with root package name */
    private final WeakHashMap f5002J1;

    /* renamed from: K1, reason: collision with root package name */
    private final View.OnClickListener f5003K1;

    /* renamed from: L1, reason: collision with root package name */
    View.OnKeyListener f5004L1;

    /* renamed from: M1, reason: collision with root package name */
    private final TextView.OnEditorActionListener f5005M1;

    /* renamed from: N1, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f5006N1;

    /* renamed from: O1, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f5007O1;

    /* renamed from: P1, reason: collision with root package name */
    private TextWatcher f5008P1;

    /* renamed from: W0, reason: collision with root package name */
    private final View f5009W0;

    /* renamed from: X0, reason: collision with root package name */
    private final View f5010X0;

    /* renamed from: Y0, reason: collision with root package name */
    private final View f5011Y0;

    /* renamed from: Z0, reason: collision with root package name */
    final ImageView f5012Z0;

    /* renamed from: a1, reason: collision with root package name */
    final ImageView f5013a1;

    /* renamed from: b1, reason: collision with root package name */
    final ImageView f5014b1;

    /* renamed from: c1, reason: collision with root package name */
    final ImageView f5015c1;

    /* renamed from: d1, reason: collision with root package name */
    private final View f5016d1;

    /* renamed from: e1, reason: collision with root package name */
    private p f5017e1;

    /* renamed from: f1, reason: collision with root package name */
    private Rect f5018f1;

    /* renamed from: g1, reason: collision with root package name */
    private Rect f5019g1;

    /* renamed from: h1, reason: collision with root package name */
    private int[] f5020h1;

    /* renamed from: i1, reason: collision with root package name */
    private int[] f5021i1;

    /* renamed from: j1, reason: collision with root package name */
    private final ImageView f5022j1;

    /* renamed from: k1, reason: collision with root package name */
    private final Drawable f5023k1;

    /* renamed from: l1, reason: collision with root package name */
    private final int f5024l1;

    /* renamed from: m1, reason: collision with root package name */
    private final int f5025m1;

    /* renamed from: n1, reason: collision with root package name */
    private final Intent f5026n1;

    /* renamed from: o1, reason: collision with root package name */
    private final Intent f5027o1;

    /* renamed from: p1, reason: collision with root package name */
    private final CharSequence f5028p1;

    /* renamed from: q1, reason: collision with root package name */
    View.OnFocusChangeListener f5029q1;

    /* renamed from: r1, reason: collision with root package name */
    private View.OnClickListener f5030r1;

    /* renamed from: s1, reason: collision with root package name */
    private boolean f5031s1;

    /* renamed from: t1, reason: collision with root package name */
    private boolean f5032t1;

    /* renamed from: u1, reason: collision with root package name */
    AbstractC0432a f5033u1;

    /* renamed from: v1, reason: collision with root package name */
    private boolean f5034v1;

    /* renamed from: w1, reason: collision with root package name */
    private CharSequence f5035w1;

    /* renamed from: x1, reason: collision with root package name */
    private boolean f5036x1;

    /* renamed from: y, reason: collision with root package name */
    final SearchAutoComplete f5037y;

    /* renamed from: y1, reason: collision with root package name */
    private boolean f5038y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f5039z1;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        boolean f5040c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f5040c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeValue(Boolean.valueOf(this.f5040c));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5040c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class SearchAutoComplete extends C0447c {

        /* renamed from: e, reason: collision with root package name */
        private int f5041e;

        /* renamed from: f, reason: collision with root package name */
        private SearchView f5042f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f5043g;

        /* renamed from: h, reason: collision with root package name */
        final Runnable f5044h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, AbstractC2186a.f21930m);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i5 = configuration.screenWidthDp;
            int i6 = configuration.screenHeightDp;
            if (i5 >= 960 && i6 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i5 < 600) {
                return (i5 < 640 || i6 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f4992Q1.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f5043g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f5043g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f5041e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C0447c, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f5043g) {
                removeCallbacks(this.f5044h);
                post(this.f5044h);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z5, int i5, Rect rect) {
            super.onFocusChanged(z5, i5, rect);
            this.f5042f.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i5, KeyEvent keyEvent) {
            if (i5 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f5042f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i5, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z5) {
            super.onWindowFocusChanged(z5);
            if (z5 && this.f5042f.hasFocus() && getVisibility() == 0) {
                this.f5043g = true;
                if (SearchView.M(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z5) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z5) {
                this.f5043g = false;
                removeCallbacks(this.f5044h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f5043g = true;
                    return;
                }
                this.f5043g = false;
                removeCallbacks(this.f5044h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f5042f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i5) {
            super.setThreshold(i5);
            this.f5041e = i5;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i5) {
            super(context, attributeSet, i5);
            this.f5044h = new a();
            this.f5041e = getThreshold();
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            SearchView.this.Y(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.f0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0432a abstractC0432a = SearchView.this.f5033u1;
            if (abstractC0432a instanceof Q) {
                abstractC0432a.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z5) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f5029q1;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z5);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            SearchView.this.B();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f5012Z0) {
                searchView.V();
                return;
            }
            if (view == searchView.f5014b1) {
                searchView.R();
                return;
            }
            if (view == searchView.f5013a1) {
                searchView.W();
            } else if (view == searchView.f5015c1) {
                searchView.a0();
            } else if (view == searchView.f5037y) {
                searchView.H();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i5, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f4998F1 == null) {
                return false;
            }
            if (searchView.f5037y.isPopupShowing() && SearchView.this.f5037y.getListSelection() != -1) {
                return SearchView.this.X(view, i5, keyEvent);
            }
            if (SearchView.this.f5037y.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i5 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.f5037y.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
            SearchView.this.S(i5, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i5, long j5) {
            SearchView.this.T(i5);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i5) {
            searchAutoComplete.setInputMethodMode(i5);
        }
    }

    public interface l {
    }

    public interface m {
    }

    public interface n {
    }

    private static class o {

        /* renamed from: a, reason: collision with root package name */
        private Method f5056a;

        /* renamed from: b, reason: collision with root package name */
        private Method f5057b;

        /* renamed from: c, reason: collision with root package name */
        private Method f5058c;

        o() {
            this.f5056a = null;
            this.f5057b = null;
            this.f5058c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f5056a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f5057b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f5058c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f5057b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f5056a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f5058c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    private static class p extends TouchDelegate {

        /* renamed from: a, reason: collision with root package name */
        private final View f5059a;

        /* renamed from: b, reason: collision with root package name */
        private final Rect f5060b;

        /* renamed from: c, reason: collision with root package name */
        private final Rect f5061c;

        /* renamed from: d, reason: collision with root package name */
        private final Rect f5062d;

        /* renamed from: e, reason: collision with root package name */
        private final int f5063e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f5064f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f5063e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f5060b = new Rect();
            this.f5062d = new Rect();
            this.f5061c = new Rect();
            a(rect, rect2);
            this.f5059a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f5060b.set(rect);
            this.f5062d.set(rect);
            Rect rect3 = this.f5062d;
            int i5 = this.f5063e;
            rect3.inset(-i5, -i5);
            this.f5061c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z5;
            boolean z6;
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z7 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z6 = this.f5064f;
                    if (z6 && !this.f5062d.contains(x5, y5)) {
                        z7 = z6;
                        z5 = false;
                    }
                } else {
                    if (action == 3) {
                        z6 = this.f5064f;
                        this.f5064f = false;
                    }
                    z5 = true;
                    z7 = false;
                }
                z7 = z6;
                z5 = true;
            } else {
                if (this.f5060b.contains(x5, y5)) {
                    this.f5064f = true;
                    z5 = true;
                }
                z5 = true;
                z7 = false;
            }
            if (!z7) {
                return false;
            }
            if (!z5 || this.f5061c.contains(x5, y5)) {
                Rect rect = this.f5061c;
                motionEvent.setLocation(x5 - rect.left, y5 - rect.top);
            } else {
                motionEvent.setLocation(this.f5059a.getWidth() / 2, this.f5059a.getHeight() / 2);
            }
            return this.f5059a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f4992Q1 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21911F);
    }

    private Intent C(String str, Uri uri, String str2, String str3, int i5, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f4995C1);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f4999G1;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i5 != 0) {
            intent.putExtra("action_key", i5);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f4998F1.getSearchActivity());
        return intent;
    }

    private Intent D(Cursor cursor, int i5, String str) {
        int i6;
        String o5;
        try {
            String o6 = Q.o(cursor, "suggest_intent_action");
            if (o6 == null) {
                o6 = this.f4998F1.getSuggestIntentAction();
            }
            if (o6 == null) {
                o6 = "android.intent.action.SEARCH";
            }
            String str2 = o6;
            String o7 = Q.o(cursor, "suggest_intent_data");
            if (o7 == null) {
                o7 = this.f4998F1.getSuggestIntentData();
            }
            if (o7 != null && (o5 = Q.o(cursor, "suggest_intent_data_id")) != null) {
                o7 = o7 + "/" + Uri.encode(o5);
            }
            return C(str2, o7 == null ? null : Uri.parse(o7), Q.o(cursor, "suggest_intent_extra_data"), Q.o(cursor, "suggest_intent_query"), i5, str);
        } catch (RuntimeException e5) {
            try {
                i6 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i6 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i6 + " returned exception.", e5);
            return null;
        }
    }

    private Intent E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4999G1;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent F(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void G() {
        this.f5037y.dismissDropDown();
    }

    private void I(View view, Rect rect) {
        view.getLocationInWindow(this.f5020h1);
        getLocationInWindow(this.f5021i1);
        int[] iArr = this.f5020h1;
        int i5 = iArr[1];
        int[] iArr2 = this.f5021i1;
        int i6 = i5 - iArr2[1];
        int i7 = iArr[0] - iArr2[0];
        rect.set(i7, i6, view.getWidth() + i7, view.getHeight() + i6);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f5031s1 || this.f5023k1 == null) {
            return charSequence;
        }
        int textSize = (int) (this.f5037y.getTextSize() * 1.25d);
        this.f5023k1.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f5023k1), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        SearchableInfo searchableInfo = this.f4998F1;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = this.f4998F1.getVoiceSearchLaunchWebSearch() ? this.f5026n1 : this.f4998F1.getVoiceSearchLaunchRecognizer() ? this.f5027o1 : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.f5034v1 || this.f4993A1) && !L();
    }

    private void O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e5) {
            Log.e("SearchView", "Failed launch activity: " + intent, e5);
        }
    }

    private boolean Q(int i5, int i6, String str) {
        Cursor b5 = this.f5033u1.b();
        if (b5 == null || !b5.moveToPosition(i5)) {
            return false;
        }
        O(D(b5, i6, str));
        return true;
    }

    private void b0() {
        post(this.f5000H1);
    }

    private void c0(int i5) {
        Editable text = this.f5037y.getText();
        Cursor b5 = this.f5033u1.b();
        if (b5 == null) {
            return;
        }
        if (!b5.moveToPosition(i5)) {
            setQuery(text);
            return;
        }
        CharSequence c5 = this.f5033u1.c(b5);
        if (c5 != null) {
            setQuery(c5);
        } else {
            setQuery(text);
        }
    }

    private void e0() {
        boolean isEmpty = TextUtils.isEmpty(this.f5037y.getText());
        this.f5014b1.setVisibility(!isEmpty || (this.f5031s1 && !this.f4996D1) ? 0 : 8);
        Drawable drawable = this.f5014b1.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f5037y;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(AbstractC2189d.f21957e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(AbstractC2189d.f21958f);
    }

    private void h0() {
        this.f5037y.setThreshold(this.f4998F1.getSuggestThreshold());
        this.f5037y.setImeOptions(this.f4998F1.getImeOptions());
        int inputType = this.f4998F1.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f4998F1.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f5037y.setInputType(inputType);
        AbstractC0432a abstractC0432a = this.f5033u1;
        if (abstractC0432a != null) {
            abstractC0432a.a(null);
        }
        if (this.f4998F1.getSuggestAuthority() != null) {
            Q q5 = new Q(getContext(), this, this.f4998F1, this.f5002J1);
            this.f5033u1 = q5;
            this.f5037y.setAdapter(q5);
            ((Q) this.f5033u1).x(this.f5036x1 ? 2 : 1);
        }
    }

    private void i0() {
        this.f5011Y0.setVisibility((N() && (this.f5013a1.getVisibility() == 0 || this.f5015c1.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z5) {
        this.f5013a1.setVisibility((this.f5034v1 && N() && hasFocus() && (z5 || !this.f4993A1)) ? 0 : 8);
    }

    private void k0(boolean z5) {
        this.f5032t1 = z5;
        int i5 = 8;
        int i6 = z5 ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.f5037y.getText());
        this.f5012Z0.setVisibility(i6);
        j0(!isEmpty);
        this.f5009W0.setVisibility(z5 ? 8 : 0);
        if (this.f5022j1.getDrawable() != null && !this.f5031s1) {
            i5 = 0;
        }
        this.f5022j1.setVisibility(i5);
        e0();
        l0(isEmpty);
        i0();
    }

    private void l0(boolean z5) {
        int i5 = 8;
        if (this.f4993A1 && !L() && z5) {
            this.f5013a1.setVisibility(8);
            i5 = 0;
        }
        this.f5015c1.setVisibility(i5);
    }

    private void setQuery(CharSequence charSequence) {
        this.f5037y.setText(charSequence);
        this.f5037y.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.f5016d1.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f5010X0.getPaddingLeft();
            Rect rect = new Rect();
            boolean b5 = h0.b(this);
            int dimensionPixelSize = this.f5031s1 ? resources.getDimensionPixelSize(AbstractC2189d.f21955c) + resources.getDimensionPixelSize(AbstractC2189d.f21956d) : 0;
            this.f5037y.getDropDownBackground().getPadding(rect);
            this.f5037y.setDropDownHorizontalOffset(b5 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f5037y.setDropDownWidth((((this.f5016d1.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f5037y);
            return;
        }
        o oVar = f4992Q1;
        oVar.b(this.f5037y);
        oVar.a(this.f5037y);
    }

    public boolean L() {
        return this.f5032t1;
    }

    void P(int i5, String str, String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i5, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.f5037y.getText())) {
            this.f5037y.setText("");
            this.f5037y.requestFocus();
            this.f5037y.setImeVisibility(true);
        } else if (this.f5031s1) {
            clearFocus();
            k0(true);
        }
    }

    boolean S(int i5, int i6, String str) {
        Q(i5, 0, null);
        this.f5037y.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i5) {
        c0(i5);
        return true;
    }

    protected void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f5037y.requestFocus();
        this.f5037y.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f5030r1;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.f5037y.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f4998F1 != null) {
            P(0, null, text.toString());
        }
        this.f5037y.setImeVisibility(false);
        G();
    }

    boolean X(View view, int i5, KeyEvent keyEvent) {
        if (this.f4998F1 != null && this.f5033u1 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i5 == 66 || i5 == 84 || i5 == 61) {
                return S(this.f5037y.getListSelection(), 0, null);
            }
            if (i5 == 21 || i5 == 22) {
                this.f5037y.setSelection(i5 == 21 ? 0 : this.f5037y.length());
                this.f5037y.setListSelection(0);
                this.f5037y.clearListSelection();
                this.f5037y.b();
                return true;
            }
            if (i5 == 19) {
                this.f5037y.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.f5037y.getText();
        this.f4995C1 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        j0(!isEmpty);
        l0(isEmpty);
        e0();
        i0();
        this.f4994B1 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f5037y.hasFocus()) {
            H();
        }
    }

    void a0() {
        SearchableInfo searchableInfo = this.f4998F1;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(F(this.f5026n1, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(E(this.f5027o1, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void c() {
        if (this.f4996D1) {
            return;
        }
        this.f4996D1 = true;
        int imeOptions = this.f5037y.getImeOptions();
        this.f4997E1 = imeOptions;
        this.f5037y.setImeOptions(imeOptions | 33554432);
        this.f5037y.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f5038y1 = true;
        super.clearFocus();
        this.f5037y.clearFocus();
        this.f5037y.setImeVisibility(false);
        this.f5038y1 = false;
    }

    public void d0(CharSequence charSequence, boolean z5) {
        this.f5037y.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f5037y;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f4995C1 = charSequence;
        }
        if (!z5 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    @Override // androidx.appcompat.view.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f5037y.setImeOptions(this.f4997E1);
        this.f4996D1 = false;
    }

    void f0() {
        int[] iArr = this.f5037y.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f5010X0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f5011Y0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f5037y.getImeOptions();
    }

    public int getInputType() {
        return this.f5037y.getInputType();
    }

    public int getMaxWidth() {
        return this.f5039z1;
    }

    public CharSequence getQuery() {
        return this.f5037y.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f5035w1;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f4998F1;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f5028p1 : getContext().getText(this.f4998F1.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f5025m1;
    }

    int getSuggestionRowLayout() {
        return this.f5024l1;
    }

    public AbstractC0432a getSuggestionsAdapter() {
        return this.f5033u1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f5000H1);
        post(this.f5001I1);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.I, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        if (z5) {
            I(this.f5037y, this.f5018f1);
            Rect rect = this.f5019g1;
            Rect rect2 = this.f5018f1;
            rect.set(rect2.left, 0, rect2.right, i8 - i6);
            p pVar = this.f5017e1;
            if (pVar != null) {
                pVar.a(this.f5019g1, this.f5018f1);
                return;
            }
            p pVar2 = new p(this.f5019g1, this.f5018f1, this.f5037y);
            this.f5017e1 = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.I, android.view.View
    protected void onMeasure(int i5, int i6) {
        int i7;
        if (L()) {
            super.onMeasure(i5, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode == Integer.MIN_VALUE) {
            int i8 = this.f5039z1;
            size = i8 > 0 ? Math.min(i8, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f5039z1;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i7 = this.f5039z1) > 0) {
            size = Math.min(i7, size);
        }
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        k0(savedState.f5040c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5040c = L();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i5, Rect rect) {
        if (this.f5038y1 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i5, rect);
        }
        boolean requestFocus = this.f5037y.requestFocus(i5, rect);
        if (requestFocus) {
            k0(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f4999G1 = bundle;
    }

    public void setIconified(boolean z5) {
        if (z5) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z5) {
        if (this.f5031s1 == z5) {
            return;
        }
        this.f5031s1 = z5;
        k0(z5);
        g0();
    }

    public void setImeOptions(int i5) {
        this.f5037y.setImeOptions(i5);
    }

    public void setInputType(int i5) {
        this.f5037y.setInputType(i5);
    }

    public void setMaxWidth(int i5) {
        this.f5039z1 = i5;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f5029q1 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f5030r1 = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f5035w1 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z5) {
        this.f5036x1 = z5;
        AbstractC0432a abstractC0432a = this.f5033u1;
        if (abstractC0432a instanceof Q) {
            ((Q) abstractC0432a).x(z5 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f4998F1 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean K5 = K();
        this.f4993A1 = K5;
        if (K5) {
            this.f5037y.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z5) {
        this.f5034v1 = z5;
        k0(L());
    }

    public void setSuggestionsAdapter(AbstractC0432a abstractC0432a) {
        this.f5033u1 = abstractC0432a;
        this.f5037y.setAdapter(abstractC0432a);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f5018f1 = new Rect();
        this.f5019g1 = new Rect();
        this.f5020h1 = new int[2];
        this.f5021i1 = new int[2];
        this.f5000H1 = new b();
        this.f5001I1 = new c();
        this.f5002J1 = new WeakHashMap();
        f fVar = new f();
        this.f5003K1 = fVar;
        this.f5004L1 = new g();
        h hVar = new h();
        this.f5005M1 = hVar;
        i iVar = new i();
        this.f5006N1 = iVar;
        j jVar = new j();
        this.f5007O1 = jVar;
        this.f5008P1 = new a();
        W v5 = W.v(context, attributeSet, n.j.f22243f2, i5, 0);
        W.X.m0(this, context, n.j.f22243f2, attributeSet, v5.r(), i5, 0);
        LayoutInflater.from(context).inflate(v5.n(n.j.f22293p2, AbstractC2192g.f22070r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(AbstractC2191f.f22014D);
        this.f5037y = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f5009W0 = findViewById(AbstractC2191f.f22052z);
        View findViewById = findViewById(AbstractC2191f.f22013C);
        this.f5010X0 = findViewById;
        View findViewById2 = findViewById(AbstractC2191f.f22020J);
        this.f5011Y0 = findViewById2;
        ImageView imageView = (ImageView) findViewById(AbstractC2191f.f22050x);
        this.f5012Z0 = imageView;
        ImageView imageView2 = (ImageView) findViewById(AbstractC2191f.f22011A);
        this.f5013a1 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(AbstractC2191f.f22051y);
        this.f5014b1 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(AbstractC2191f.f22015E);
        this.f5015c1 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(AbstractC2191f.f22012B);
        this.f5022j1 = imageView5;
        W.X.s0(findViewById, v5.g(n.j.f22298q2));
        W.X.s0(findViewById2, v5.g(n.j.f22318u2));
        imageView.setImageDrawable(v5.g(n.j.f22313t2));
        imageView2.setImageDrawable(v5.g(n.j.f22283n2));
        imageView3.setImageDrawable(v5.g(n.j.f22268k2));
        imageView4.setImageDrawable(v5.g(n.j.f22328w2));
        imageView5.setImageDrawable(v5.g(n.j.f22313t2));
        this.f5023k1 = v5.g(n.j.f22308s2);
        b0.a(imageView, getResources().getString(AbstractC2193h.f22086n));
        this.f5024l1 = v5.n(n.j.f22323v2, AbstractC2192g.f22069q);
        this.f5025m1 = v5.n(n.j.f22273l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f5008P1);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f5004L1);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(v5.a(n.j.f22288o2, true));
        int f5 = v5.f(n.j.f22253h2, -1);
        if (f5 != -1) {
            setMaxWidth(f5);
        }
        this.f5028p1 = v5.p(n.j.f22278m2);
        this.f5035w1 = v5.p(n.j.f22303r2);
        int k5 = v5.k(n.j.f22263j2, -1);
        if (k5 != -1) {
            setImeOptions(k5);
        }
        int k6 = v5.k(n.j.f22258i2, -1);
        if (k6 != -1) {
            setInputType(k6);
        }
        setFocusable(v5.a(n.j.f22248g2, true));
        v5.x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f5026n1 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f5027o1 = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f5016d1 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f5031s1);
        g0();
    }
}
