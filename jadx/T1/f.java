package T1;

import S1.F;
import a2.g;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: e, reason: collision with root package name */
    public static final a f2506e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final Map f2507f = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Set f2508a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f2509b;

    /* renamed from: c, reason: collision with root package name */
    private final WeakReference f2510c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f2511d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(String str, String str2) {
            return Intrinsics.a("r2", str) ? new Regex("[^\\d.]").replace(str2, "") : str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0043, code lost:
        
            r8 = new kotlin.text.Regex("[^a-z]+").replace(r8, "");
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r7.equals("r4") == false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
        
            if (r7.equals("r5") == false) goto L30;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void d(java.util.Map r6, java.lang.String r7, java.lang.String r8) {
            /*
                r5 = this;
                int r0 = r7.hashCode()
                r1 = 0
                r2 = 2
                r3 = 0
                switch(r0) {
                    case 3585: goto L51;
                    case 3586: goto L3a;
                    case 3587: goto L31;
                    case 3588: goto Lc;
                    default: goto La;
                }
            La:
                goto L77
            Lc:
                java.lang.String r0 = "r6"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L15
                goto L77
            L15:
                java.lang.String r0 = "-"
                boolean r1 = kotlin.text.StringsKt.P(r8, r0, r3, r2, r1)
                if (r1 == 0) goto L77
                kotlin.text.Regex r1 = new kotlin.text.Regex
                r1.<init>(r0)
                java.util.List r8 = r1.j(r8, r3)
                java.lang.String[] r0 = new java.lang.String[r3]
                java.lang.Object[] r8 = r8.toArray(r0)
                java.lang.String[] r8 = (java.lang.String[]) r8
                r8 = r8[r3]
                goto L77
            L31:
                java.lang.String r0 = "r5"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L43
                goto L77
            L3a:
                java.lang.String r0 = "r4"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L43
                goto L77
            L43:
                kotlin.text.Regex r0 = new kotlin.text.Regex
                java.lang.String r1 = "[^a-z]+"
                r0.<init>(r1)
                java.lang.String r1 = ""
                java.lang.String r8 = r0.replace(r8, r1)
                goto L77
            L51:
                java.lang.String r0 = "r3"
                boolean r0 = r7.equals(r0)
                if (r0 != 0) goto L5a
                goto L77
            L5a:
                java.lang.String r0 = "m"
                boolean r4 = kotlin.text.StringsKt.J(r8, r0, r3, r2, r1)
                if (r4 != 0) goto L76
                java.lang.String r4 = "b"
                boolean r4 = kotlin.text.StringsKt.J(r8, r4, r3, r2, r1)
                if (r4 != 0) goto L76
                java.lang.String r4 = "ge"
                boolean r8 = kotlin.text.StringsKt.J(r8, r4, r3, r2, r1)
                if (r8 == 0) goto L73
                goto L76
            L73:
                java.lang.String r8 = "f"
                goto L77
            L76:
                r8 = r0
            L77:
                r6.put(r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: T1.f.a.d(java.util.Map, java.lang.String, java.lang.String):void");
        }

        public final void e(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int hashCode = activity.hashCode();
            Map map = f.f2507f;
            Integer valueOf = Integer.valueOf(hashCode);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new f(activity, null);
                map.put(valueOf, obj);
            }
            ((f) obj).h();
        }

        private a() {
        }
    }

    public /* synthetic */ f(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    private final void d(final View view) {
        g(new Runnable() { // from class: T1.e
            @Override // java.lang.Runnable
            public final void run() {
                f.e(view, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(View view, f fVar) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        if (view instanceof EditText) {
            fVar.f(view);
        }
    }

    private final void f(View view) {
        Intrinsics.d(view, "null cannot be cast to non-null type android.widget.EditText");
        String lowerCase = StringsKt.M0(((EditText) view).getText().toString()).toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        if (lowerCase.length() == 0 || this.f2508a.contains(lowerCase) || lowerCase.length() > 100) {
            return;
        }
        this.f2508a.add(lowerCase);
        HashMap hashMap = new HashMap();
        List b5 = c.b(view);
        List list = null;
        for (d dVar : d.f2499d.c()) {
            a aVar = f2506e;
            String c5 = aVar.c(dVar.c(), lowerCase);
            if (dVar.d().length() <= 0 || c.f(c5, dVar.d())) {
                if (c.e(b5, dVar.b())) {
                    aVar.d(hashMap, dVar.c(), c5);
                } else {
                    if (list == null) {
                        list = c.a(view);
                    }
                    if (c.e(list, dVar.b())) {
                        aVar.d(hashMap, dVar.c(), c5);
                    }
                }
            }
        }
        F.f2371b.f(hashMap);
    }

    private final void g(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.f2509b.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        View e5;
        if (this.f2511d.getAndSet(true) || (e5 = g.e((Activity) this.f2510c.get())) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = e5.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalFocusChangeListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (view != null) {
            d(view);
        }
        if (view2 != null) {
            d(view2);
        }
    }

    private f(Activity activity) {
        this.f2508a = new LinkedHashSet();
        this.f2509b = new Handler(Looper.getMainLooper());
        this.f2510c = new WeakReference(activity);
        this.f2511d = new AtomicBoolean(false);
    }
}
