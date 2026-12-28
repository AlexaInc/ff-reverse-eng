package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SearchView extends androidx.appcompat.widget.I implements androidx.appcompat.view.c {

    /* renamed from: Q1, reason: collision with root package name */
    static final androidx.appcompat.widget.SearchView.o f7935Q1;

    /* renamed from: A1, reason: collision with root package name */
    private boolean f7936A1;

    /* renamed from: B1, reason: collision with root package name */
    private java.lang.CharSequence f7937B1;

    /* renamed from: C1, reason: collision with root package name */
    private java.lang.CharSequence f7938C1;

    /* renamed from: D1, reason: collision with root package name */
    private boolean f7939D1;

    /* renamed from: E1, reason: collision with root package name */
    private int f7940E1;

    /* renamed from: F1, reason: collision with root package name */
    android.app.SearchableInfo f7941F1;

    /* renamed from: G1, reason: collision with root package name */
    private android.os.Bundle f7942G1;

    /* renamed from: H1, reason: collision with root package name */
    private final java.lang.Runnable f7943H1;

    /* renamed from: I1, reason: collision with root package name */
    private java.lang.Runnable f7944I1;

    /* renamed from: J1, reason: collision with root package name */
    private final java.util.WeakHashMap f7945J1;

    /* renamed from: K1, reason: collision with root package name */
    private final android.view.View.OnClickListener f7946K1;

    /* renamed from: L1, reason: collision with root package name */
    android.view.View.OnKeyListener f7947L1;

    /* renamed from: M1, reason: collision with root package name */
    private final android.widget.TextView.OnEditorActionListener f7948M1;

    /* renamed from: N1, reason: collision with root package name */
    private final android.widget.AdapterView.OnItemClickListener f7949N1;

    /* renamed from: O1, reason: collision with root package name */
    private final android.widget.AdapterView.OnItemSelectedListener f7950O1;

    /* renamed from: P1, reason: collision with root package name */
    private android.text.TextWatcher f7951P1;

    /* renamed from: W0, reason: collision with root package name */
    private final android.view.View f7952W0;

    /* renamed from: X0, reason: collision with root package name */
    private final android.view.View f7953X0;

    /* renamed from: Y0, reason: collision with root package name */
    private final android.view.View f7954Y0;

    /* renamed from: Z0, reason: collision with root package name */
    final android.widget.ImageView f7955Z0;

    /* renamed from: a1, reason: collision with root package name */
    final android.widget.ImageView f7956a1;

    /* renamed from: b1, reason: collision with root package name */
    final android.widget.ImageView f7957b1;

    /* renamed from: c1, reason: collision with root package name */
    final android.widget.ImageView f7958c1;

    /* renamed from: d1, reason: collision with root package name */
    private final android.view.View f7959d1;

    /* renamed from: e1, reason: collision with root package name */
    private androidx.appcompat.widget.SearchView.p f7960e1;

    /* renamed from: f1, reason: collision with root package name */
    private android.graphics.Rect f7961f1;

    /* renamed from: g1, reason: collision with root package name */
    private android.graphics.Rect f7962g1;

    /* renamed from: h1, reason: collision with root package name */
    private int[] f7963h1;

    /* renamed from: i1, reason: collision with root package name */
    private int[] f7964i1;

    /* renamed from: j1, reason: collision with root package name */
    private final android.widget.ImageView f7965j1;

    /* renamed from: k1, reason: collision with root package name */
    private final android.graphics.drawable.Drawable f7966k1;

    /* renamed from: l1, reason: collision with root package name */
    private final int f7967l1;

    /* renamed from: m1, reason: collision with root package name */
    private final int f7968m1;

    /* renamed from: n1, reason: collision with root package name */
    private final android.content.Intent f7969n1;

    /* renamed from: o1, reason: collision with root package name */
    private final android.content.Intent f7970o1;

    /* renamed from: p1, reason: collision with root package name */
    private final java.lang.CharSequence f7971p1;

    /* renamed from: q1, reason: collision with root package name */
    android.view.View.OnFocusChangeListener f7972q1;

    /* renamed from: r1, reason: collision with root package name */
    private android.view.View.OnClickListener f7973r1;

    /* renamed from: s1, reason: collision with root package name */
    private boolean f7974s1;

    /* renamed from: t1, reason: collision with root package name */
    private boolean f7975t1;

    /* renamed from: u1, reason: collision with root package name */
    a0.AbstractC0747a f7976u1;

    /* renamed from: v1, reason: collision with root package name */
    private boolean f7977v1;

    /* renamed from: w1, reason: collision with root package name */
    private java.lang.CharSequence f7978w1;

    /* renamed from: x1, reason: collision with root package name */
    private boolean f7979x1;

    /* renamed from: y, reason: collision with root package name */
    final androidx.appcompat.widget.SearchView.SearchAutoComplete f7980y;

    /* renamed from: y1, reason: collision with root package name */
    private boolean f7981y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f7982z1;

    static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final android.os.Parcelable.Creator<androidx.appcompat.widget.SearchView.SavedState> CREATOR = new androidx.appcompat.widget.SearchView.SavedState.a();

        /* renamed from: c, reason: collision with root package name */
        boolean f7983c;

        class a implements android.os.Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.appcompat.widget.SearchView.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.appcompat.widget.SearchView.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.appcompat.widget.SearchView.SavedState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
                return new androidx.appcompat.widget.SearchView.SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public androidx.appcompat.widget.SearchView.SavedState[] newArray(int i9) {
                return new androidx.appcompat.widget.SearchView.SavedState[i9];
            }
        }

        SavedState(android.os.Parcelable parcelable) {
            super(parcelable);
        }

        public java.lang.String toString() {
            return "SearchView.SavedState{" + java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + " isIconified=" + this.f7983c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeValue(java.lang.Boolean.valueOf(this.f7983c));
        }

        public SavedState(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7983c = ((java.lang.Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class SearchAutoComplete extends androidx.appcompat.widget.C0785c {

        /* renamed from: e, reason: collision with root package name */
        private int f7984e;

        /* renamed from: f, reason: collision with root package name */
        private androidx.appcompat.widget.SearchView f7985f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f7986g;

        /* renamed from: h, reason: collision with root package name */
        final java.lang.Runnable f7987h;

        class a implements java.lang.Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                androidx.appcompat.widget.SearchView.SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(android.content.Context context, android.util.AttributeSet attributeSet) {
            this(context, attributeSet, n.AbstractC2960a.f28938m);
        }

        private int getSearchViewTextMinWidthDp() {
            android.content.res.Configuration configuration = getResources().getConfiguration();
            int i9 = configuration.screenWidthDp;
            int i10 = configuration.screenHeightDp;
            if (i9 >= 960 && i10 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i9 < 600) {
                return (i9 < 640 || i10 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (android.os.Build.VERSION.SDK_INT < 29) {
                androidx.appcompat.widget.SearchView.f7935Q1.c(this);
                return;
            }
            androidx.appcompat.widget.SearchView.k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return android.text.TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f7986g) {
                ((android.view.inputmethod.InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f7986g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f7984e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C0785c, android.widget.TextView, android.view.View
        public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo editorInfo) {
            android.view.inputmethod.InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f7986g) {
                removeCallbacks(this.f7987h);
                post(this.f7987h);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) android.util.TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z9, int i9, android.graphics.Rect rect) {
            super.onFocusChanged(z9, i9, rect);
            this.f7985f.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i9, android.view.KeyEvent keyEvent) {
            if (i9 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    android.view.KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    android.view.KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f7985f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i9, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z9) {
            super.onWindowFocusChanged(z9);
            if (z9 && this.f7985f.hasFocus() && getVisibility() == 0) {
                this.f7986g = true;
                if (androidx.appcompat.widget.SearchView.M(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(java.lang.CharSequence charSequence) {
        }

        void setImeVisibility(boolean z9) {
            android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) getContext().getSystemService("input_method");
            if (!z9) {
                this.f7986g = false;
                removeCallbacks(this.f7987h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f7986g = true;
                    return;
                }
                this.f7986g = false;
                removeCallbacks(this.f7987h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(androidx.appcompat.widget.SearchView searchView) {
            this.f7985f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i9) {
            super.setThreshold(i9);
            this.f7984e = i9;
        }

        public SearchAutoComplete(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
            super(context, attributeSet, i9);
            this.f7987h = new androidx.appcompat.widget.SearchView.SearchAutoComplete.a();
            this.f7984e = getThreshold();
        }
    }

    class a implements android.text.TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
            androidx.appcompat.widget.SearchView.this.Y(charSequence);
        }
    }

    class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.widget.SearchView.this.f0();
        }
    }

    class c implements java.lang.Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.AbstractC0747a abstractC0747a = androidx.appcompat.widget.SearchView.this.f7976u1;
            if (abstractC0747a instanceof androidx.appcompat.widget.Q) {
                abstractC0747a.a(null);
            }
        }
    }

    class d implements android.view.View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(android.view.View view, boolean z9) {
            androidx.appcompat.widget.SearchView searchView = androidx.appcompat.widget.SearchView.this;
            android.view.View.OnFocusChangeListener onFocusChangeListener = searchView.f7972q1;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z9);
            }
        }
    }

    class e implements android.view.View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(android.view.View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            androidx.appcompat.widget.SearchView.this.B();
        }
    }

    class f implements android.view.View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            androidx.appcompat.widget.SearchView searchView = androidx.appcompat.widget.SearchView.this;
            if (view == searchView.f7955Z0) {
                searchView.V();
                return;
            }
            if (view == searchView.f7957b1) {
                searchView.R();
                return;
            }
            if (view == searchView.f7956a1) {
                searchView.W();
            } else if (view == searchView.f7958c1) {
                searchView.a0();
            } else if (view == searchView.f7980y) {
                searchView.H();
            }
        }
    }

    class g implements android.view.View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(android.view.View view, int i9, android.view.KeyEvent keyEvent) {
            androidx.appcompat.widget.SearchView searchView = androidx.appcompat.widget.SearchView.this;
            if (searchView.f7941F1 == null) {
                return false;
            }
            if (searchView.f7980y.isPopupShowing() && androidx.appcompat.widget.SearchView.this.f7980y.getListSelection() != -1) {
                return androidx.appcompat.widget.SearchView.this.X(view, i9, keyEvent);
            }
            if (androidx.appcompat.widget.SearchView.this.f7980y.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i9 != 66) {
                return false;
            }
            view.cancelLongPress();
            androidx.appcompat.widget.SearchView searchView2 = androidx.appcompat.widget.SearchView.this;
            searchView2.P(0, null, searchView2.f7980y.getText().toString());
            return true;
        }
    }

    class h implements android.widget.TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(android.widget.TextView textView, int i9, android.view.KeyEvent keyEvent) {
            androidx.appcompat.widget.SearchView.this.W();
            return true;
        }
    }

    class i implements android.widget.AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
            androidx.appcompat.widget.SearchView.this.S(i9, 0, null);
        }
    }

    class j implements android.widget.AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
            androidx.appcompat.widget.SearchView.this.T(i9);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(android.widget.AdapterView adapterView) {
        }
    }

    static class k {
        static void a(android.widget.AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(androidx.appcompat.widget.SearchView.SearchAutoComplete searchAutoComplete, int i9) {
            searchAutoComplete.setInputMethodMode(i9);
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
        private java.lang.reflect.Method f7999a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.reflect.Method f8000b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.reflect.Method f8001c;

        o() {
            this.f7999a = null;
            this.f8000b = null;
            this.f8001c = null;
            d();
            try {
                java.lang.reflect.Method declaredMethod = android.widget.AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f7999a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (java.lang.NoSuchMethodException unused) {
            }
            try {
                java.lang.reflect.Method declaredMethod2 = android.widget.AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f8000b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (java.lang.NoSuchMethodException unused2) {
            }
            try {
                java.lang.reflect.Method method = android.widget.AutoCompleteTextView.class.getMethod("ensureImeVisible", java.lang.Boolean.TYPE);
                this.f8001c = method;
                method.setAccessible(true);
            } catch (java.lang.NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                throw new java.lang.UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(android.widget.AutoCompleteTextView autoCompleteTextView) {
            d();
            java.lang.reflect.Method method = this.f8000b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (java.lang.Exception unused) {
                }
            }
        }

        void b(android.widget.AutoCompleteTextView autoCompleteTextView) {
            d();
            java.lang.reflect.Method method = this.f7999a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (java.lang.Exception unused) {
                }
            }
        }

        void c(android.widget.AutoCompleteTextView autoCompleteTextView) {
            d();
            java.lang.reflect.Method method = this.f8001c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, java.lang.Boolean.TRUE);
                } catch (java.lang.Exception unused) {
                }
            }
        }
    }

    private static class p extends android.view.TouchDelegate {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.View f8002a;

        /* renamed from: b, reason: collision with root package name */
        private final android.graphics.Rect f8003b;

        /* renamed from: c, reason: collision with root package name */
        private final android.graphics.Rect f8004c;

        /* renamed from: d, reason: collision with root package name */
        private final android.graphics.Rect f8005d;

        /* renamed from: e, reason: collision with root package name */
        private final int f8006e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f8007f;

        public p(android.graphics.Rect rect, android.graphics.Rect rect2, android.view.View view) {
            super(rect, view);
            this.f8006e = android.view.ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f8003b = new android.graphics.Rect();
            this.f8005d = new android.graphics.Rect();
            this.f8004c = new android.graphics.Rect();
            a(rect, rect2);
            this.f8002a = view;
        }

        public void a(android.graphics.Rect rect, android.graphics.Rect rect2) {
            this.f8003b.set(rect);
            this.f8005d.set(rect);
            android.graphics.Rect rect3 = this.f8005d;
            int i9 = this.f8006e;
            rect3.inset(-i9, -i9);
            this.f8004c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
            boolean z9;
            boolean z10;
            int x9 = (int) motionEvent.getX();
            int y9 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z11 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z10 = this.f8007f;
                    if (z10 && !this.f8005d.contains(x9, y9)) {
                        z11 = z10;
                        z9 = false;
                    }
                } else {
                    if (action == 3) {
                        z10 = this.f8007f;
                        this.f8007f = false;
                    }
                    z9 = true;
                    z11 = false;
                }
                z11 = z10;
                z9 = true;
            } else {
                if (this.f8003b.contains(x9, y9)) {
                    this.f8007f = true;
                    z9 = true;
                }
                z9 = true;
                z11 = false;
            }
            if (!z11) {
                return false;
            }
            if (!z9 || this.f8004c.contains(x9, y9)) {
                android.graphics.Rect rect = this.f8004c;
                motionEvent.setLocation(x9 - rect.left, y9 - rect.top);
            } else {
                motionEvent.setLocation(this.f8002a.getWidth() / 2, this.f8002a.getHeight() / 2);
            }
            return this.f8002a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f7935Q1 = android.os.Build.VERSION.SDK_INT < 29 ? new androidx.appcompat.widget.SearchView.o() : null;
    }

    public SearchView(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28919F);
    }

    private android.content.Intent C(java.lang.String str, android.net.Uri uri, java.lang.String str2, java.lang.String str3, int i9, java.lang.String str4) {
        android.content.Intent intent = new android.content.Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f7938C1);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        android.os.Bundle bundle = this.f7942G1;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i9 != 0) {
            intent.putExtra("action_key", i9);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f7941F1.getSearchActivity());
        return intent;
    }

    private android.content.Intent D(android.database.Cursor cursor, int i9, java.lang.String str) {
        int i10;
        java.lang.String o9;
        try {
            java.lang.String o10 = androidx.appcompat.widget.Q.o(cursor, "suggest_intent_action");
            if (o10 == null) {
                o10 = this.f7941F1.getSuggestIntentAction();
            }
            if (o10 == null) {
                o10 = "android.intent.action.SEARCH";
            }
            java.lang.String str2 = o10;
            java.lang.String o11 = androidx.appcompat.widget.Q.o(cursor, "suggest_intent_data");
            if (o11 == null) {
                o11 = this.f7941F1.getSuggestIntentData();
            }
            if (o11 != null && (o9 = androidx.appcompat.widget.Q.o(cursor, "suggest_intent_data_id")) != null) {
                o11 = o11 + "/" + android.net.Uri.encode(o9);
            }
            return C(str2, o11 == null ? null : android.net.Uri.parse(o11), androidx.appcompat.widget.Q.o(cursor, "suggest_intent_extra_data"), androidx.appcompat.widget.Q.o(cursor, "suggest_intent_query"), i9, str);
        } catch (java.lang.RuntimeException e9) {
            try {
                i10 = cursor.getPosition();
            } catch (java.lang.RuntimeException unused) {
                i10 = -1;
            }
            android.util.Log.w("SearchView", "Search suggestions cursor at row " + i10 + " returned exception.", e9);
            return null;
        }
    }

    private android.content.Intent E(android.content.Intent intent, android.app.SearchableInfo searchableInfo) {
        android.content.ComponentName searchActivity = searchableInfo.getSearchActivity();
        android.content.Intent intent2 = new android.content.Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        android.app.PendingIntent activity = android.app.PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        android.os.Bundle bundle = new android.os.Bundle();
        android.os.Bundle bundle2 = this.f7942G1;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        android.content.Intent intent3 = new android.content.Intent(intent);
        android.content.res.Resources resources = getResources();
        java.lang.String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        java.lang.String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        java.lang.String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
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

    private android.content.Intent F(android.content.Intent intent, android.app.SearchableInfo searchableInfo) {
        android.content.Intent intent2 = new android.content.Intent(intent);
        android.content.ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void G() {
        this.f7980y.dismissDropDown();
    }

    private void I(android.view.View view, android.graphics.Rect rect) {
        view.getLocationInWindow(this.f7963h1);
        getLocationInWindow(this.f7964i1);
        int[] iArr = this.f7963h1;
        int i9 = iArr[1];
        int[] iArr2 = this.f7964i1;
        int i10 = i9 - iArr2[1];
        int i11 = iArr[0] - iArr2[0];
        rect.set(i11, i10, view.getWidth() + i11, view.getHeight() + i10);
    }

    private java.lang.CharSequence J(java.lang.CharSequence charSequence) {
        if (!this.f7974s1 || this.f7966k1 == null) {
            return charSequence;
        }
        int textSize = (int) (this.f7980y.getTextSize() * 1.25d);
        this.f7966k1.setBounds(0, 0, textSize, textSize);
        android.text.SpannableStringBuilder spannableStringBuilder = new android.text.SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new android.text.style.ImageSpan(this.f7966k1), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        android.app.SearchableInfo searchableInfo = this.f7941F1;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            android.content.Intent intent = this.f7941F1.getVoiceSearchLaunchWebSearch() ? this.f7969n1 : this.f7941F1.getVoiceSearchLaunchRecognizer() ? this.f7970o1 : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean M(android.content.Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.f7977v1 || this.f7936A1) && !L();
    }

    private void O(android.content.Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.e("SearchView", "Failed launch activity: " + intent, e9);
        }
    }

    private boolean Q(int i9, int i10, java.lang.String str) {
        android.database.Cursor b9 = this.f7976u1.b();
        if (b9 == null || !b9.moveToPosition(i9)) {
            return false;
        }
        O(D(b9, i10, str));
        return true;
    }

    private void b0() {
        post(this.f7943H1);
    }

    private void c0(int i9) {
        android.text.Editable text = this.f7980y.getText();
        android.database.Cursor b9 = this.f7976u1.b();
        if (b9 == null) {
            return;
        }
        if (!b9.moveToPosition(i9)) {
            setQuery(text);
            return;
        }
        java.lang.CharSequence c9 = this.f7976u1.c(b9);
        if (c9 != null) {
            setQuery(c9);
        } else {
            setQuery(text);
        }
    }

    private void e0() {
        boolean isEmpty = android.text.TextUtils.isEmpty(this.f7980y.getText());
        this.f7957b1.setVisibility(!isEmpty || (this.f7974s1 && !this.f7939D1) ? 0 : 8);
        android.graphics.drawable.Drawable drawable = this.f7957b1.getDrawable();
        if (drawable != null) {
            drawable.setState(!isEmpty ? android.view.ViewGroup.ENABLED_STATE_SET : android.view.ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        java.lang.CharSequence queryHint = getQueryHint();
        androidx.appcompat.widget.SearchView.SearchAutoComplete searchAutoComplete = this.f7980y;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(n.AbstractC2963d.f28965e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(n.AbstractC2963d.f28966f);
    }

    private void h0() {
        this.f7980y.setThreshold(this.f7941F1.getSuggestThreshold());
        this.f7980y.setImeOptions(this.f7941F1.getImeOptions());
        int inputType = this.f7941F1.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f7941F1.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f7980y.setInputType(inputType);
        a0.AbstractC0747a abstractC0747a = this.f7976u1;
        if (abstractC0747a != null) {
            abstractC0747a.a(null);
        }
        if (this.f7941F1.getSuggestAuthority() != null) {
            androidx.appcompat.widget.Q q9 = new androidx.appcompat.widget.Q(getContext(), this, this.f7941F1, this.f7945J1);
            this.f7976u1 = q9;
            this.f7980y.setAdapter(q9);
            ((androidx.appcompat.widget.Q) this.f7976u1).x(this.f7979x1 ? 2 : 1);
        }
    }

    private void i0() {
        this.f7954Y0.setVisibility((N() && (this.f7956a1.getVisibility() == 0 || this.f7958c1.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z9) {
        this.f7956a1.setVisibility((this.f7977v1 && N() && hasFocus() && (z9 || !this.f7936A1)) ? 0 : 8);
    }

    private void k0(boolean z9) {
        this.f7975t1 = z9;
        int i9 = 8;
        int i10 = z9 ? 0 : 8;
        boolean isEmpty = android.text.TextUtils.isEmpty(this.f7980y.getText());
        this.f7955Z0.setVisibility(i10);
        j0(!isEmpty);
        this.f7952W0.setVisibility(z9 ? 8 : 0);
        if (this.f7965j1.getDrawable() != null && !this.f7974s1) {
            i9 = 0;
        }
        this.f7965j1.setVisibility(i9);
        e0();
        l0(isEmpty);
        i0();
    }

    private void l0(boolean z9) {
        int i9 = 8;
        if (this.f7936A1 && !L() && z9) {
            this.f7956a1.setVisibility(8);
            i9 = 0;
        }
        this.f7958c1.setVisibility(i9);
    }

    private void setQuery(java.lang.CharSequence charSequence) {
        this.f7980y.setText(charSequence);
        this.f7980y.setSelection(android.text.TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.f7959d1.getWidth() > 1) {
            android.content.res.Resources resources = getContext().getResources();
            int paddingLeft = this.f7953X0.getPaddingLeft();
            android.graphics.Rect rect = new android.graphics.Rect();
            boolean b9 = androidx.appcompat.widget.h0.b(this);
            int dimensionPixelSize = this.f7974s1 ? resources.getDimensionPixelSize(n.AbstractC2963d.f28963c) + resources.getDimensionPixelSize(n.AbstractC2963d.f28964d) : 0;
            this.f7980y.getDropDownBackground().getPadding(rect);
            this.f7980y.setDropDownHorizontalOffset(b9 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f7980y.setDropDownWidth((((this.f7959d1.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            androidx.appcompat.widget.SearchView.k.a(this.f7980y);
            return;
        }
        androidx.appcompat.widget.SearchView.o oVar = f7935Q1;
        oVar.b(this.f7980y);
        oVar.a(this.f7980y);
    }

    public boolean L() {
        return this.f7975t1;
    }

    void P(int i9, java.lang.String str, java.lang.String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i9, str));
    }

    void R() {
        if (!android.text.TextUtils.isEmpty(this.f7980y.getText())) {
            this.f7980y.setText("");
            this.f7980y.requestFocus();
            this.f7980y.setImeVisibility(true);
        } else if (this.f7974s1) {
            clearFocus();
            k0(true);
        }
    }

    boolean S(int i9, int i10, java.lang.String str) {
        Q(i9, 0, null);
        this.f7980y.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i9) {
        c0(i9);
        return true;
    }

    protected void U(java.lang.CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f7980y.requestFocus();
        this.f7980y.setImeVisibility(true);
        android.view.View.OnClickListener onClickListener = this.f7973r1;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        android.text.Editable text = this.f7980y.getText();
        if (text == null || android.text.TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f7941F1 != null) {
            P(0, null, text.toString());
        }
        this.f7980y.setImeVisibility(false);
        G();
    }

    boolean X(android.view.View view, int i9, android.view.KeyEvent keyEvent) {
        if (this.f7941F1 != null && this.f7976u1 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i9 == 66 || i9 == 84 || i9 == 61) {
                return S(this.f7980y.getListSelection(), 0, null);
            }
            if (i9 == 21 || i9 == 22) {
                this.f7980y.setSelection(i9 == 21 ? 0 : this.f7980y.length());
                this.f7980y.setListSelection(0);
                this.f7980y.clearListSelection();
                this.f7980y.b();
                return true;
            }
            if (i9 == 19) {
                this.f7980y.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(java.lang.CharSequence charSequence) {
        android.text.Editable text = this.f7980y.getText();
        this.f7938C1 = text;
        boolean isEmpty = android.text.TextUtils.isEmpty(text);
        j0(!isEmpty);
        l0(isEmpty);
        e0();
        i0();
        this.f7937B1 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f7980y.hasFocus()) {
            H();
        }
    }

    void a0() {
        android.app.SearchableInfo searchableInfo = this.f7941F1;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(F(this.f7969n1, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(E(this.f7970o1, searchableInfo));
            }
        } catch (android.content.ActivityNotFoundException unused) {
            android.util.Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void c() {
        if (this.f7939D1) {
            return;
        }
        this.f7939D1 = true;
        int imeOptions = this.f7980y.getImeOptions();
        this.f7940E1 = imeOptions;
        this.f7980y.setImeOptions(imeOptions | 33554432);
        this.f7980y.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f7981y1 = true;
        super.clearFocus();
        this.f7980y.clearFocus();
        this.f7980y.setImeVisibility(false);
        this.f7981y1 = false;
    }

    public void d0(java.lang.CharSequence charSequence, boolean z9) {
        this.f7980y.setText(charSequence);
        if (charSequence != null) {
            androidx.appcompat.widget.SearchView.SearchAutoComplete searchAutoComplete = this.f7980y;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f7938C1 = charSequence;
        }
        if (!z9 || android.text.TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    @Override // androidx.appcompat.view.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f7980y.setImeOptions(this.f7940E1);
        this.f7939D1 = false;
    }

    void f0() {
        int[] iArr = this.f7980y.hasFocus() ? android.view.ViewGroup.FOCUSED_STATE_SET : android.view.ViewGroup.EMPTY_STATE_SET;
        android.graphics.drawable.Drawable background = this.f7953X0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        android.graphics.drawable.Drawable background2 = this.f7954Y0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f7980y.getImeOptions();
    }

    public int getInputType() {
        return this.f7980y.getInputType();
    }

    public int getMaxWidth() {
        return this.f7982z1;
    }

    public java.lang.CharSequence getQuery() {
        return this.f7980y.getText();
    }

    public java.lang.CharSequence getQueryHint() {
        java.lang.CharSequence charSequence = this.f7978w1;
        if (charSequence != null) {
            return charSequence;
        }
        android.app.SearchableInfo searchableInfo = this.f7941F1;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f7971p1 : getContext().getText(this.f7941F1.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f7968m1;
    }

    int getSuggestionRowLayout() {
        return this.f7967l1;
    }

    public a0.AbstractC0747a getSuggestionsAdapter() {
        return this.f7976u1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f7943H1);
        post(this.f7944I1);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.I, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        super.onLayout(z9, i9, i10, i11, i12);
        if (z9) {
            I(this.f7980y, this.f7961f1);
            android.graphics.Rect rect = this.f7962g1;
            android.graphics.Rect rect2 = this.f7961f1;
            rect.set(rect2.left, 0, rect2.right, i12 - i10);
            androidx.appcompat.widget.SearchView.p pVar = this.f7960e1;
            if (pVar != null) {
                pVar.a(this.f7962g1, this.f7961f1);
                return;
            }
            androidx.appcompat.widget.SearchView.p pVar2 = new androidx.appcompat.widget.SearchView.p(this.f7962g1, this.f7961f1, this.f7980y);
            this.f7960e1 = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.I, android.view.View
    protected void onMeasure(int i9, int i10) {
        int i11;
        if (L()) {
            super.onMeasure(i9, i10);
            return;
        }
        int mode = android.view.View.MeasureSpec.getMode(i9);
        int size = android.view.View.MeasureSpec.getSize(i9);
        if (mode == Integer.MIN_VALUE) {
            int i12 = this.f7982z1;
            size = i12 > 0 ? java.lang.Math.min(i12, size) : java.lang.Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f7982z1;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i11 = this.f7982z1) > 0) {
            size = java.lang.Math.min(i11, size);
        }
        int mode2 = android.view.View.MeasureSpec.getMode(i10);
        int size2 = android.view.View.MeasureSpec.getSize(i10);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = java.lang.Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(android.view.View.MeasureSpec.makeMeasureSpec(size, 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(android.os.Parcelable parcelable) {
        if (!(parcelable instanceof androidx.appcompat.widget.SearchView.SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        androidx.appcompat.widget.SearchView.SavedState savedState = (androidx.appcompat.widget.SearchView.SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        k0(savedState.f7983c);
        requestLayout();
    }

    @Override // android.view.View
    protected android.os.Parcelable onSaveInstanceState() {
        androidx.appcompat.widget.SearchView.SavedState savedState = new androidx.appcompat.widget.SearchView.SavedState(super.onSaveInstanceState());
        savedState.f7983c = L();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i9, android.graphics.Rect rect) {
        if (this.f7981y1 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i9, rect);
        }
        boolean requestFocus = this.f7980y.requestFocus(i9, rect);
        if (requestFocus) {
            k0(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(android.os.Bundle bundle) {
        this.f7942G1 = bundle;
    }

    public void setIconified(boolean z9) {
        if (z9) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z9) {
        if (this.f7974s1 == z9) {
            return;
        }
        this.f7974s1 = z9;
        k0(z9);
        g0();
    }

    public void setImeOptions(int i9) {
        this.f7980y.setImeOptions(i9);
    }

    public void setInputType(int i9) {
        this.f7980y.setInputType(i9);
    }

    public void setMaxWidth(int i9) {
        this.f7982z1 = i9;
        requestLayout();
    }

    public void setOnCloseListener(androidx.appcompat.widget.SearchView.l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(android.view.View.OnFocusChangeListener onFocusChangeListener) {
        this.f7972q1 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(androidx.appcompat.widget.SearchView.m mVar) {
    }

    public void setOnSearchClickListener(android.view.View.OnClickListener onClickListener) {
        this.f7973r1 = onClickListener;
    }

    public void setOnSuggestionListener(androidx.appcompat.widget.SearchView.n nVar) {
    }

    public void setQueryHint(java.lang.CharSequence charSequence) {
        this.f7978w1 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z9) {
        this.f7979x1 = z9;
        a0.AbstractC0747a abstractC0747a = this.f7976u1;
        if (abstractC0747a instanceof androidx.appcompat.widget.Q) {
            ((androidx.appcompat.widget.Q) abstractC0747a).x(z9 ? 2 : 1);
        }
    }

    public void setSearchableInfo(android.app.SearchableInfo searchableInfo) {
        this.f7941F1 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean K9 = K();
        this.f7936A1 = K9;
        if (K9) {
            this.f7980y.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z9) {
        this.f7977v1 = z9;
        k0(L());
    }

    public void setSuggestionsAdapter(a0.AbstractC0747a abstractC0747a) {
        this.f7976u1 = abstractC0747a;
        this.f7980y.setAdapter(abstractC0747a);
    }

    public SearchView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f7961f1 = new android.graphics.Rect();
        this.f7962g1 = new android.graphics.Rect();
        this.f7963h1 = new int[2];
        this.f7964i1 = new int[2];
        this.f7943H1 = new androidx.appcompat.widget.SearchView.b();
        this.f7944I1 = new androidx.appcompat.widget.SearchView.c();
        this.f7945J1 = new java.util.WeakHashMap();
        androidx.appcompat.widget.SearchView.f fVar = new androidx.appcompat.widget.SearchView.f();
        this.f7946K1 = fVar;
        this.f7947L1 = new androidx.appcompat.widget.SearchView.g();
        androidx.appcompat.widget.SearchView.h hVar = new androidx.appcompat.widget.SearchView.h();
        this.f7948M1 = hVar;
        androidx.appcompat.widget.SearchView.i iVar = new androidx.appcompat.widget.SearchView.i();
        this.f7949N1 = iVar;
        androidx.appcompat.widget.SearchView.j jVar = new androidx.appcompat.widget.SearchView.j();
        this.f7950O1 = jVar;
        this.f7951P1 = new androidx.appcompat.widget.SearchView.a();
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(context, attributeSet, n.j.f29251f2, i9, 0);
        W.X.m0(this, context, n.j.f29251f2, attributeSet, v9.r(), i9, 0);
        android.view.LayoutInflater.from(context).inflate(v9.n(n.j.f29301p2, n.AbstractC2966g.f29078r), (android.view.ViewGroup) this, true);
        androidx.appcompat.widget.SearchView.SearchAutoComplete searchAutoComplete = (androidx.appcompat.widget.SearchView.SearchAutoComplete) findViewById(n.AbstractC2965f.f29022D);
        this.f7980y = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f7952W0 = findViewById(n.AbstractC2965f.f29060z);
        android.view.View findViewById = findViewById(n.AbstractC2965f.f29021C);
        this.f7953X0 = findViewById;
        android.view.View findViewById2 = findViewById(n.AbstractC2965f.f29028J);
        this.f7954Y0 = findViewById2;
        android.widget.ImageView imageView = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29058x);
        this.f7955Z0 = imageView;
        android.widget.ImageView imageView2 = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29019A);
        this.f7956a1 = imageView2;
        android.widget.ImageView imageView3 = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29059y);
        this.f7957b1 = imageView3;
        android.widget.ImageView imageView4 = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29023E);
        this.f7958c1 = imageView4;
        android.widget.ImageView imageView5 = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29020B);
        this.f7965j1 = imageView5;
        W.X.s0(findViewById, v9.g(n.j.f29306q2));
        W.X.s0(findViewById2, v9.g(n.j.f29326u2));
        imageView.setImageDrawable(v9.g(n.j.f29321t2));
        imageView2.setImageDrawable(v9.g(n.j.f29291n2));
        imageView3.setImageDrawable(v9.g(n.j.f29276k2));
        imageView4.setImageDrawable(v9.g(n.j.f29336w2));
        imageView5.setImageDrawable(v9.g(n.j.f29321t2));
        this.f7966k1 = v9.g(n.j.f29316s2);
        androidx.appcompat.widget.b0.a(imageView, getResources().getString(n.AbstractC2967h.f29094n));
        this.f7967l1 = v9.n(n.j.f29331v2, n.AbstractC2966g.f29077q);
        this.f7968m1 = v9.n(n.j.f29281l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f7951P1);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f7947L1);
        searchAutoComplete.setOnFocusChangeListener(new androidx.appcompat.widget.SearchView.d());
        setIconifiedByDefault(v9.a(n.j.f29296o2, true));
        int f9 = v9.f(n.j.f29261h2, -1);
        if (f9 != -1) {
            setMaxWidth(f9);
        }
        this.f7971p1 = v9.p(n.j.f29286m2);
        this.f7978w1 = v9.p(n.j.f29311r2);
        int k9 = v9.k(n.j.f29271j2, -1);
        if (k9 != -1) {
            setImeOptions(k9);
        }
        int k10 = v9.k(n.j.f29266i2, -1);
        if (k10 != -1) {
            setInputType(k10);
        }
        setFocusable(v9.a(n.j.f29256g2, true));
        v9.x();
        android.content.Intent intent = new android.content.Intent("android.speech.action.WEB_SEARCH");
        this.f7969n1 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        android.content.Intent intent2 = new android.content.Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f7970o1 = intent2;
        intent2.addFlags(268435456);
        android.view.View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f7959d1 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new androidx.appcompat.widget.SearchView.e());
        }
        k0(this.f7974s1);
        g0();
    }
}
