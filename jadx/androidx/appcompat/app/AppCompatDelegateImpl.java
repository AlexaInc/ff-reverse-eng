package androidx.appcompat.app;

import L.h;
import W.AbstractC0367h0;
import W.AbstractC0389t;
import W.AbstractC0391u;
import W.C0363f0;
import W.C0398x0;
import W.G;
import W.X;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0452h;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.W;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.h0;
import androidx.lifecycle.AbstractC0515k;
import com.appff.haptic.base.Utils;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;
import n.AbstractC2186a;
import n.AbstractC2188c;
import n.AbstractC2191f;
import n.AbstractC2192g;
import n.AbstractC2194i;
import o.AbstractC2242a;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AppCompatDelegateImpl extends androidx.appcompat.app.f implements LayoutInflater.Factory2, e.a {

    /* renamed from: M1, reason: collision with root package name */
    private static final y.i f4174M1 = new y.i();

    /* renamed from: N1, reason: collision with root package name */
    private static final boolean f4175N1 = false;

    /* renamed from: O1, reason: collision with root package name */
    private static final int[] f4176O1 = {R.attr.windowBackground};

    /* renamed from: P1, reason: collision with root package name */
    private static final boolean f4177P1 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A1, reason: collision with root package name */
    private n f4178A1;

    /* renamed from: B1, reason: collision with root package name */
    private n f4179B1;

    /* renamed from: C1, reason: collision with root package name */
    boolean f4180C1;

    /* renamed from: D1, reason: collision with root package name */
    int f4181D1;

    /* renamed from: E1, reason: collision with root package name */
    private final Runnable f4182E1;

    /* renamed from: F1, reason: collision with root package name */
    private boolean f4183F1;

    /* renamed from: G1, reason: collision with root package name */
    private Rect f4184G1;

    /* renamed from: H1, reason: collision with root package name */
    private Rect f4185H1;

    /* renamed from: I1, reason: collision with root package name */
    private x f4186I1;

    /* renamed from: J1, reason: collision with root package name */
    private z f4187J1;

    /* renamed from: K1, reason: collision with root package name */
    private OnBackInvokedDispatcher f4188K1;

    /* renamed from: L1, reason: collision with root package name */
    private OnBackInvokedCallback f4189L1;

    /* renamed from: W0, reason: collision with root package name */
    private q f4190W0;

    /* renamed from: X, reason: collision with root package name */
    private CharSequence f4191X;

    /* renamed from: X0, reason: collision with root package name */
    androidx.appcompat.view.b f4192X0;

    /* renamed from: Y, reason: collision with root package name */
    private androidx.appcompat.widget.C f4193Y;

    /* renamed from: Y0, reason: collision with root package name */
    ActionBarContextView f4194Y0;

    /* renamed from: Z, reason: collision with root package name */
    private f f4195Z;

    /* renamed from: Z0, reason: collision with root package name */
    PopupWindow f4196Z0;

    /* renamed from: a1, reason: collision with root package name */
    Runnable f4197a1;

    /* renamed from: b1, reason: collision with root package name */
    C0363f0 f4198b1;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f4199c1;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f4200d1;

    /* renamed from: e1, reason: collision with root package name */
    ViewGroup f4201e1;

    /* renamed from: f1, reason: collision with root package name */
    private TextView f4202f1;

    /* renamed from: g1, reason: collision with root package name */
    private View f4203g1;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f4204h1;

    /* renamed from: i1, reason: collision with root package name */
    private boolean f4205i1;

    /* renamed from: j, reason: collision with root package name */
    final Object f4206j;

    /* renamed from: j1, reason: collision with root package name */
    boolean f4207j1;

    /* renamed from: k, reason: collision with root package name */
    final Context f4208k;

    /* renamed from: k1, reason: collision with root package name */
    boolean f4209k1;

    /* renamed from: l, reason: collision with root package name */
    Window f4210l;

    /* renamed from: l1, reason: collision with root package name */
    boolean f4211l1;

    /* renamed from: m1, reason: collision with root package name */
    boolean f4212m1;

    /* renamed from: n1, reason: collision with root package name */
    boolean f4213n1;

    /* renamed from: o1, reason: collision with root package name */
    private boolean f4214o1;

    /* renamed from: p1, reason: collision with root package name */
    private PanelFeatureState[] f4215p1;

    /* renamed from: q1, reason: collision with root package name */
    private PanelFeatureState f4216q1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f4217r1;

    /* renamed from: s1, reason: collision with root package name */
    private boolean f4218s1;

    /* renamed from: t1, reason: collision with root package name */
    private boolean f4219t1;

    /* renamed from: u1, reason: collision with root package name */
    boolean f4220u1;

    /* renamed from: v, reason: collision with root package name */
    private l f4221v;

    /* renamed from: v1, reason: collision with root package name */
    private Configuration f4222v1;

    /* renamed from: w, reason: collision with root package name */
    final InterfaceC0443d f4223w;

    /* renamed from: w1, reason: collision with root package name */
    private int f4224w1;

    /* renamed from: x, reason: collision with root package name */
    AbstractC0440a f4225x;

    /* renamed from: x1, reason: collision with root package name */
    private int f4226x1;

    /* renamed from: y, reason: collision with root package name */
    MenuInflater f4227y;

    /* renamed from: y1, reason: collision with root package name */
    private int f4228y1;

    /* renamed from: z1, reason: collision with root package name */
    private boolean f4229z1;

    protected static final class PanelFeatureState {

        /* renamed from: a, reason: collision with root package name */
        int f4230a;

        /* renamed from: b, reason: collision with root package name */
        int f4231b;

        /* renamed from: c, reason: collision with root package name */
        int f4232c;

        /* renamed from: d, reason: collision with root package name */
        int f4233d;

        /* renamed from: e, reason: collision with root package name */
        int f4234e;

        /* renamed from: f, reason: collision with root package name */
        int f4235f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f4236g;

        /* renamed from: h, reason: collision with root package name */
        View f4237h;

        /* renamed from: i, reason: collision with root package name */
        View f4238i;

        /* renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f4239j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f4240k;

        /* renamed from: l, reason: collision with root package name */
        Context f4241l;

        /* renamed from: m, reason: collision with root package name */
        boolean f4242m;

        /* renamed from: n, reason: collision with root package name */
        boolean f4243n;

        /* renamed from: o, reason: collision with root package name */
        boolean f4244o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f4245p;

        /* renamed from: q, reason: collision with root package name */
        boolean f4246q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f4247r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f4248s;

        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: a, reason: collision with root package name */
            int f4249a;

            /* renamed from: b, reason: collision with root package name */
            boolean f4250b;

            /* renamed from: c, reason: collision with root package name */
            Bundle f4251c;

            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.i(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.i(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i5) {
                    return new SavedState[i5];
                }
            }

            SavedState() {
            }

            static SavedState i(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f4249a = parcel.readInt();
                boolean z5 = parcel.readInt() == 1;
                savedState.f4250b = z5;
                if (z5) {
                    savedState.f4251c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i5) {
                parcel.writeInt(this.f4249a);
                parcel.writeInt(this.f4250b ? 1 : 0);
                if (this.f4250b) {
                    parcel.writeBundle(this.f4251c);
                }
            }
        }

        PanelFeatureState(int i5) {
            this.f4230a = i5;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f4239j == null) {
                return null;
            }
            if (this.f4240k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f4241l, AbstractC2192g.f22062j);
                this.f4240k = cVar;
                cVar.g(aVar);
                this.f4239j.b(this.f4240k);
            }
            return this.f4240k.h(this.f4236g);
        }

        public boolean b() {
            if (this.f4237h == null) {
                return false;
            }
            return this.f4238i != null || this.f4240k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f4239j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.P(this.f4240k);
            }
            this.f4239j = eVar;
            if (eVar == null || (cVar = this.f4240k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(AbstractC2186a.f21918a, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                newTheme.applyStyle(i5, true);
            }
            newTheme.resolveAttribute(AbstractC2186a.f21908C, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                newTheme.applyStyle(i6, true);
            } else {
                newTheme.applyStyle(AbstractC2194i.f22088b, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f4241l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(n.j.f22336y0);
            this.f4231b = obtainStyledAttributes.getResourceId(n.j.f22097B0, 0);
            this.f4235f = obtainStyledAttributes.getResourceId(n.j.f22092A0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f4181D1 & 1) != 0) {
                appCompatDelegateImpl.f0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f4181D1 & Utils.CONTINUOUS_EVENT) != 0) {
                appCompatDelegateImpl2.f0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f4180C1 = false;
            appCompatDelegateImpl3.f4181D1 = 0;
        }
    }

    class b implements G {
        b() {
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            int k5 = c0398x0.k();
            int c12 = AppCompatDelegateImpl.this.c1(c0398x0, null);
            if (k5 != c12) {
                c0398x0 = c0398x0.o(c0398x0.i(), c12, c0398x0.j(), c0398x0.h());
            }
            return X.a0(view, c0398x0);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.d0();
        }
    }

    class d implements Runnable {

        class a extends AbstractC0367h0 {
            a() {
            }

            @Override // W.InterfaceC0365g0
            public void b(View view) {
                AppCompatDelegateImpl.this.f4194Y0.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f4198b1.g(null);
                AppCompatDelegateImpl.this.f4198b1 = null;
            }

            @Override // W.AbstractC0367h0, W.InterfaceC0365g0
            public void c(View view) {
                AppCompatDelegateImpl.this.f4194Y0.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f4196Z0.showAtLocation(appCompatDelegateImpl.f4194Y0, 55, 0, 0);
            AppCompatDelegateImpl.this.g0();
            if (!AppCompatDelegateImpl.this.R0()) {
                AppCompatDelegateImpl.this.f4194Y0.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f4194Y0.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f4194Y0.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f4198b1 = X.e(appCompatDelegateImpl2.f4194Y0).b(1.0f);
                AppCompatDelegateImpl.this.f4198b1.g(new a());
            }
        }
    }

    class e extends AbstractC0367h0 {
        e() {
        }

        @Override // W.InterfaceC0365g0
        public void b(View view) {
            AppCompatDelegateImpl.this.f4194Y0.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f4198b1.g(null);
            AppCompatDelegateImpl.this.f4198b1 = null;
        }

        @Override // W.AbstractC0367h0, W.InterfaceC0365g0
        public void c(View view) {
            AppCompatDelegateImpl.this.f4194Y0.setVisibility(0);
            if (AppCompatDelegateImpl.this.f4194Y0.getParent() instanceof View) {
                X.l0((View) AppCompatDelegateImpl.this.f4194Y0.getParent());
            }
        }
    }

    private final class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
            AppCompatDelegateImpl.this.W(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback s02 = AppCompatDelegateImpl.this.s0();
            if (s02 == null) {
                return true;
            }
            s02.onMenuOpened(108, eVar);
            return true;
        }
    }

    class g implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private b.a f4259a;

        class a extends AbstractC0367h0 {
            a() {
            }

            @Override // W.InterfaceC0365g0
            public void b(View view) {
                AppCompatDelegateImpl.this.f4194Y0.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f4196Z0;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f4194Y0.getParent() instanceof View) {
                    X.l0((View) AppCompatDelegateImpl.this.f4194Y0.getParent());
                }
                AppCompatDelegateImpl.this.f4194Y0.k();
                AppCompatDelegateImpl.this.f4198b1.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f4198b1 = null;
                X.l0(appCompatDelegateImpl2.f4201e1);
            }
        }

        public g(b.a aVar) {
            this.f4259a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f4259a.a(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f4196Z0 != null) {
                appCompatDelegateImpl.f4210l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f4197a1);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f4194Y0 != null) {
                appCompatDelegateImpl2.g0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f4198b1 = X.e(appCompatDelegateImpl3.f4194Y0).b(0.0f);
                AppCompatDelegateImpl.this.f4198b1.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            InterfaceC0443d interfaceC0443d = appCompatDelegateImpl4.f4223w;
            if (interfaceC0443d != null) {
                interfaceC0443d.e(appCompatDelegateImpl4.f4192X0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f4192X0 = null;
            X.l0(appCompatDelegateImpl5.f4201e1);
            AppCompatDelegateImpl.this.a1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f4259a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            X.l0(AppCompatDelegateImpl.this.f4201e1);
            return this.f4259a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f4259a.d(bVar, menuItem);
        }
    }

    static class h {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class i {
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            boolean equals;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            equals = locales.equals(locales2);
            if (equals) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static R.i b(Configuration configuration) {
            LocaleList locales;
            String languageTags;
            locales = configuration.getLocales();
            languageTags = locales.toLanguageTags();
            return R.i.c(languageTags);
        }

        public static void c(R.i iVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(iVar.h());
            LocaleList.setDefault(forLanguageTags);
        }

        static void d(Configuration configuration, R.i iVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(iVar.h());
            configuration.setLocales(forLanguageTags);
        }
    }

    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            i5 = configuration.colorMode;
            int i13 = i5 & 3;
            i6 = configuration2.colorMode;
            if (i13 != (i6 & 3)) {
                i11 = configuration3.colorMode;
                i12 = configuration2.colorMode;
                configuration3.colorMode = i11 | (i12 & 3);
            }
            i7 = configuration.colorMode;
            int i14 = i7 & 12;
            i8 = configuration2.colorMode;
            if (i14 != (i8 & 12)) {
                i9 = configuration3.colorMode;
                i10 = configuration2.colorMode;
                configuration3.colorMode = i9 | (i10 & 12);
            }
        }
    }

    static class k {
        static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            return onBackInvokedDispatcher;
        }

        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.u
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    AppCompatDelegateImpl.this.A0();
                }
            };
            androidx.appcompat.app.q.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.q.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.p.a(obj2));
        }
    }

    private class m extends n {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f4266c;

        m(Context context) {
            super();
            this.f4266c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public int c() {
            return h.a(this.f4266c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public void d() {
            AppCompatDelegateImpl.this.Q();
        }
    }

    abstract class n {

        /* renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f4268a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                n.this.d();
            }
        }

        n() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f4268a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f4208k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f4268a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b5 = b();
            if (b5 == null || b5.countActions() == 0) {
                return;
            }
            if (this.f4268a == null) {
                this.f4268a = new a();
            }
            AppCompatDelegateImpl.this.f4208k.registerReceiver(this.f4268a, b5);
        }
    }

    private class o extends n {

        /* renamed from: c, reason: collision with root package name */
        private final D f4271c;

        o(D d5) {
            super();
            this.f4271c = d5;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public int c() {
            return this.f4271c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.n
        public void d() {
            AppCompatDelegateImpl.this.Q();
        }
    }

    private class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        private boolean b(int i5, int i6) {
            return i5 < -5 || i6 < -5 || i5 > getWidth() + 5 || i6 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.Y(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i5) {
            setBackgroundDrawable(AbstractC2242a.b(getContext(), i5));
        }
    }

    private final class q implements j.a {
        q() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
            androidx.appcompat.view.menu.e D5 = eVar.D();
            boolean z6 = D5 != eVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z6) {
                eVar = D5;
            }
            PanelFeatureState j02 = appCompatDelegateImpl.j0(eVar);
            if (j02 != null) {
                if (!z6) {
                    AppCompatDelegateImpl.this.Z(j02, z5);
                } else {
                    AppCompatDelegateImpl.this.V(j02.f4230a, j02, D5);
                    AppCompatDelegateImpl.this.Z(j02, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback s02;
            if (eVar != eVar.D()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f4207j1 || (s02 = appCompatDelegateImpl.s0()) == null || AppCompatDelegateImpl.this.f4220u1) {
                return true;
            }
            s02.onMenuOpened(108, eVar);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, InterfaceC0443d interfaceC0443d) {
        this(activity, null, interfaceC0443d, activity);
    }

    private boolean C0(int i5, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState q02 = q0(i5, true);
        if (q02.f4244o) {
            return false;
        }
        return M0(q02, keyEvent);
    }

    private boolean F0(int i5, KeyEvent keyEvent) {
        boolean z5;
        androidx.appcompat.widget.C c5;
        if (this.f4192X0 != null) {
            return false;
        }
        boolean z6 = true;
        PanelFeatureState q02 = q0(i5, true);
        if (i5 != 0 || (c5 = this.f4193Y) == null || !c5.d() || ViewConfiguration.get(this.f4208k).hasPermanentMenuKey()) {
            boolean z7 = q02.f4244o;
            if (z7 || q02.f4243n) {
                Z(q02, true);
                z6 = z7;
            } else {
                if (q02.f4242m) {
                    if (q02.f4247r) {
                        q02.f4242m = false;
                        z5 = M0(q02, keyEvent);
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        J0(q02, keyEvent);
                    }
                }
                z6 = false;
            }
        } else if (this.f4193Y.b()) {
            z6 = this.f4193Y.f();
        } else {
            if (!this.f4220u1 && M0(q02, keyEvent)) {
                z6 = this.f4193Y.g();
            }
            z6 = false;
        }
        if (z6) {
            AudioManager audioManager = (AudioManager) this.f4208k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return z6;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void J0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.J0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    private boolean L0(PanelFeatureState panelFeatureState, int i5, KeyEvent keyEvent, int i6) {
        androidx.appcompat.view.menu.e eVar;
        boolean z5 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f4242m || M0(panelFeatureState, keyEvent)) && (eVar = panelFeatureState.f4239j) != null) {
            z5 = eVar.performShortcut(i5, keyEvent, i6);
        }
        if (z5 && (i6 & 1) == 0 && this.f4193Y == null) {
            Z(panelFeatureState, true);
        }
        return z5;
    }

    private boolean M0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        androidx.appcompat.widget.C c5;
        androidx.appcompat.widget.C c6;
        androidx.appcompat.widget.C c7;
        if (this.f4220u1) {
            return false;
        }
        if (panelFeatureState.f4242m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f4216q1;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            Z(panelFeatureState2, false);
        }
        Window.Callback s02 = s0();
        if (s02 != null) {
            panelFeatureState.f4238i = s02.onCreatePanelView(panelFeatureState.f4230a);
        }
        int i5 = panelFeatureState.f4230a;
        boolean z5 = i5 == 0 || i5 == 108;
        if (z5 && (c7 = this.f4193Y) != null) {
            c7.c();
        }
        if (panelFeatureState.f4238i == null) {
            if (z5) {
                K0();
            }
            androidx.appcompat.view.menu.e eVar = panelFeatureState.f4239j;
            if (eVar == null || panelFeatureState.f4247r) {
                if (eVar == null && (!w0(panelFeatureState) || panelFeatureState.f4239j == null)) {
                    return false;
                }
                if (z5 && this.f4193Y != null) {
                    if (this.f4195Z == null) {
                        this.f4195Z = new f();
                    }
                    this.f4193Y.a(panelFeatureState.f4239j, this.f4195Z);
                }
                panelFeatureState.f4239j.e0();
                if (!s02.onCreatePanelMenu(panelFeatureState.f4230a, panelFeatureState.f4239j)) {
                    panelFeatureState.c(null);
                    if (z5 && (c5 = this.f4193Y) != null) {
                        c5.a(null, this.f4195Z);
                    }
                    return false;
                }
                panelFeatureState.f4247r = false;
            }
            panelFeatureState.f4239j.e0();
            Bundle bundle = panelFeatureState.f4248s;
            if (bundle != null) {
                panelFeatureState.f4239j.Q(bundle);
                panelFeatureState.f4248s = null;
            }
            if (!s02.onPreparePanel(0, panelFeatureState.f4238i, panelFeatureState.f4239j)) {
                if (z5 && (c6 = this.f4193Y) != null) {
                    c6.a(null, this.f4195Z);
                }
                panelFeatureState.f4239j.d0();
                return false;
            }
            boolean z6 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f4245p = z6;
            panelFeatureState.f4239j.setQwertyMode(z6);
            panelFeatureState.f4239j.d0();
        }
        panelFeatureState.f4242m = true;
        panelFeatureState.f4243n = false;
        this.f4216q1 = panelFeatureState;
        return true;
    }

    private void N0(boolean z5) {
        androidx.appcompat.widget.C c5 = this.f4193Y;
        if (c5 == null || !c5.d() || (ViewConfiguration.get(this.f4208k).hasPermanentMenuKey() && !this.f4193Y.e())) {
            PanelFeatureState q02 = q0(0, true);
            q02.f4246q = true;
            Z(q02, false);
            J0(q02, null);
            return;
        }
        Window.Callback s02 = s0();
        if (this.f4193Y.b() && z5) {
            this.f4193Y.f();
            if (this.f4220u1) {
                return;
            }
            s02.onPanelClosed(108, q0(0, true).f4239j);
            return;
        }
        if (s02 == null || this.f4220u1) {
            return;
        }
        if (this.f4180C1 && (this.f4181D1 & 1) != 0) {
            this.f4210l.getDecorView().removeCallbacks(this.f4182E1);
            this.f4182E1.run();
        }
        PanelFeatureState q03 = q0(0, true);
        androidx.appcompat.view.menu.e eVar = q03.f4239j;
        if (eVar == null || q03.f4247r || !s02.onPreparePanel(0, q03.f4238i, eVar)) {
            return;
        }
        s02.onMenuOpened(108, q03.f4239j);
        this.f4193Y.g();
    }

    private boolean O(boolean z5) {
        return P(z5, true);
    }

    private int O0(int i5) {
        if (i5 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i5 != 9) {
            return i5;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean P(boolean z5, boolean z6) {
        if (this.f4220u1) {
            return false;
        }
        int U5 = U();
        int z02 = z0(this.f4208k, U5);
        R.i T5 = Build.VERSION.SDK_INT < 33 ? T(this.f4208k) : null;
        if (!z6 && T5 != null) {
            T5 = p0(this.f4208k.getResources().getConfiguration());
        }
        boolean Z02 = Z0(z02, T5, z5);
        if (U5 == 0) {
            o0(this.f4208k).e();
        } else {
            n nVar = this.f4178A1;
            if (nVar != null) {
                nVar.a();
            }
        }
        if (U5 == 3) {
            n0(this.f4208k).e();
            return Z02;
        }
        n nVar2 = this.f4179B1;
        if (nVar2 != null) {
            nVar2.a();
        }
        return Z02;
    }

    private void R() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f4201e1.findViewById(R.id.content);
        View decorView = this.f4210l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f4208k.obtainStyledAttributes(n.j.f22336y0);
        obtainStyledAttributes.getValue(n.j.f22142K0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(n.j.f22147L0, contentFrameLayout.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(n.j.f22132I0)) {
            obtainStyledAttributes.getValue(n.j.f22132I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(n.j.f22137J0)) {
            obtainStyledAttributes.getValue(n.j.f22137J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(n.j.f22122G0)) {
            obtainStyledAttributes.getValue(n.j.f22122G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(n.j.f22127H0)) {
            obtainStyledAttributes.getValue(n.j.f22127H0, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void S(Window window) {
        if (this.f4210l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof l) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        l lVar = new l(callback);
        this.f4221v = lVar;
        window.setCallback(lVar);
        W u5 = W.u(this.f4208k, null, f4176O1);
        Drawable h5 = u5.h(0);
        if (h5 != null) {
            window.setBackgroundDrawable(h5);
        }
        u5.x();
        this.f4210l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f4188K1 != null) {
            return;
        }
        J(null);
    }

    private boolean S0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f4210l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int U() {
        int i5 = this.f4224w1;
        return i5 != -100 ? i5 : androidx.appcompat.app.f.m();
    }

    private void W0() {
        if (this.f4200d1) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void X() {
        n nVar = this.f4178A1;
        if (nVar != null) {
            nVar.a();
        }
        n nVar2 = this.f4179B1;
        if (nVar2 != null) {
            nVar2.a();
        }
    }

    private AbstractActivityC0442c X0() {
        for (Context context = this.f4208k; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AbstractActivityC0442c) {
                return (AbstractActivityC0442c) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y0(Configuration configuration) {
        Activity activity = (Activity) this.f4206j;
        if (activity instanceof androidx.lifecycle.r) {
            if (((androidx.lifecycle.r) activity).getLifecycle().b().b(AbstractC0515k.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f4219t1 || this.f4220u1) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean Z0(int r11, R.i r12, boolean r13) {
        /*
            r10 = this;
            android.content.Context r1 = r10.f4208k
            r4 = 0
            r5 = 0
            r0 = r10
            r2 = r11
            r3 = r12
            android.content.res.Configuration r11 = r0.a0(r1, r2, r3, r4, r5)
            android.content.Context r12 = r0.f4208k
            int r12 = r10.m0(r12)
            android.content.res.Configuration r1 = r0.f4222v1
            if (r1 != 0) goto L1f
            android.content.Context r1 = r0.f4208k
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
        L1f:
            int r4 = r1.uiMode
            r4 = r4 & 48
            int r5 = r11.uiMode
            r5 = r5 & 48
            R.i r1 = r10.p0(r1)
            r6 = 0
            if (r3 != 0) goto L30
            r7 = r6
            goto L34
        L30:
            R.i r7 = r10.p0(r11)
        L34:
            r8 = 0
            if (r4 == r5) goto L3a
            r4 = 512(0x200, float:7.17E-43)
            goto L3b
        L3a:
            r4 = 0
        L3b:
            if (r7 == 0) goto L45
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L45
            r4 = r4 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r1 = ~r12
            r1 = r1 & r4
            r9 = 1
            if (r1 == 0) goto L8c
            if (r13 == 0) goto L8c
            boolean r13 = r0.f4218s1
            if (r13 == 0) goto L8c
            boolean r13 = androidx.appcompat.app.AppCompatDelegateImpl.f4177P1
            if (r13 != 0) goto L58
            boolean r13 = r0.f4219t1
            if (r13 == 0) goto L8c
        L58:
            java.lang.Object r13 = r0.f4206j
            boolean r1 = r13 instanceof android.app.Activity
            if (r1 == 0) goto L8c
            android.app.Activity r13 = (android.app.Activity) r13
            boolean r13 = r13.isChild()
            if (r13 != 0) goto L8c
            int r13 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r13 < r1) goto L83
            r13 = r4 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L83
            java.lang.Object r13 = r0.f4206j
            android.app.Activity r13 = (android.app.Activity) r13
            android.view.Window r13 = r13.getWindow()
            android.view.View r13 = r13.getDecorView()
            int r11 = r11.getLayoutDirection()
            r13.setLayoutDirection(r11)
        L83:
            java.lang.Object r11 = r0.f4206j
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.AbstractC0471b.u(r11)
            r11 = 1
            goto L8d
        L8c:
            r11 = 0
        L8d:
            if (r11 != 0) goto L9a
            if (r4 == 0) goto L9a
            r11 = r4 & r12
            if (r11 != r4) goto L96
            r8 = 1
        L96:
            r10.b1(r5, r7, r8, r6)
            goto L9b
        L9a:
            r9 = r11
        L9b:
            if (r9 == 0) goto Lb7
            java.lang.Object r11 = r0.f4206j
            boolean r12 = r11 instanceof androidx.appcompat.app.AbstractActivityC0442c
            if (r12 == 0) goto Lb7
            r12 = r4 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto Lac
            androidx.appcompat.app.c r11 = (androidx.appcompat.app.AbstractActivityC0442c) r11
            r11.s0(r2)
        Lac:
            r11 = r4 & 4
            if (r11 == 0) goto Lb7
            java.lang.Object r11 = r0.f4206j
            androidx.appcompat.app.c r11 = (androidx.appcompat.app.AbstractActivityC0442c) r11
            r11.r0(r3)
        Lb7:
            if (r7 == 0) goto Lca
            android.content.Context r11 = r0.f4208k
            android.content.res.Resources r11 = r11.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            R.i r11 = r10.p0(r11)
            r10.Q0(r11)
        Lca:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.Z0(int, R.i, boolean):boolean");
    }

    private Configuration a0(Context context, int i5, R.i iVar, Configuration configuration, boolean z5) {
        int i6 = i5 != 1 ? i5 != 2 ? z5 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i6 | (configuration2.uiMode & (-49));
        if (iVar != null) {
            P0(configuration2, iVar);
        }
        return configuration2;
    }

    private ViewGroup b0() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f4208k.obtainStyledAttributes(n.j.f22336y0);
        if (!obtainStyledAttributes.hasValue(n.j.f22107D0)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(n.j.f22152M0, false)) {
            F(1);
        } else if (obtainStyledAttributes.getBoolean(n.j.f22107D0, false)) {
            F(108);
        }
        if (obtainStyledAttributes.getBoolean(n.j.f22112E0, false)) {
            F(109);
        }
        if (obtainStyledAttributes.getBoolean(n.j.f22117F0, false)) {
            F(10);
        }
        this.f4212m1 = obtainStyledAttributes.getBoolean(n.j.f22341z0, false);
        obtainStyledAttributes.recycle();
        i0();
        this.f4210l.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f4208k);
        if (this.f4213n1) {
            viewGroup = this.f4211l1 ? (ViewGroup) from.inflate(AbstractC2192g.f22067o, (ViewGroup) null) : (ViewGroup) from.inflate(AbstractC2192g.f22066n, (ViewGroup) null);
        } else if (this.f4212m1) {
            viewGroup = (ViewGroup) from.inflate(AbstractC2192g.f22058f, (ViewGroup) null);
            this.f4209k1 = false;
            this.f4207j1 = false;
        } else if (this.f4207j1) {
            TypedValue typedValue = new TypedValue();
            this.f4208k.getTheme().resolveAttribute(AbstractC2186a.f21921d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f4208k, typedValue.resourceId) : this.f4208k).inflate(AbstractC2192g.f22068p, (ViewGroup) null);
            androidx.appcompat.widget.C c5 = (androidx.appcompat.widget.C) viewGroup.findViewById(AbstractC2191f.f22042p);
            this.f4193Y = c5;
            c5.setWindowCallback(s0());
            if (this.f4209k1) {
                this.f4193Y.h(109);
            }
            if (this.f4204h1) {
                this.f4193Y.h(2);
            }
            if (this.f4205i1) {
                this.f4193Y.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f4207j1 + ", windowActionBarOverlay: " + this.f4209k1 + ", android:windowIsFloating: " + this.f4212m1 + ", windowActionModeOverlay: " + this.f4211l1 + ", windowNoTitle: " + this.f4213n1 + " }");
        }
        X.B0(viewGroup, new b());
        if (this.f4193Y == null) {
            this.f4202f1 = (TextView) viewGroup.findViewById(AbstractC2191f.f22023M);
        }
        h0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(AbstractC2191f.f22028b);
        ViewGroup viewGroup2 = (ViewGroup) this.f4210l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f4210l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void b1(int i5, R.i iVar, boolean z5, Configuration configuration) {
        Resources resources = this.f4208k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
        if (iVar != null) {
            P0(configuration2, iVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            B.a(resources);
        }
        int i7 = this.f4226x1;
        if (i7 != 0) {
            this.f4208k.setTheme(i7);
            if (i6 >= 23) {
                this.f4208k.getTheme().applyStyle(this.f4226x1, true);
            }
        }
        if (z5 && (this.f4206j instanceof Activity)) {
            Y0(configuration2);
        }
    }

    private void d1(View view) {
        view.setBackgroundColor((X.M(view) & 8192) != 0 ? androidx.core.content.b.d(this.f4208k, AbstractC2188c.f21946b) : androidx.core.content.b.d(this.f4208k, AbstractC2188c.f21945a));
    }

    private void h0() {
        if (this.f4200d1) {
            return;
        }
        this.f4201e1 = b0();
        CharSequence r02 = r0();
        if (!TextUtils.isEmpty(r02)) {
            androidx.appcompat.widget.C c5 = this.f4193Y;
            if (c5 != null) {
                c5.setWindowTitle(r02);
            } else if (K0() != null) {
                K0().t(r02);
            } else {
                TextView textView = this.f4202f1;
                if (textView != null) {
                    textView.setText(r02);
                }
            }
        }
        R();
        I0(this.f4201e1);
        this.f4200d1 = true;
        PanelFeatureState q02 = q0(0, false);
        if (this.f4220u1) {
            return;
        }
        if (q02 == null || q02.f4239j == null) {
            x0(108);
        }
    }

    private void i0() {
        if (this.f4210l == null) {
            Object obj = this.f4206j;
            if (obj instanceof Activity) {
                S(((Activity) obj).getWindow());
            }
        }
        if (this.f4210l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration k0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f5 = configuration.fontScale;
            float f6 = configuration2.fontScale;
            if (f5 != f6) {
                configuration3.fontScale = f6;
            }
            int i5 = configuration.mcc;
            int i6 = configuration2.mcc;
            if (i5 != i6) {
                configuration3.mcc = i6;
            }
            int i7 = configuration.mnc;
            int i8 = configuration2.mnc;
            if (i7 != i8) {
                configuration3.mnc = i8;
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 24) {
                i.a(configuration, configuration2, configuration3);
            } else if (!V.b.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i10 = configuration.touchscreen;
            int i11 = configuration2.touchscreen;
            if (i10 != i11) {
                configuration3.touchscreen = i11;
            }
            int i12 = configuration.keyboard;
            int i13 = configuration2.keyboard;
            if (i12 != i13) {
                configuration3.keyboard = i13;
            }
            int i14 = configuration.keyboardHidden;
            int i15 = configuration2.keyboardHidden;
            if (i14 != i15) {
                configuration3.keyboardHidden = i15;
            }
            int i16 = configuration.navigation;
            int i17 = configuration2.navigation;
            if (i16 != i17) {
                configuration3.navigation = i17;
            }
            int i18 = configuration.navigationHidden;
            int i19 = configuration2.navigationHidden;
            if (i18 != i19) {
                configuration3.navigationHidden = i19;
            }
            int i20 = configuration.orientation;
            int i21 = configuration2.orientation;
            if (i20 != i21) {
                configuration3.orientation = i21;
            }
            int i22 = configuration.screenLayout & 15;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 15)) {
                configuration3.screenLayout |= i23 & 15;
            }
            int i24 = configuration.screenLayout & 192;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 192)) {
                configuration3.screenLayout |= i25 & 192;
            }
            int i26 = configuration.screenLayout & 48;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 48)) {
                configuration3.screenLayout |= i27 & 48;
            }
            int i28 = configuration.screenLayout & 768;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 768)) {
                configuration3.screenLayout |= i29 & 768;
            }
            if (i9 >= 26) {
                j.a(configuration, configuration2, configuration3);
            }
            int i30 = configuration.uiMode & 15;
            int i31 = configuration2.uiMode;
            if (i30 != (i31 & 15)) {
                configuration3.uiMode |= i31 & 15;
            }
            int i32 = configuration.uiMode & 48;
            int i33 = configuration2.uiMode;
            if (i32 != (i33 & 48)) {
                configuration3.uiMode |= i33 & 48;
            }
            int i34 = configuration.screenWidthDp;
            int i35 = configuration2.screenWidthDp;
            if (i34 != i35) {
                configuration3.screenWidthDp = i35;
            }
            int i36 = configuration.screenHeightDp;
            int i37 = configuration2.screenHeightDp;
            if (i36 != i37) {
                configuration3.screenHeightDp = i37;
            }
            int i38 = configuration.smallestScreenWidthDp;
            int i39 = configuration2.smallestScreenWidthDp;
            if (i38 != i39) {
                configuration3.smallestScreenWidthDp = i39;
            }
            int i40 = configuration.densityDpi;
            int i41 = configuration2.densityDpi;
            if (i40 != i41) {
                configuration3.densityDpi = i41;
            }
        }
        return configuration3;
    }

    private int m0(Context context) {
        if (!this.f4229z1 && (this.f4206j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i5 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f4206j.getClass()), i5 >= 29 ? 269221888 : i5 >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.f4228y1 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e5) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e5);
                this.f4228y1 = 0;
            }
        }
        this.f4229z1 = true;
        return this.f4228y1;
    }

    private n n0(Context context) {
        if (this.f4179B1 == null) {
            this.f4179B1 = new m(context);
        }
        return this.f4179B1;
    }

    private n o0(Context context) {
        if (this.f4178A1 == null) {
            this.f4178A1 = new o(D.a(context));
        }
        return this.f4178A1;
    }

    private void t0() {
        h0();
        if (this.f4207j1 && this.f4225x == null) {
            Object obj = this.f4206j;
            if (obj instanceof Activity) {
                this.f4225x = new E((Activity) this.f4206j, this.f4209k1);
            } else if (obj instanceof Dialog) {
                this.f4225x = new E((Dialog) this.f4206j);
            }
            AbstractC0440a abstractC0440a = this.f4225x;
            if (abstractC0440a != null) {
                abstractC0440a.r(this.f4183F1);
            }
        }
    }

    private boolean u0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f4238i;
        if (view != null) {
            panelFeatureState.f4237h = view;
            return true;
        }
        if (panelFeatureState.f4239j == null) {
            return false;
        }
        if (this.f4190W0 == null) {
            this.f4190W0 = new q();
        }
        View view2 = (View) panelFeatureState.a(this.f4190W0);
        panelFeatureState.f4237h = view2;
        return view2 != null;
    }

    private boolean v0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(l0());
        panelFeatureState.f4236g = new p(panelFeatureState.f4241l);
        panelFeatureState.f4232c = 81;
        return true;
    }

    private boolean w0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.f4208k;
        int i5 = panelFeatureState.f4230a;
        if ((i5 == 0 || i5 == 108) && this.f4193Y != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(AbstractC2186a.f21921d, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(AbstractC2186a.f21922e, typedValue, true);
            } else {
                theme2.resolveAttribute(AbstractC2186a.f21922e, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.S(this);
        panelFeatureState.c(eVar);
        return true;
    }

    private void x0(int i5) {
        this.f4181D1 = (1 << i5) | this.f4181D1;
        if (this.f4180C1) {
            return;
        }
        X.g0(this.f4210l.getDecorView(), this.f4182E1);
        this.f4180C1 = true;
    }

    @Override // androidx.appcompat.app.f
    public void A(Bundle bundle) {
    }

    boolean A0() {
        boolean z5 = this.f4217r1;
        this.f4217r1 = false;
        PanelFeatureState q02 = q0(0, false);
        if (q02 != null && q02.f4244o) {
            if (!z5) {
                Z(q02, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f4192X0;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        AbstractC0440a r5 = r();
        return r5 != null && r5.h();
    }

    @Override // androidx.appcompat.app.f
    public void B() {
        P(true, false);
    }

    boolean B0(int i5, KeyEvent keyEvent) {
        if (i5 == 4) {
            this.f4217r1 = (keyEvent.getFlags() & 128) != 0;
        } else if (i5 == 82) {
            C0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void C() {
        AbstractC0440a r5 = r();
        if (r5 != null) {
            r5.s(false);
        }
    }

    boolean D0(int i5, KeyEvent keyEvent) {
        AbstractC0440a r5 = r();
        if (r5 != null && r5.o(i5, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f4216q1;
        if (panelFeatureState != null && L0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f4216q1;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f4243n = true;
            }
            return true;
        }
        if (this.f4216q1 == null) {
            PanelFeatureState q02 = q0(0, true);
            M0(q02, keyEvent);
            boolean L02 = L0(q02, keyEvent.getKeyCode(), keyEvent, 1);
            q02.f4242m = false;
            if (L02) {
                return true;
            }
        }
        return false;
    }

    boolean E0(int i5, KeyEvent keyEvent) {
        if (i5 != 4) {
            if (i5 == 82) {
                F0(0, keyEvent);
                return true;
            }
        } else if (A0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean F(int i5) {
        int O02 = O0(i5);
        if (this.f4213n1 && O02 == 108) {
            return false;
        }
        if (this.f4207j1 && O02 == 1) {
            this.f4207j1 = false;
        }
        if (O02 == 1) {
            W0();
            this.f4213n1 = true;
            return true;
        }
        if (O02 == 2) {
            W0();
            this.f4204h1 = true;
            return true;
        }
        if (O02 == 5) {
            W0();
            this.f4205i1 = true;
            return true;
        }
        if (O02 == 10) {
            W0();
            this.f4211l1 = true;
            return true;
        }
        if (O02 == 108) {
            W0();
            this.f4207j1 = true;
            return true;
        }
        if (O02 != 109) {
            return this.f4210l.requestFeature(O02);
        }
        W0();
        this.f4209k1 = true;
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void G(int i5) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f4201e1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f4208k).inflate(i5, viewGroup);
        this.f4221v.c(this.f4210l.getCallback());
    }

    void G0(int i5) {
        AbstractC0440a r5;
        if (i5 != 108 || (r5 = r()) == null) {
            return;
        }
        r5.i(true);
    }

    @Override // androidx.appcompat.app.f
    public void H(View view) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f4201e1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f4221v.c(this.f4210l.getCallback());
    }

    void H0(int i5) {
        if (i5 == 108) {
            AbstractC0440a r5 = r();
            if (r5 != null) {
                r5.i(false);
                return;
            }
            return;
        }
        if (i5 == 0) {
            PanelFeatureState q02 = q0(i5, true);
            if (q02.f4244o) {
                Z(q02, false);
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void I(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ViewGroup viewGroup = (ViewGroup) this.f4201e1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f4221v.c(this.f4210l.getCallback());
    }

    void I0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.f
    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f4188K1;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f4189L1) != null) {
            k.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f4189L1 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f4206j;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.f4188K1 = k.a((Activity) this.f4206j);
                a1();
            }
        }
        this.f4188K1 = onBackInvokedDispatcher;
        a1();
    }

    @Override // androidx.appcompat.app.f
    public void K(int i5) {
        this.f4226x1 = i5;
    }

    final AbstractC0440a K0() {
        return this.f4225x;
    }

    @Override // androidx.appcompat.app.f
    public final void L(CharSequence charSequence) {
        this.f4191X = charSequence;
        androidx.appcompat.widget.C c5 = this.f4193Y;
        if (c5 != null) {
            c5.setWindowTitle(charSequence);
            return;
        }
        if (K0() != null) {
            K0().t(charSequence);
            return;
        }
        TextView textView = this.f4202f1;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void P0(Configuration configuration, R.i iVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            i.d(configuration, iVar);
        } else {
            configuration.setLocale(iVar.d(0));
            configuration.setLayoutDirection(iVar.d(0));
        }
    }

    public boolean Q() {
        return O(true);
    }

    void Q0(R.i iVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            i.c(iVar);
        } else {
            Locale.setDefault(iVar.d(0));
        }
    }

    final boolean R0() {
        ViewGroup viewGroup;
        return this.f4200d1 && (viewGroup = this.f4201e1) != null && viewGroup.isLaidOut();
    }

    R.i T(Context context) {
        R.i q5;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33 || (q5 = androidx.appcompat.app.f.q()) == null) {
            return null;
        }
        R.i p02 = p0(context.getApplicationContext().getResources().getConfiguration());
        R.i b5 = i5 >= 24 ? A.b(q5, p02) : q5.f() ? R.i.e() : R.i.c(h.b(q5.d(0)));
        return b5.f() ? p02 : b5;
    }

    boolean T0() {
        if (this.f4188K1 == null) {
            return false;
        }
        PanelFeatureState q02 = q0(0, false);
        return (q02 != null && q02.f4244o) || this.f4192X0 != null;
    }

    public androidx.appcompat.view.b U0(b.a aVar) {
        InterfaceC0443d interfaceC0443d;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f4192X0;
        if (bVar != null) {
            bVar.c();
        }
        g gVar = new g(aVar);
        AbstractC0440a r5 = r();
        if (r5 != null) {
            androidx.appcompat.view.b u5 = r5.u(gVar);
            this.f4192X0 = u5;
            if (u5 != null && (interfaceC0443d = this.f4223w) != null) {
                interfaceC0443d.c(u5);
            }
        }
        if (this.f4192X0 == null) {
            this.f4192X0 = V0(gVar);
        }
        a1();
        return this.f4192X0;
    }

    void V(int i5, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i5 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f4215p1;
                if (i5 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i5];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f4239j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f4244o) && !this.f4220u1) {
            this.f4221v.d(this.f4210l.getCallback(), i5, menu);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.appcompat.view.b V0(androidx.appcompat.view.b.a r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.V0(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    void W(androidx.appcompat.view.menu.e eVar) {
        if (this.f4214o1) {
            return;
        }
        this.f4214o1 = true;
        this.f4193Y.i();
        Window.Callback s02 = s0();
        if (s02 != null && !this.f4220u1) {
            s02.onPanelClosed(108, eVar);
        }
        this.f4214o1 = false;
    }

    void Y(int i5) {
        Z(q0(i5, true), true);
    }

    void Z(PanelFeatureState panelFeatureState, boolean z5) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.C c5;
        if (z5 && panelFeatureState.f4230a == 0 && (c5 = this.f4193Y) != null && c5.b()) {
            W(panelFeatureState.f4239j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f4208k.getSystemService("window");
        if (windowManager != null && panelFeatureState.f4244o && (viewGroup = panelFeatureState.f4236g) != null) {
            windowManager.removeView(viewGroup);
            if (z5) {
                V(panelFeatureState.f4230a, panelFeatureState, null);
            }
        }
        panelFeatureState.f4242m = false;
        panelFeatureState.f4243n = false;
        panelFeatureState.f4244o = false;
        panelFeatureState.f4237h = null;
        panelFeatureState.f4246q = true;
        if (this.f4216q1 == panelFeatureState) {
            this.f4216q1 = null;
        }
        if (panelFeatureState.f4230a == 0) {
            a1();
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        PanelFeatureState j02;
        Window.Callback s02 = s0();
        if (s02 == null || this.f4220u1 || (j02 = j0(eVar.D())) == null) {
            return false;
        }
        return s02.onMenuItemSelected(j02.f4230a, menuItem);
    }

    void a1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean T02 = T0();
            if (T02 && this.f4189L1 == null) {
                this.f4189L1 = k.b(this.f4188K1, this);
            } else {
                if (T02 || (onBackInvokedCallback = this.f4189L1) == null) {
                    return;
                }
                k.c(this.f4188K1, onBackInvokedCallback);
                this.f4189L1 = null;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        N0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View c0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        if (this.f4186I1 == null) {
            TypedArray obtainStyledAttributes = this.f4208k.obtainStyledAttributes(n.j.f22336y0);
            String string = obtainStyledAttributes.getString(n.j.f22102C0);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.f4186I1 = new x();
            } else {
                try {
                    this.f4186I1 = (x) this.f4208k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f4186I1 = new x();
                }
            }
        }
        boolean z6 = f4175N1;
        boolean z7 = false;
        if (z6) {
            if (this.f4187J1 == null) {
                this.f4187J1 = new z();
            }
            if (this.f4187J1.a(attributeSet)) {
                z5 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z7 = S0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z7 = true;
                }
                z5 = z7;
            }
        } else {
            z5 = false;
        }
        return this.f4186I1.r(view, str, context, attributeSet, z5, z6, true, g0.c());
    }

    final int c1(C0398x0 c0398x0, Rect rect) {
        boolean z5;
        boolean z6;
        int k5 = c0398x0 != null ? c0398x0.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f4194Y0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f4194Y0.getLayoutParams();
            if (this.f4194Y0.isShown()) {
                if (this.f4184G1 == null) {
                    this.f4184G1 = new Rect();
                    this.f4185H1 = new Rect();
                }
                Rect rect2 = this.f4184G1;
                Rect rect3 = this.f4185H1;
                if (c0398x0 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c0398x0.i(), c0398x0.k(), c0398x0.j(), c0398x0.h());
                }
                h0.a(this.f4201e1, rect2, rect3);
                int i5 = rect2.top;
                int i6 = rect2.left;
                int i7 = rect2.right;
                C0398x0 I5 = X.I(this.f4201e1);
                int i8 = I5 == null ? 0 : I5.i();
                int j5 = I5 == null ? 0 : I5.j();
                if (marginLayoutParams.topMargin == i5 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z6 = false;
                } else {
                    marginLayoutParams.topMargin = i5;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z6 = true;
                }
                if (i5 <= 0 || this.f4203g1 != null) {
                    View view = this.f4203g1;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i9 = marginLayoutParams2.height;
                        int i10 = marginLayoutParams.topMargin;
                        if (i9 != i10 || marginLayoutParams2.leftMargin != i8 || marginLayoutParams2.rightMargin != j5) {
                            marginLayoutParams2.height = i10;
                            marginLayoutParams2.leftMargin = i8;
                            marginLayoutParams2.rightMargin = j5;
                            this.f4203g1.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f4208k);
                    this.f4203g1 = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i8;
                    layoutParams.rightMargin = j5;
                    this.f4201e1.addView(this.f4203g1, -1, layoutParams);
                }
                View view3 = this.f4203g1;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    d1(this.f4203g1);
                }
                if (!this.f4211l1 && r5) {
                    k5 = 0;
                }
                z5 = r5;
                r5 = z6;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z5 = false;
            } else {
                z5 = false;
                r5 = false;
            }
            if (r5) {
                this.f4194Y0.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f4203g1;
        if (view4 != null) {
            view4.setVisibility(z5 ? 0 : 8);
        }
        return k5;
    }

    void d0() {
        androidx.appcompat.view.menu.e eVar;
        androidx.appcompat.widget.C c5 = this.f4193Y;
        if (c5 != null) {
            c5.i();
        }
        if (this.f4196Z0 != null) {
            this.f4210l.getDecorView().removeCallbacks(this.f4197a1);
            if (this.f4196Z0.isShowing()) {
                try {
                    this.f4196Z0.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f4196Z0 = null;
        }
        g0();
        PanelFeatureState q02 = q0(0, false);
        if (q02 == null || (eVar = q02.f4239j) == null) {
            return;
        }
        eVar.close();
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        h0();
        ((ViewGroup) this.f4201e1.findViewById(R.id.content)).addView(view, layoutParams);
        this.f4221v.c(this.f4210l.getCallback());
    }

    boolean e0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f4206j;
        if (((obj instanceof AbstractC0389t.a) || (obj instanceof w)) && (decorView = this.f4210l.getDecorView()) != null && AbstractC0389t.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f4221v.b(this.f4210l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? B0(keyCode, keyEvent) : E0(keyCode, keyEvent);
    }

    void f0(int i5) {
        PanelFeatureState q02;
        PanelFeatureState q03 = q0(i5, true);
        if (q03.f4239j != null) {
            Bundle bundle = new Bundle();
            q03.f4239j.R(bundle);
            if (bundle.size() > 0) {
                q03.f4248s = bundle;
            }
            q03.f4239j.e0();
            q03.f4239j.clear();
        }
        q03.f4247r = true;
        q03.f4246q = true;
        if ((i5 != 108 && i5 != 0) || this.f4193Y == null || (q02 = q0(0, false)) == null) {
            return;
        }
        q02.f4242m = false;
        M0(q02, null);
    }

    @Override // androidx.appcompat.app.f
    public Context g(Context context) {
        Context context2;
        this.f4218s1 = true;
        int z02 = z0(context, U());
        if (androidx.appcompat.app.f.u(context)) {
            androidx.appcompat.app.f.N(context);
        }
        R.i T5 = T(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(a0(context2, z02, T5, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(a0(context2, z02, T5, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f4177P1) {
            return super.g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration a02 = a0(context2, z02, T5, !configuration2.equals(configuration3) ? k0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, AbstractC2194i.f22089c);
        dVar.a(a02);
        try {
            if (context2.getTheme() != null) {
                h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    void g0() {
        C0363f0 c0363f0 = this.f4198b1;
        if (c0363f0 != null) {
            c0363f0.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public View j(int i5) {
        h0();
        return this.f4210l.findViewById(i5);
    }

    PanelFeatureState j0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f4215p1;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i5 = 0; i5 < length; i5++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i5];
            if (panelFeatureState != null && panelFeatureState.f4239j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public Context l() {
        return this.f4208k;
    }

    final Context l0() {
        AbstractC0440a r5 = r();
        Context k5 = r5 != null ? r5.k() : null;
        return k5 == null ? this.f4208k : k5;
    }

    @Override // androidx.appcompat.app.f
    public int n() {
        return this.f4224w1;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return c0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater p() {
        if (this.f4227y == null) {
            t0();
            AbstractC0440a abstractC0440a = this.f4225x;
            this.f4227y = new androidx.appcompat.view.g(abstractC0440a != null ? abstractC0440a.k() : this.f4208k);
        }
        return this.f4227y;
    }

    R.i p0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? i.b(configuration) : R.i.c(h.b(configuration.locale));
    }

    protected PanelFeatureState q0(int i5, boolean z5) {
        PanelFeatureState[] panelFeatureStateArr = this.f4215p1;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i5) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i5 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f4215p1 = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i5];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i5);
        panelFeatureStateArr[i5] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.f
    public AbstractC0440a r() {
        t0();
        return this.f4225x;
    }

    final CharSequence r0() {
        Object obj = this.f4206j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f4191X;
    }

    @Override // androidx.appcompat.app.f
    public void s() {
        LayoutInflater from = LayoutInflater.from(this.f4208k);
        if (from.getFactory() == null) {
            AbstractC0391u.a(from, this);
        } else {
            if (from.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    final Window.Callback s0() {
        return this.f4210l.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void t() {
        if (K0() == null || r().l()) {
            return;
        }
        x0(0);
    }

    @Override // androidx.appcompat.app.f
    public void v(Configuration configuration) {
        AbstractC0440a r5;
        if (this.f4207j1 && this.f4200d1 && (r5 = r()) != null) {
            r5.m(configuration);
        }
        C0452h.b().g(this.f4208k);
        this.f4222v1 = new Configuration(this.f4208k.getResources().getConfiguration());
        P(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void w(Bundle bundle) {
        String str;
        this.f4218s1 = true;
        O(false);
        i0();
        Object obj = this.f4206j;
        if (obj instanceof Activity) {
            try {
                str = androidx.core.app.o.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                AbstractC0440a K02 = K0();
                if (K02 == null) {
                    this.f4183F1 = true;
                } else {
                    K02.r(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f4222v1 = new Configuration(this.f4208k.getResources().getConfiguration());
        this.f4219t1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // androidx.appcompat.app.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f4206j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.f.D(r3)
        L9:
            boolean r0 = r3.f4180C1
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f4210l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f4182E1
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f4220u1 = r0
            int r0 = r3.f4224w1
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f4206j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            y.i r0 = androidx.appcompat.app.AppCompatDelegateImpl.f4174M1
            java.lang.Object r1 = r3.f4206j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f4224w1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            y.i r0 = androidx.appcompat.app.AppCompatDelegateImpl.f4174M1
            java.lang.Object r1 = r3.f4206j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.a r0 = r3.f4225x
            if (r0 == 0) goto L5b
            r0.n()
        L5b:
            r3.X()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.x():void");
    }

    @Override // androidx.appcompat.app.f
    public void y(Bundle bundle) {
        h0();
    }

    public boolean y0() {
        return this.f4199c1;
    }

    @Override // androidx.appcompat.app.f
    public void z() {
        AbstractC0440a r5 = r();
        if (r5 != null) {
            r5.s(true);
        }
    }

    int z0(Context context, int i5) {
        if (i5 == -100) {
            return -1;
        }
        if (i5 != -1) {
            if (i5 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return o0(context).c();
                }
                return -1;
            }
            if (i5 != 1 && i5 != 2) {
                if (i5 == 3) {
                    return n0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i5;
    }

    AppCompatDelegateImpl(Dialog dialog, InterfaceC0443d interfaceC0443d) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC0443d, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatDelegateImpl(Context context, Window window, InterfaceC0443d interfaceC0443d, Object obj) {
        AbstractActivityC0442c X02;
        this.f4198b1 = null;
        this.f4199c1 = true;
        this.f4224w1 = -100;
        this.f4182E1 = new a();
        this.f4208k = context;
        this.f4223w = interfaceC0443d;
        this.f4206j = obj;
        if (this.f4224w1 == -100 && (obj instanceof Dialog) && (X02 = X0()) != null) {
            this.f4224w1 = X02.n0().n();
        }
        if (this.f4224w1 == -100) {
            y.i iVar = f4174M1;
            Integer num = (Integer) iVar.get(obj.getClass().getName());
            if (num != null) {
                this.f4224w1 = num.intValue();
                iVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            S(window);
        }
        C0452h.h();
    }

    class l extends androidx.appcompat.view.i {

        /* renamed from: b, reason: collision with root package name */
        private boolean f4262b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f4263c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f4264d;

        l(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f4263c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f4263c = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f4262b = true;
                callback.onContentChanged();
            } finally {
                this.f4262b = false;
            }
        }

        public void d(Window.Callback callback, int i5, Menu menu) {
            try {
                this.f4264d = true;
                callback.onPanelClosed(i5, menu);
            } finally {
                this.f4264d = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f4263c ? a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.D0(keyEvent.getKeyCode(), keyEvent);
        }

        final ActionMode e(ActionMode.Callback callback) {
            f.a aVar = new f.a(AppCompatDelegateImpl.this.f4208k, callback);
            androidx.appcompat.view.b U02 = AppCompatDelegateImpl.this.U0(aVar);
            if (U02 != null) {
                return aVar.e(U02);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f4262b) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i5, Menu menu) {
            if (i5 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i5, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i5) {
            return super.onCreatePanelView(i5);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i5, Menu menu) {
            super.onMenuOpened(i5, menu);
            AppCompatDelegateImpl.this.G0(i5);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i5, Menu menu) {
            if (this.f4264d) {
                a().onPanelClosed(i5, menu);
            } else {
                super.onPanelClosed(i5, menu);
                AppCompatDelegateImpl.this.H0(i5);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i5, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i5 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.b0(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i5, view, menu);
            if (eVar != null) {
                eVar.b0(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i5) {
            androidx.appcompat.view.menu.e eVar;
            PanelFeatureState q02 = AppCompatDelegateImpl.this.q0(0, true);
            if (q02 == null || (eVar = q02.f4239j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i5);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i5);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.y0() ? e(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i5) {
            if (AppCompatDelegateImpl.this.y0() && i5 == 0) {
                return e(callback);
            }
            return super.onWindowStartingActionMode(callback, i5);
        }
    }
}
