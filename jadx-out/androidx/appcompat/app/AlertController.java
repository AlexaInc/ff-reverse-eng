package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
class AlertController {

    /* renamed from: A, reason: collision with root package name */
    androidx.core.widget.NestedScrollView f7003A;

    /* renamed from: C, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7005C;

    /* renamed from: D, reason: collision with root package name */
    private android.widget.ImageView f7006D;

    /* renamed from: E, reason: collision with root package name */
    private android.widget.TextView f7007E;

    /* renamed from: F, reason: collision with root package name */
    private android.widget.TextView f7008F;

    /* renamed from: G, reason: collision with root package name */
    private android.view.View f7009G;

    /* renamed from: H, reason: collision with root package name */
    android.widget.ListAdapter f7010H;

    /* renamed from: J, reason: collision with root package name */
    private int f7012J;

    /* renamed from: K, reason: collision with root package name */
    private int f7013K;

    /* renamed from: L, reason: collision with root package name */
    int f7014L;

    /* renamed from: M, reason: collision with root package name */
    int f7015M;

    /* renamed from: N, reason: collision with root package name */
    int f7016N;

    /* renamed from: O, reason: collision with root package name */
    int f7017O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f7018P;

    /* renamed from: R, reason: collision with root package name */
    android.os.Handler f7020R;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f7022a;

    /* renamed from: b, reason: collision with root package name */
    final androidx.appcompat.app.w f7023b;

    /* renamed from: c, reason: collision with root package name */
    private final android.view.Window f7024c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7025d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.CharSequence f7026e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.CharSequence f7027f;

    /* renamed from: g, reason: collision with root package name */
    android.widget.ListView f7028g;

    /* renamed from: h, reason: collision with root package name */
    private android.view.View f7029h;

    /* renamed from: i, reason: collision with root package name */
    private int f7030i;

    /* renamed from: j, reason: collision with root package name */
    private int f7031j;

    /* renamed from: k, reason: collision with root package name */
    private int f7032k;

    /* renamed from: l, reason: collision with root package name */
    private int f7033l;

    /* renamed from: m, reason: collision with root package name */
    private int f7034m;

    /* renamed from: o, reason: collision with root package name */
    android.widget.Button f7036o;

    /* renamed from: p, reason: collision with root package name */
    private java.lang.CharSequence f7037p;

    /* renamed from: q, reason: collision with root package name */
    android.os.Message f7038q;

    /* renamed from: r, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7039r;

    /* renamed from: s, reason: collision with root package name */
    android.widget.Button f7040s;

    /* renamed from: t, reason: collision with root package name */
    private java.lang.CharSequence f7041t;

    /* renamed from: u, reason: collision with root package name */
    android.os.Message f7042u;

    /* renamed from: v, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7043v;

    /* renamed from: w, reason: collision with root package name */
    android.widget.Button f7044w;

    /* renamed from: x, reason: collision with root package name */
    private java.lang.CharSequence f7045x;

    /* renamed from: y, reason: collision with root package name */
    android.os.Message f7046y;

    /* renamed from: z, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7047z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7035n = false;

    /* renamed from: B, reason: collision with root package name */
    private int f7004B = 0;

    /* renamed from: I, reason: collision with root package name */
    int f7011I = -1;

    /* renamed from: Q, reason: collision with root package name */
    private int f7019Q = 0;

    /* renamed from: S, reason: collision with root package name */
    private final android.view.View.OnClickListener f7021S = new androidx.appcompat.app.AlertController.a();

    public static class RecycleListView extends android.widget.ListView {

        /* renamed from: a, reason: collision with root package name */
        private final int f7048a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7049b;

        public RecycleListView(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f29236c2);
            this.f7049b = obtainStyledAttributes.getDimensionPixelOffset(n.j.f29241d2, -1);
            this.f7048a = obtainStyledAttributes.getDimensionPixelOffset(n.j.f29246e2, -1);
        }

        public void a(boolean z9, boolean z10) {
            if (z10 && z9) {
                return;
            }
            setPadding(getPaddingLeft(), z9 ? getPaddingTop() : this.f7048a, getPaddingRight(), z10 ? getPaddingBottom() : this.f7049b);
        }
    }

    class a implements android.view.View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            android.os.Message message;
            android.os.Message message2;
            android.os.Message message3;
            androidx.appcompat.app.AlertController alertController = androidx.appcompat.app.AlertController.this;
            android.os.Message obtain = (view != alertController.f7036o || (message3 = alertController.f7038q) == null) ? (view != alertController.f7040s || (message2 = alertController.f7042u) == null) ? (view != alertController.f7044w || (message = alertController.f7046y) == null) ? null : android.os.Message.obtain(message) : android.os.Message.obtain(message2) : android.os.Message.obtain(message3);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            androidx.appcompat.app.AlertController alertController2 = androidx.appcompat.app.AlertController.this;
            alertController2.f7020R.obtainMessage(1, alertController2.f7023b).sendToTarget();
        }
    }

    class b implements androidx.core.widget.NestedScrollView.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.view.View f7051a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.view.View f7052b;

        b(android.view.View view, android.view.View view2) {
            this.f7051a = view;
            this.f7052b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.e
        public void a(androidx.core.widget.NestedScrollView nestedScrollView, int i9, int i10, int i11, int i12) {
            androidx.appcompat.app.AlertController.f(nestedScrollView, this.f7051a, this.f7052b);
        }
    }

    class c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.view.View f7054a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.view.View f7055b;

        c(android.view.View view, android.view.View view2) {
            this.f7054a = view;
            this.f7055b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.app.AlertController.f(androidx.appcompat.app.AlertController.this.f7003A, this.f7054a, this.f7055b);
        }
    }

    class d implements android.widget.AbsListView.OnScrollListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.view.View f7057a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.view.View f7058b;

        d(android.view.View view, android.view.View view2) {
            this.f7057a = view;
            this.f7058b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(android.widget.AbsListView absListView, int i9, int i10, int i11) {
            androidx.appcompat.app.AlertController.f(absListView, this.f7057a, this.f7058b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(android.widget.AbsListView absListView, int i9) {
        }
    }

    class e implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.view.View f7060a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.view.View f7061b;

        e(android.view.View view, android.view.View view2) {
            this.f7060a = view;
            this.f7061b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.app.AlertController.f(androidx.appcompat.app.AlertController.this.f7028g, this.f7060a, this.f7061b);
        }
    }

    public static class f {

        /* renamed from: A, reason: collision with root package name */
        public int f7063A;

        /* renamed from: B, reason: collision with root package name */
        public int f7064B;

        /* renamed from: C, reason: collision with root package name */
        public int f7065C;

        /* renamed from: D, reason: collision with root package name */
        public int f7066D;

        /* renamed from: F, reason: collision with root package name */
        public boolean[] f7068F;

        /* renamed from: G, reason: collision with root package name */
        public boolean f7069G;

        /* renamed from: H, reason: collision with root package name */
        public boolean f7070H;

        /* renamed from: J, reason: collision with root package name */
        public android.content.DialogInterface.OnMultiChoiceClickListener f7072J;

        /* renamed from: K, reason: collision with root package name */
        public android.database.Cursor f7073K;

        /* renamed from: L, reason: collision with root package name */
        public java.lang.String f7074L;

        /* renamed from: M, reason: collision with root package name */
        public java.lang.String f7075M;

        /* renamed from: N, reason: collision with root package name */
        public android.widget.AdapterView.OnItemSelectedListener f7076N;

        /* renamed from: a, reason: collision with root package name */
        public final android.content.Context f7078a;

        /* renamed from: b, reason: collision with root package name */
        public final android.view.LayoutInflater f7079b;

        /* renamed from: d, reason: collision with root package name */
        public android.graphics.drawable.Drawable f7081d;

        /* renamed from: f, reason: collision with root package name */
        public java.lang.CharSequence f7083f;

        /* renamed from: g, reason: collision with root package name */
        public android.view.View f7084g;

        /* renamed from: h, reason: collision with root package name */
        public java.lang.CharSequence f7085h;

        /* renamed from: i, reason: collision with root package name */
        public java.lang.CharSequence f7086i;

        /* renamed from: j, reason: collision with root package name */
        public android.graphics.drawable.Drawable f7087j;

        /* renamed from: k, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f7088k;

        /* renamed from: l, reason: collision with root package name */
        public java.lang.CharSequence f7089l;

        /* renamed from: m, reason: collision with root package name */
        public android.graphics.drawable.Drawable f7090m;

        /* renamed from: n, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f7091n;

        /* renamed from: o, reason: collision with root package name */
        public java.lang.CharSequence f7092o;

        /* renamed from: p, reason: collision with root package name */
        public android.graphics.drawable.Drawable f7093p;

        /* renamed from: q, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f7094q;

        /* renamed from: s, reason: collision with root package name */
        public android.content.DialogInterface.OnCancelListener f7096s;

        /* renamed from: t, reason: collision with root package name */
        public android.content.DialogInterface.OnDismissListener f7097t;

        /* renamed from: u, reason: collision with root package name */
        public android.content.DialogInterface.OnKeyListener f7098u;

        /* renamed from: v, reason: collision with root package name */
        public java.lang.CharSequence[] f7099v;

        /* renamed from: w, reason: collision with root package name */
        public android.widget.ListAdapter f7100w;

        /* renamed from: x, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f7101x;

        /* renamed from: y, reason: collision with root package name */
        public int f7102y;

        /* renamed from: z, reason: collision with root package name */
        public android.view.View f7103z;

        /* renamed from: c, reason: collision with root package name */
        public int f7080c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f7082e = 0;

        /* renamed from: E, reason: collision with root package name */
        public boolean f7067E = false;

        /* renamed from: I, reason: collision with root package name */
        public int f7071I = -1;

        /* renamed from: O, reason: collision with root package name */
        public boolean f7077O = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f7095r = true;

        class a extends android.widget.ArrayAdapter {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.AlertController.RecycleListView f7104a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(android.content.Context context, int i9, int i10, java.lang.CharSequence[] charSequenceArr, androidx.appcompat.app.AlertController.RecycleListView recycleListView) {
                super(context, i9, i10, charSequenceArr);
                this.f7104a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public android.view.View getView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
                android.view.View view2 = super.getView(i9, view, viewGroup);
                boolean[] zArr = androidx.appcompat.app.AlertController.f.this.f7068F;
                if (zArr != null && zArr[i9]) {
                    this.f7104a.setItemChecked(i9, true);
                }
                return view2;
            }
        }

        class b extends android.widget.CursorAdapter {

            /* renamed from: a, reason: collision with root package name */
            private final int f7106a;

            /* renamed from: b, reason: collision with root package name */
            private final int f7107b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.AlertController.RecycleListView f7108c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.AlertController f7109d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(android.content.Context context, android.database.Cursor cursor, boolean z9, androidx.appcompat.app.AlertController.RecycleListView recycleListView, androidx.appcompat.app.AlertController alertController) {
                super(context, cursor, z9);
                this.f7108c = recycleListView;
                this.f7109d = alertController;
                android.database.Cursor cursor2 = getCursor();
                this.f7106a = cursor2.getColumnIndexOrThrow(androidx.appcompat.app.AlertController.f.this.f7074L);
                this.f7107b = cursor2.getColumnIndexOrThrow(androidx.appcompat.app.AlertController.f.this.f7075M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(android.view.View view, android.content.Context context, android.database.Cursor cursor) {
                ((android.widget.CheckedTextView) view.findViewById(android.R.id.text1)).setText(cursor.getString(this.f7106a));
                this.f7108c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f7107b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public android.view.View newView(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup) {
                return androidx.appcompat.app.AlertController.f.this.f7079b.inflate(this.f7109d.f7015M, viewGroup, false);
            }
        }

        class c implements android.widget.AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.AlertController f7111a;

            c(androidx.appcompat.app.AlertController alertController) {
                this.f7111a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
                androidx.appcompat.app.AlertController.f.this.f7101x.onClick(this.f7111a.f7023b, i9);
                if (androidx.appcompat.app.AlertController.f.this.f7070H) {
                    return;
                }
                this.f7111a.f7023b.dismiss();
            }
        }

        class d implements android.widget.AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.AlertController.RecycleListView f7113a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.AlertController f7114b;

            d(androidx.appcompat.app.AlertController.RecycleListView recycleListView, androidx.appcompat.app.AlertController alertController) {
                this.f7113a = recycleListView;
                this.f7114b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
                boolean[] zArr = androidx.appcompat.app.AlertController.f.this.f7068F;
                if (zArr != null) {
                    zArr[i9] = this.f7113a.isItemChecked(i9);
                }
                androidx.appcompat.app.AlertController.f.this.f7072J.onClick(this.f7114b.f7023b, i9, this.f7113a.isItemChecked(i9));
            }
        }

        public f(android.content.Context context) {
            this.f7078a = context;
            this.f7079b = (android.view.LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(androidx.appcompat.app.AlertController alertController) {
            androidx.appcompat.app.AlertController.f fVar;
            androidx.appcompat.app.AlertController alertController2;
            android.widget.ListAdapter listAdapter;
            androidx.appcompat.app.AlertController.RecycleListView recycleListView = (androidx.appcompat.app.AlertController.RecycleListView) this.f7079b.inflate(alertController.f7014L, (android.view.ViewGroup) null);
            if (!this.f7069G) {
                fVar = this;
                alertController2 = alertController;
                int i9 = fVar.f7070H ? alertController2.f7016N : alertController2.f7017O;
                if (fVar.f7073K != null) {
                    listAdapter = new android.widget.SimpleCursorAdapter(fVar.f7078a, i9, fVar.f7073K, new java.lang.String[]{fVar.f7074L}, new int[]{android.R.id.text1});
                } else {
                    listAdapter = fVar.f7100w;
                    if (listAdapter == null) {
                        listAdapter = new androidx.appcompat.app.AlertController.h(fVar.f7078a, i9, android.R.id.text1, fVar.f7099v);
                    }
                }
            } else if (this.f7073K == null) {
                fVar = this;
                listAdapter = fVar.new a(this.f7078a, alertController.f7015M, android.R.id.text1, this.f7099v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                fVar = this;
                alertController2 = alertController;
                listAdapter = fVar.new b(fVar.f7078a, fVar.f7073K, false, recycleListView, alertController2);
            }
            alertController2.f7010H = listAdapter;
            alertController2.f7011I = fVar.f7071I;
            if (fVar.f7101x != null) {
                recycleListView.setOnItemClickListener(new androidx.appcompat.app.AlertController.f.c(alertController2));
            } else if (fVar.f7072J != null) {
                recycleListView.setOnItemClickListener(new androidx.appcompat.app.AlertController.f.d(recycleListView, alertController2));
            }
            android.widget.AdapterView.OnItemSelectedListener onItemSelectedListener = fVar.f7076N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (fVar.f7070H) {
                recycleListView.setChoiceMode(1);
            } else if (fVar.f7069G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f7028g = recycleListView;
        }

        public void a(androidx.appcompat.app.AlertController alertController) {
            androidx.appcompat.app.AlertController alertController2;
            android.view.View view = this.f7084g;
            if (view != null) {
                alertController.l(view);
            } else {
                java.lang.CharSequence charSequence = this.f7083f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                android.graphics.drawable.Drawable drawable = this.f7081d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i9 = this.f7080c;
                if (i9 != 0) {
                    alertController.m(i9);
                }
                int i10 = this.f7082e;
                if (i10 != 0) {
                    alertController.m(alertController.c(i10));
                }
            }
            java.lang.CharSequence charSequence2 = this.f7085h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            java.lang.CharSequence charSequence3 = this.f7086i;
            if (charSequence3 == null && this.f7087j == null) {
                alertController2 = alertController;
            } else {
                alertController.k(-1, charSequence3, this.f7088k, null, this.f7087j);
                alertController2 = alertController;
            }
            java.lang.CharSequence charSequence4 = this.f7089l;
            if (charSequence4 != null || this.f7090m != null) {
                alertController2.k(-2, charSequence4, this.f7091n, null, this.f7090m);
            }
            java.lang.CharSequence charSequence5 = this.f7092o;
            if (charSequence5 != null || this.f7093p != null) {
                alertController2.k(-3, charSequence5, this.f7094q, null, this.f7093p);
            }
            if (this.f7099v != null || this.f7073K != null || this.f7100w != null) {
                b(alertController2);
            }
            android.view.View view2 = this.f7103z;
            if (view2 != null) {
                if (this.f7067E) {
                    alertController2.t(view2, this.f7063A, this.f7064B, this.f7065C, this.f7066D);
                    return;
                } else {
                    alertController2.s(view2);
                    return;
                }
            }
            int i11 = this.f7102y;
            if (i11 != 0) {
                alertController2.r(i11);
            }
        }
    }

    private static final class g extends android.os.Handler {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.ref.WeakReference f7116a;

        public g(android.content.DialogInterface dialogInterface) {
            this.f7116a = new java.lang.ref.WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            int i9 = message.what;
            if (i9 == -3 || i9 == -2 || i9 == -1) {
                ((android.content.DialogInterface.OnClickListener) message.obj).onClick((android.content.DialogInterface) this.f7116a.get(), message.what);
            } else {
                if (i9 != 1) {
                    return;
                }
                ((android.content.DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class h extends android.widget.ArrayAdapter {
        public h(android.content.Context context, int i9, int i10, java.lang.CharSequence[] charSequenceArr) {
            super(context, i9, i10, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i9) {
            return i9;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(android.content.Context context, androidx.appcompat.app.w wVar, android.view.Window window) {
        this.f7022a = context;
        this.f7023b = wVar;
        this.f7024c = window;
        this.f7020R = new androidx.appcompat.app.AlertController.g(wVar);
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, n.j.f29124F, n.AbstractC2960a.f28936k, 0);
        this.f7012J = obtainStyledAttributes.getResourceId(n.j.f29129G, 0);
        this.f7013K = obtainStyledAttributes.getResourceId(n.j.f29139I, 0);
        this.f7014L = obtainStyledAttributes.getResourceId(n.j.f29149K, 0);
        this.f7015M = obtainStyledAttributes.getResourceId(n.j.f29154L, 0);
        this.f7016N = obtainStyledAttributes.getResourceId(n.j.f29164N, 0);
        this.f7017O = obtainStyledAttributes.getResourceId(n.j.f29144J, 0);
        this.f7018P = obtainStyledAttributes.getBoolean(n.j.f29159M, true);
        this.f7025d = obtainStyledAttributes.getDimensionPixelSize(n.j.f29134H, 0);
        obtainStyledAttributes.recycle();
        wVar.k(1);
    }

    static boolean a(android.view.View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof android.view.ViewGroup)) {
            return false;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(android.widget.Button button) {
        android.widget.LinearLayout.LayoutParams layoutParams = (android.widget.LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void f(android.view.View view, android.view.View view2, android.view.View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private android.view.ViewGroup i(android.view.View view, android.view.View view2) {
        if (view == null) {
            if (view2 instanceof android.view.ViewStub) {
                view2 = ((android.view.ViewStub) view2).inflate();
            }
            return (android.view.ViewGroup) view2;
        }
        if (view2 != null) {
            android.view.ViewParent parent = view2.getParent();
            if (parent instanceof android.view.ViewGroup) {
                ((android.view.ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof android.view.ViewStub) {
            view = ((android.view.ViewStub) view).inflate();
        }
        return (android.view.ViewGroup) view;
    }

    private int j() {
        int i9 = this.f7013K;
        return i9 == 0 ? this.f7012J : this.f7019Q == 1 ? i9 : this.f7012J;
    }

    private void p(android.view.ViewGroup viewGroup, android.view.View view, int i9, int i10) {
        android.view.View findViewById = this.f7024c.findViewById(n.AbstractC2965f.f29056v);
        android.view.View findViewById2 = this.f7024c.findViewById(n.AbstractC2965f.f29055u);
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            W.X.E0(view, i9, i10);
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 != null) {
                viewGroup.removeView(findViewById2);
                return;
            }
            return;
        }
        if (findViewById != null && (i9 & 1) == 0) {
            viewGroup.removeView(findViewById);
            findViewById = null;
        }
        if (findViewById2 != null && (i9 & 2) == 0) {
            viewGroup.removeView(findViewById2);
            findViewById2 = null;
        }
        if (findViewById == null && findViewById2 == null) {
            return;
        }
        if (this.f7027f != null) {
            this.f7003A.setOnScrollChangeListener(new androidx.appcompat.app.AlertController.b(findViewById, findViewById2));
            this.f7003A.post(new androidx.appcompat.app.AlertController.c(findViewById, findViewById2));
            return;
        }
        android.widget.ListView listView = this.f7028g;
        if (listView != null) {
            listView.setOnScrollListener(new androidx.appcompat.app.AlertController.d(findViewById, findViewById2));
            this.f7028g.post(new androidx.appcompat.app.AlertController.e(findViewById, findViewById2));
            return;
        }
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    private void u(android.view.ViewGroup viewGroup) {
        int i9;
        android.widget.Button button = (android.widget.Button) viewGroup.findViewById(android.R.id.button1);
        this.f7036o = button;
        button.setOnClickListener(this.f7021S);
        if (android.text.TextUtils.isEmpty(this.f7037p) && this.f7039r == null) {
            this.f7036o.setVisibility(8);
            i9 = 0;
        } else {
            this.f7036o.setText(this.f7037p);
            android.graphics.drawable.Drawable drawable = this.f7039r;
            if (drawable != null) {
                int i10 = this.f7025d;
                drawable.setBounds(0, 0, i10, i10);
                this.f7036o.setCompoundDrawables(this.f7039r, null, null, null);
            }
            this.f7036o.setVisibility(0);
            i9 = 1;
        }
        android.widget.Button button2 = (android.widget.Button) viewGroup.findViewById(android.R.id.button2);
        this.f7040s = button2;
        button2.setOnClickListener(this.f7021S);
        if (android.text.TextUtils.isEmpty(this.f7041t) && this.f7043v == null) {
            this.f7040s.setVisibility(8);
        } else {
            this.f7040s.setText(this.f7041t);
            android.graphics.drawable.Drawable drawable2 = this.f7043v;
            if (drawable2 != null) {
                int i11 = this.f7025d;
                drawable2.setBounds(0, 0, i11, i11);
                this.f7040s.setCompoundDrawables(this.f7043v, null, null, null);
            }
            this.f7040s.setVisibility(0);
            i9 |= 2;
        }
        android.widget.Button button3 = (android.widget.Button) viewGroup.findViewById(android.R.id.button3);
        this.f7044w = button3;
        button3.setOnClickListener(this.f7021S);
        if (android.text.TextUtils.isEmpty(this.f7045x) && this.f7047z == null) {
            this.f7044w.setVisibility(8);
        } else {
            this.f7044w.setText(this.f7045x);
            android.graphics.drawable.Drawable drawable3 = this.f7047z;
            if (drawable3 != null) {
                int i12 = this.f7025d;
                drawable3.setBounds(0, 0, i12, i12);
                this.f7044w.setCompoundDrawables(this.f7047z, null, null, null);
            }
            this.f7044w.setVisibility(0);
            i9 |= 4;
        }
        if (z(this.f7022a)) {
            if (i9 == 1) {
                b(this.f7036o);
            } else if (i9 == 2) {
                b(this.f7040s);
            } else if (i9 == 4) {
                b(this.f7044w);
            }
        }
        if (i9 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(android.view.ViewGroup viewGroup) {
        androidx.core.widget.NestedScrollView nestedScrollView = (androidx.core.widget.NestedScrollView) this.f7024c.findViewById(n.AbstractC2965f.f29057w);
        this.f7003A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f7003A.setNestedScrollingEnabled(false);
        android.widget.TextView textView = (android.widget.TextView) viewGroup.findViewById(android.R.id.message);
        this.f7008F = textView;
        if (textView == null) {
            return;
        }
        java.lang.CharSequence charSequence = this.f7027f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f7003A.removeView(this.f7008F);
        if (this.f7028g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        android.view.ViewGroup viewGroup2 = (android.view.ViewGroup) this.f7003A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.f7003A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f7028g, indexOfChild, new android.view.ViewGroup.LayoutParams(-1, -1));
    }

    private void w(android.view.ViewGroup viewGroup) {
        android.view.View view = this.f7029h;
        if (view == null) {
            view = this.f7030i != 0 ? android.view.LayoutInflater.from(this.f7022a).inflate(this.f7030i, viewGroup, false) : null;
        }
        boolean z9 = view != null;
        if (!z9 || !a(view)) {
            this.f7024c.setFlags(131072, 131072);
        }
        if (!z9) {
            viewGroup.setVisibility(8);
            return;
        }
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) this.f7024c.findViewById(n.AbstractC2965f.f29048n);
        frameLayout.addView(view, new android.view.ViewGroup.LayoutParams(-1, -1));
        if (this.f7035n) {
            frameLayout.setPadding(this.f7031j, this.f7032k, this.f7033l, this.f7034m);
        }
        if (this.f7028g != null) {
            ((android.widget.LinearLayout.LayoutParams) ((androidx.appcompat.widget.I.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void x(android.view.ViewGroup viewGroup) {
        if (this.f7009G != null) {
            viewGroup.addView(this.f7009G, 0, new android.view.ViewGroup.LayoutParams(-1, -2));
            this.f7024c.findViewById(n.AbstractC2965f.f29033O).setVisibility(8);
            return;
        }
        this.f7006D = (android.widget.ImageView) this.f7024c.findViewById(android.R.id.icon);
        if (android.text.TextUtils.isEmpty(this.f7026e) || !this.f7018P) {
            this.f7024c.findViewById(n.AbstractC2965f.f29033O).setVisibility(8);
            this.f7006D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        android.widget.TextView textView = (android.widget.TextView) this.f7024c.findViewById(n.AbstractC2965f.f29044j);
        this.f7007E = textView;
        textView.setText(this.f7026e);
        int i9 = this.f7004B;
        if (i9 != 0) {
            this.f7006D.setImageResource(i9);
            return;
        }
        android.graphics.drawable.Drawable drawable = this.f7005C;
        if (drawable != null) {
            this.f7006D.setImageDrawable(drawable);
        } else {
            this.f7007E.setPadding(this.f7006D.getPaddingLeft(), this.f7006D.getPaddingTop(), this.f7006D.getPaddingRight(), this.f7006D.getPaddingBottom());
            this.f7006D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        android.view.View findViewById;
        android.widget.ListAdapter listAdapter;
        android.view.View findViewById2;
        android.view.View findViewById3 = this.f7024c.findViewById(n.AbstractC2965f.f29054t);
        android.view.View findViewById4 = findViewById3.findViewById(n.AbstractC2965f.f29034P);
        android.view.View findViewById5 = findViewById3.findViewById(n.AbstractC2965f.f29047m);
        android.view.View findViewById6 = findViewById3.findViewById(n.AbstractC2965f.f29045k);
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) findViewById3.findViewById(n.AbstractC2965f.f29049o);
        w(viewGroup);
        android.view.View findViewById7 = viewGroup.findViewById(n.AbstractC2965f.f29034P);
        android.view.View findViewById8 = viewGroup.findViewById(n.AbstractC2965f.f29047m);
        android.view.View findViewById9 = viewGroup.findViewById(n.AbstractC2965f.f29045k);
        android.view.ViewGroup i9 = i(findViewById7, findViewById4);
        android.view.ViewGroup i10 = i(findViewById8, findViewById5);
        android.view.ViewGroup i11 = i(findViewById9, findViewById6);
        v(i10);
        u(i11);
        x(i9);
        boolean z9 = viewGroup.getVisibility() != 8;
        boolean z10 = (i9 == null || i9.getVisibility() == 8) ? 0 : 1;
        boolean z11 = (i11 == null || i11.getVisibility() == 8) ? false : true;
        if (!z11 && i10 != null && (findViewById2 = i10.findViewById(n.AbstractC2965f.f29029K)) != null) {
            findViewById2.setVisibility(0);
        }
        if (z10 != 0) {
            androidx.core.widget.NestedScrollView nestedScrollView = this.f7003A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            android.view.View findViewById10 = (this.f7027f == null && this.f7028g == null) ? null : i9.findViewById(n.AbstractC2965f.f29032N);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        } else if (i10 != null && (findViewById = i10.findViewById(n.AbstractC2965f.f29030L)) != null) {
            findViewById.setVisibility(0);
        }
        android.widget.ListView listView = this.f7028g;
        if (listView instanceof androidx.appcompat.app.AlertController.RecycleListView) {
            ((androidx.appcompat.app.AlertController.RecycleListView) listView).a(z10, z11);
        }
        if (!z9) {
            android.view.View view = this.f7028g;
            if (view == null) {
                view = this.f7003A;
            }
            if (view != null) {
                p(i10, view, z10 | (z11 ? 2 : 0), 3);
            }
        }
        android.widget.ListView listView2 = this.f7028g;
        if (listView2 == null || (listAdapter = this.f7010H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i12 = this.f7011I;
        if (i12 > -1) {
            listView2.setItemChecked(i12, true);
            listView2.setSelection(i12);
        }
    }

    private static boolean z(android.content.Context context) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        context.getTheme().resolveAttribute(n.AbstractC2960a.f28935j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i9) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        this.f7022a.getTheme().resolveAttribute(i9, typedValue, true);
        return typedValue.resourceId;
    }

    public android.widget.ListView d() {
        return this.f7028g;
    }

    public void e() {
        this.f7023b.setContentView(j());
        y();
    }

    public boolean g(int i9, android.view.KeyEvent keyEvent) {
        androidx.core.widget.NestedScrollView nestedScrollView = this.f7003A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean h(int i9, android.view.KeyEvent keyEvent) {
        androidx.core.widget.NestedScrollView nestedScrollView = this.f7003A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void k(int i9, java.lang.CharSequence charSequence, android.content.DialogInterface.OnClickListener onClickListener, android.os.Message message, android.graphics.drawable.Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f7020R.obtainMessage(i9, onClickListener);
        }
        if (i9 == -3) {
            this.f7045x = charSequence;
            this.f7046y = message;
            this.f7047z = drawable;
        } else if (i9 == -2) {
            this.f7041t = charSequence;
            this.f7042u = message;
            this.f7043v = drawable;
        } else {
            if (i9 != -1) {
                throw new java.lang.IllegalArgumentException("Button does not exist");
            }
            this.f7037p = charSequence;
            this.f7038q = message;
            this.f7039r = drawable;
        }
    }

    public void l(android.view.View view) {
        this.f7009G = view;
    }

    public void m(int i9) {
        this.f7005C = null;
        this.f7004B = i9;
        android.widget.ImageView imageView = this.f7006D;
        if (imageView != null) {
            if (i9 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f7006D.setImageResource(this.f7004B);
            }
        }
    }

    public void n(android.graphics.drawable.Drawable drawable) {
        this.f7005C = drawable;
        this.f7004B = 0;
        android.widget.ImageView imageView = this.f7006D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f7006D.setImageDrawable(drawable);
            }
        }
    }

    public void o(java.lang.CharSequence charSequence) {
        this.f7027f = charSequence;
        android.widget.TextView textView = this.f7008F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(java.lang.CharSequence charSequence) {
        this.f7026e = charSequence;
        android.widget.TextView textView = this.f7007E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i9) {
        this.f7029h = null;
        this.f7030i = i9;
        this.f7035n = false;
    }

    public void s(android.view.View view) {
        this.f7029h = view;
        this.f7030i = 0;
        this.f7035n = false;
    }

    public void t(android.view.View view, int i9, int i10, int i11, int i12) {
        this.f7029h = view;
        this.f7030i = 0;
        this.f7035n = true;
        this.f7031j = i9;
        this.f7032k = i10;
        this.f7033l = i11;
        this.f7034m = i12;
    }
}
