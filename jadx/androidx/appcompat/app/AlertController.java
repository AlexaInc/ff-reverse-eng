package androidx.appcompat.app;

import W.X;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.I;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import n.AbstractC2186a;
import n.AbstractC2191f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AlertController {

    /* renamed from: A, reason: collision with root package name */
    NestedScrollView f4060A;

    /* renamed from: C, reason: collision with root package name */
    private Drawable f4062C;

    /* renamed from: D, reason: collision with root package name */
    private ImageView f4063D;

    /* renamed from: E, reason: collision with root package name */
    private TextView f4064E;

    /* renamed from: F, reason: collision with root package name */
    private TextView f4065F;

    /* renamed from: G, reason: collision with root package name */
    private View f4066G;

    /* renamed from: H, reason: collision with root package name */
    ListAdapter f4067H;

    /* renamed from: J, reason: collision with root package name */
    private int f4069J;

    /* renamed from: K, reason: collision with root package name */
    private int f4070K;

    /* renamed from: L, reason: collision with root package name */
    int f4071L;

    /* renamed from: M, reason: collision with root package name */
    int f4072M;

    /* renamed from: N, reason: collision with root package name */
    int f4073N;

    /* renamed from: O, reason: collision with root package name */
    int f4074O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f4075P;

    /* renamed from: R, reason: collision with root package name */
    Handler f4077R;

    /* renamed from: a, reason: collision with root package name */
    private final Context f4079a;

    /* renamed from: b, reason: collision with root package name */
    final w f4080b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f4081c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4082d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f4083e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f4084f;

    /* renamed from: g, reason: collision with root package name */
    ListView f4085g;

    /* renamed from: h, reason: collision with root package name */
    private View f4086h;

    /* renamed from: i, reason: collision with root package name */
    private int f4087i;

    /* renamed from: j, reason: collision with root package name */
    private int f4088j;

    /* renamed from: k, reason: collision with root package name */
    private int f4089k;

    /* renamed from: l, reason: collision with root package name */
    private int f4090l;

    /* renamed from: m, reason: collision with root package name */
    private int f4091m;

    /* renamed from: o, reason: collision with root package name */
    Button f4093o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f4094p;

    /* renamed from: q, reason: collision with root package name */
    Message f4095q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f4096r;

    /* renamed from: s, reason: collision with root package name */
    Button f4097s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f4098t;

    /* renamed from: u, reason: collision with root package name */
    Message f4099u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f4100v;

    /* renamed from: w, reason: collision with root package name */
    Button f4101w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f4102x;

    /* renamed from: y, reason: collision with root package name */
    Message f4103y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f4104z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4092n = false;

    /* renamed from: B, reason: collision with root package name */
    private int f4061B = 0;

    /* renamed from: I, reason: collision with root package name */
    int f4068I = -1;

    /* renamed from: Q, reason: collision with root package name */
    private int f4076Q = 0;

    /* renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f4078S = new a();

    public static class RecycleListView extends ListView {

        /* renamed from: a, reason: collision with root package name */
        private final int f4105a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4106b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f22228c2);
            this.f4106b = obtainStyledAttributes.getDimensionPixelOffset(n.j.f22233d2, -1);
            this.f4105a = obtainStyledAttributes.getDimensionPixelOffset(n.j.f22238e2, -1);
        }

        public void a(boolean z5, boolean z6) {
            if (z6 && z5) {
                return;
            }
            setPadding(getPaddingLeft(), z5 ? getPaddingTop() : this.f4105a, getPaddingRight(), z6 ? getPaddingBottom() : this.f4106b);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message obtain = (view != alertController.f4093o || (message3 = alertController.f4095q) == null) ? (view != alertController.f4097s || (message2 = alertController.f4099u) == null) ? (view != alertController.f4101w || (message = alertController.f4103y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f4077R.obtainMessage(1, alertController2.f4080b).sendToTarget();
        }
    }

    class b implements NestedScrollView.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4108a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4109b;

        b(View view, View view2) {
            this.f4108a = view;
            this.f4109b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.e
        public void a(NestedScrollView nestedScrollView, int i5, int i6, int i7, int i8) {
            AlertController.f(nestedScrollView, this.f4108a, this.f4109b);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4111a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4112b;

        c(View view, View view2) {
            this.f4111a = view;
            this.f4112b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.f4060A, this.f4111a, this.f4112b);
        }
    }

    class d implements AbsListView.OnScrollListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4114a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4115b;

        d(View view, View view2) {
            this.f4114a = view;
            this.f4115b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i5, int i6, int i7) {
            AlertController.f(absListView, this.f4114a, this.f4115b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i5) {
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4117a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4118b;

        e(View view, View view2) {
            this.f4117a = view;
            this.f4118b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.f4085g, this.f4117a, this.f4118b);
        }
    }

    public static class f {

        /* renamed from: A, reason: collision with root package name */
        public int f4120A;

        /* renamed from: B, reason: collision with root package name */
        public int f4121B;

        /* renamed from: C, reason: collision with root package name */
        public int f4122C;

        /* renamed from: D, reason: collision with root package name */
        public int f4123D;

        /* renamed from: F, reason: collision with root package name */
        public boolean[] f4125F;

        /* renamed from: G, reason: collision with root package name */
        public boolean f4126G;

        /* renamed from: H, reason: collision with root package name */
        public boolean f4127H;

        /* renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f4129J;

        /* renamed from: K, reason: collision with root package name */
        public Cursor f4130K;

        /* renamed from: L, reason: collision with root package name */
        public String f4131L;

        /* renamed from: M, reason: collision with root package name */
        public String f4132M;

        /* renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f4133N;

        /* renamed from: a, reason: collision with root package name */
        public final Context f4135a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f4136b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f4138d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f4140f;

        /* renamed from: g, reason: collision with root package name */
        public View f4141g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f4142h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f4143i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f4144j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f4145k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f4146l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f4147m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f4148n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f4149o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f4150p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f4151q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f4153s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f4154t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f4155u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f4156v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f4157w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f4158x;

        /* renamed from: y, reason: collision with root package name */
        public int f4159y;

        /* renamed from: z, reason: collision with root package name */
        public View f4160z;

        /* renamed from: c, reason: collision with root package name */
        public int f4137c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f4139e = 0;

        /* renamed from: E, reason: collision with root package name */
        public boolean f4124E = false;

        /* renamed from: I, reason: collision with root package name */
        public int f4128I = -1;

        /* renamed from: O, reason: collision with root package name */
        public boolean f4134O = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f4152r = true;

        class a extends ArrayAdapter {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f4161a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i5, int i6, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i5, i6, charSequenceArr);
                this.f4161a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i5, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i5, view, viewGroup);
                boolean[] zArr = f.this.f4125F;
                if (zArr != null && zArr[i5]) {
                    this.f4161a.setItemChecked(i5, true);
                }
                return view2;
            }
        }

        class b extends CursorAdapter {

            /* renamed from: a, reason: collision with root package name */
            private final int f4163a;

            /* renamed from: b, reason: collision with root package name */
            private final int f4164b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f4165c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f4166d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z5, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z5);
                this.f4165c = recycleListView;
                this.f4166d = alertController;
                Cursor cursor2 = getCursor();
                this.f4163a = cursor2.getColumnIndexOrThrow(f.this.f4131L);
                this.f4164b = cursor2.getColumnIndexOrThrow(f.this.f4132M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f4163a));
                this.f4165c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f4164b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f4136b.inflate(this.f4166d.f4072M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f4168a;

            c(AlertController alertController) {
                this.f4168a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
                f.this.f4158x.onClick(this.f4168a.f4080b, i5);
                if (f.this.f4127H) {
                    return;
                }
                this.f4168a.f4080b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f4170a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f4171b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f4170a = recycleListView;
                this.f4171b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
                boolean[] zArr = f.this.f4125F;
                if (zArr != null) {
                    zArr[i5] = this.f4170a.isItemChecked(i5);
                }
                f.this.f4129J.onClick(this.f4171b.f4080b, i5, this.f4170a.isItemChecked(i5));
            }
        }

        public f(Context context) {
            this.f4135a = context;
            this.f4136b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            f fVar;
            AlertController alertController2;
            ListAdapter listAdapter;
            RecycleListView recycleListView = (RecycleListView) this.f4136b.inflate(alertController.f4071L, (ViewGroup) null);
            if (!this.f4126G) {
                fVar = this;
                alertController2 = alertController;
                int i5 = fVar.f4127H ? alertController2.f4073N : alertController2.f4074O;
                if (fVar.f4130K != null) {
                    listAdapter = new SimpleCursorAdapter(fVar.f4135a, i5, fVar.f4130K, new String[]{fVar.f4131L}, new int[]{R.id.text1});
                } else {
                    listAdapter = fVar.f4157w;
                    if (listAdapter == null) {
                        listAdapter = new h(fVar.f4135a, i5, R.id.text1, fVar.f4156v);
                    }
                }
            } else if (this.f4130K == null) {
                fVar = this;
                listAdapter = fVar.new a(this.f4135a, alertController.f4072M, R.id.text1, this.f4156v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                fVar = this;
                alertController2 = alertController;
                listAdapter = fVar.new b(fVar.f4135a, fVar.f4130K, false, recycleListView, alertController2);
            }
            alertController2.f4067H = listAdapter;
            alertController2.f4068I = fVar.f4128I;
            if (fVar.f4158x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (fVar.f4129J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = fVar.f4133N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (fVar.f4127H) {
                recycleListView.setChoiceMode(1);
            } else if (fVar.f4126G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f4085g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f4141g;
            if (view != null) {
                alertController.l(view);
            } else {
                CharSequence charSequence = this.f4140f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                Drawable drawable = this.f4138d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i5 = this.f4137c;
                if (i5 != 0) {
                    alertController.m(i5);
                }
                int i6 = this.f4139e;
                if (i6 != 0) {
                    alertController.m(alertController.c(i6));
                }
            }
            CharSequence charSequence2 = this.f4142h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            CharSequence charSequence3 = this.f4143i;
            if (charSequence3 == null && this.f4144j == null) {
                alertController2 = alertController;
            } else {
                alertController.k(-1, charSequence3, this.f4145k, null, this.f4144j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f4146l;
            if (charSequence4 != null || this.f4147m != null) {
                alertController2.k(-2, charSequence4, this.f4148n, null, this.f4147m);
            }
            CharSequence charSequence5 = this.f4149o;
            if (charSequence5 != null || this.f4150p != null) {
                alertController2.k(-3, charSequence5, this.f4151q, null, this.f4150p);
            }
            if (this.f4156v != null || this.f4130K != null || this.f4157w != null) {
                b(alertController2);
            }
            View view2 = this.f4160z;
            if (view2 != null) {
                if (this.f4124E) {
                    alertController2.t(view2, this.f4120A, this.f4121B, this.f4122C, this.f4123D);
                    return;
                } else {
                    alertController2.s(view2);
                    return;
                }
            }
            int i7 = this.f4159y;
            if (i7 != 0) {
                alertController2.r(i7);
            }
        }
    }

    private static final class g extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f4173a;

        public g(DialogInterface dialogInterface) {
            this.f4173a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == -3 || i5 == -2 || i5 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f4173a.get(), message.what);
            } else {
                if (i5 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class h extends ArrayAdapter {
        public h(Context context, int i5, int i6, CharSequence[] charSequenceArr) {
            super(context, i5, i6, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, w wVar, Window window) {
        this.f4079a = context;
        this.f4080b = wVar;
        this.f4081c = window;
        this.f4077R = new g(wVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, n.j.f22116F, AbstractC2186a.f21928k, 0);
        this.f4069J = obtainStyledAttributes.getResourceId(n.j.f22121G, 0);
        this.f4070K = obtainStyledAttributes.getResourceId(n.j.f22131I, 0);
        this.f4071L = obtainStyledAttributes.getResourceId(n.j.f22141K, 0);
        this.f4072M = obtainStyledAttributes.getResourceId(n.j.f22146L, 0);
        this.f4073N = obtainStyledAttributes.getResourceId(n.j.f22156N, 0);
        this.f4074O = obtainStyledAttributes.getResourceId(n.j.f22136J, 0);
        this.f4075P = obtainStyledAttributes.getBoolean(n.j.f22151M, true);
        this.f4082d = obtainStyledAttributes.getDimensionPixelSize(n.j.f22126H, 0);
        obtainStyledAttributes.recycle();
        wVar.k(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void f(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private ViewGroup i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int j() {
        int i5 = this.f4070K;
        return i5 == 0 ? this.f4069J : this.f4076Q == 1 ? i5 : this.f4069J;
    }

    private void p(ViewGroup viewGroup, View view, int i5, int i6) {
        View findViewById = this.f4081c.findViewById(AbstractC2191f.f22048v);
        View findViewById2 = this.f4081c.findViewById(AbstractC2191f.f22047u);
        if (Build.VERSION.SDK_INT >= 23) {
            X.E0(view, i5, i6);
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 != null) {
                viewGroup.removeView(findViewById2);
                return;
            }
            return;
        }
        if (findViewById != null && (i5 & 1) == 0) {
            viewGroup.removeView(findViewById);
            findViewById = null;
        }
        if (findViewById2 != null && (i5 & 2) == 0) {
            viewGroup.removeView(findViewById2);
            findViewById2 = null;
        }
        if (findViewById == null && findViewById2 == null) {
            return;
        }
        if (this.f4084f != null) {
            this.f4060A.setOnScrollChangeListener(new b(findViewById, findViewById2));
            this.f4060A.post(new c(findViewById, findViewById2));
            return;
        }
        ListView listView = this.f4085g;
        if (listView != null) {
            listView.setOnScrollListener(new d(findViewById, findViewById2));
            this.f4085g.post(new e(findViewById, findViewById2));
            return;
        }
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    private void u(ViewGroup viewGroup) {
        int i5;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f4093o = button;
        button.setOnClickListener(this.f4078S);
        if (TextUtils.isEmpty(this.f4094p) && this.f4096r == null) {
            this.f4093o.setVisibility(8);
            i5 = 0;
        } else {
            this.f4093o.setText(this.f4094p);
            Drawable drawable = this.f4096r;
            if (drawable != null) {
                int i6 = this.f4082d;
                drawable.setBounds(0, 0, i6, i6);
                this.f4093o.setCompoundDrawables(this.f4096r, null, null, null);
            }
            this.f4093o.setVisibility(0);
            i5 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f4097s = button2;
        button2.setOnClickListener(this.f4078S);
        if (TextUtils.isEmpty(this.f4098t) && this.f4100v == null) {
            this.f4097s.setVisibility(8);
        } else {
            this.f4097s.setText(this.f4098t);
            Drawable drawable2 = this.f4100v;
            if (drawable2 != null) {
                int i7 = this.f4082d;
                drawable2.setBounds(0, 0, i7, i7);
                this.f4097s.setCompoundDrawables(this.f4100v, null, null, null);
            }
            this.f4097s.setVisibility(0);
            i5 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f4101w = button3;
        button3.setOnClickListener(this.f4078S);
        if (TextUtils.isEmpty(this.f4102x) && this.f4104z == null) {
            this.f4101w.setVisibility(8);
        } else {
            this.f4101w.setText(this.f4102x);
            Drawable drawable3 = this.f4104z;
            if (drawable3 != null) {
                int i8 = this.f4082d;
                drawable3.setBounds(0, 0, i8, i8);
                this.f4101w.setCompoundDrawables(this.f4104z, null, null, null);
            }
            this.f4101w.setVisibility(0);
            i5 |= 4;
        }
        if (z(this.f4079a)) {
            if (i5 == 1) {
                b(this.f4093o);
            } else if (i5 == 2) {
                b(this.f4097s);
            } else if (i5 == 4) {
                b(this.f4101w);
            }
        }
        if (i5 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f4081c.findViewById(AbstractC2191f.f22049w);
        this.f4060A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f4060A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f4065F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f4084f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f4060A.removeView(this.f4065F);
        if (this.f4085g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f4060A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.f4060A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f4085g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void w(ViewGroup viewGroup) {
        View view = this.f4086h;
        if (view == null) {
            view = this.f4087i != 0 ? LayoutInflater.from(this.f4079a).inflate(this.f4087i, viewGroup, false) : null;
        }
        boolean z5 = view != null;
        if (!z5 || !a(view)) {
            this.f4081c.setFlags(131072, 131072);
        }
        if (!z5) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f4081c.findViewById(AbstractC2191f.f22040n);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.f4092n) {
            frameLayout.setPadding(this.f4088j, this.f4089k, this.f4090l, this.f4091m);
        }
        if (this.f4085g != null) {
            ((LinearLayout.LayoutParams) ((I.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void x(ViewGroup viewGroup) {
        if (this.f4066G != null) {
            viewGroup.addView(this.f4066G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f4081c.findViewById(AbstractC2191f.f22025O).setVisibility(8);
            return;
        }
        this.f4063D = (ImageView) this.f4081c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f4083e) || !this.f4075P) {
            this.f4081c.findViewById(AbstractC2191f.f22025O).setVisibility(8);
            this.f4063D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f4081c.findViewById(AbstractC2191f.f22036j);
        this.f4064E = textView;
        textView.setText(this.f4083e);
        int i5 = this.f4061B;
        if (i5 != 0) {
            this.f4063D.setImageResource(i5);
            return;
        }
        Drawable drawable = this.f4062C;
        if (drawable != null) {
            this.f4063D.setImageDrawable(drawable);
        } else {
            this.f4064E.setPadding(this.f4063D.getPaddingLeft(), this.f4063D.getPaddingTop(), this.f4063D.getPaddingRight(), this.f4063D.getPaddingBottom());
            this.f4063D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3 = this.f4081c.findViewById(AbstractC2191f.f22046t);
        View findViewById4 = findViewById3.findViewById(AbstractC2191f.f22026P);
        View findViewById5 = findViewById3.findViewById(AbstractC2191f.f22039m);
        View findViewById6 = findViewById3.findViewById(AbstractC2191f.f22037k);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(AbstractC2191f.f22041o);
        w(viewGroup);
        View findViewById7 = viewGroup.findViewById(AbstractC2191f.f22026P);
        View findViewById8 = viewGroup.findViewById(AbstractC2191f.f22039m);
        View findViewById9 = viewGroup.findViewById(AbstractC2191f.f22037k);
        ViewGroup i5 = i(findViewById7, findViewById4);
        ViewGroup i6 = i(findViewById8, findViewById5);
        ViewGroup i7 = i(findViewById9, findViewById6);
        v(i6);
        u(i7);
        x(i5);
        boolean z5 = viewGroup.getVisibility() != 8;
        boolean z6 = (i5 == null || i5.getVisibility() == 8) ? 0 : 1;
        boolean z7 = (i7 == null || i7.getVisibility() == 8) ? false : true;
        if (!z7 && i6 != null && (findViewById2 = i6.findViewById(AbstractC2191f.f22021K)) != null) {
            findViewById2.setVisibility(0);
        }
        if (z6 != 0) {
            NestedScrollView nestedScrollView = this.f4060A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View findViewById10 = (this.f4084f == null && this.f4085g == null) ? null : i5.findViewById(AbstractC2191f.f22024N);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        } else if (i6 != null && (findViewById = i6.findViewById(AbstractC2191f.f22022L)) != null) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f4085g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z6, z7);
        }
        if (!z5) {
            View view = this.f4085g;
            if (view == null) {
                view = this.f4060A;
            }
            if (view != null) {
                p(i6, view, z6 | (z7 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f4085g;
        if (listView2 == null || (listAdapter = this.f4067H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i8 = this.f4068I;
        if (i8 > -1) {
            listView2.setItemChecked(i8, true);
            listView2.setSelection(i8);
        }
    }

    private static boolean z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC2186a.f21927j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i5) {
        TypedValue typedValue = new TypedValue();
        this.f4079a.getTheme().resolveAttribute(i5, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f4085g;
    }

    public void e() {
        this.f4080b.setContentView(j());
        y();
    }

    public boolean g(int i5, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4060A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean h(int i5, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4060A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void k(int i5, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f4077R.obtainMessage(i5, onClickListener);
        }
        if (i5 == -3) {
            this.f4102x = charSequence;
            this.f4103y = message;
            this.f4104z = drawable;
        } else if (i5 == -2) {
            this.f4098t = charSequence;
            this.f4099u = message;
            this.f4100v = drawable;
        } else {
            if (i5 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f4094p = charSequence;
            this.f4095q = message;
            this.f4096r = drawable;
        }
    }

    public void l(View view) {
        this.f4066G = view;
    }

    public void m(int i5) {
        this.f4062C = null;
        this.f4061B = i5;
        ImageView imageView = this.f4063D;
        if (imageView != null) {
            if (i5 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f4063D.setImageResource(this.f4061B);
            }
        }
    }

    public void n(Drawable drawable) {
        this.f4062C = drawable;
        this.f4061B = 0;
        ImageView imageView = this.f4063D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f4063D.setImageDrawable(drawable);
            }
        }
    }

    public void o(CharSequence charSequence) {
        this.f4084f = charSequence;
        TextView textView = this.f4065F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(CharSequence charSequence) {
        this.f4083e = charSequence;
        TextView textView = this.f4064E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i5) {
        this.f4086h = null;
        this.f4087i = i5;
        this.f4092n = false;
    }

    public void s(View view) {
        this.f4086h = view;
        this.f4087i = 0;
        this.f4092n = false;
    }

    public void t(View view, int i5, int i6, int i7, int i8) {
        this.f4086h = view;
        this.f4087i = 0;
        this.f4092n = true;
        this.f4088j = i5;
        this.f4089k = i6;
        this.f4090l = i7;
        this.f4091m = i8;
    }
}
