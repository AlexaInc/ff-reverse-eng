package V1;

import V1.b;
import V1.h;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2200A;
import n2.C2204E;
import n2.C2235w;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {

    /* renamed from: f, reason: collision with root package name */
    public static final a f2952f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final String f2953g = g.class.getCanonicalName();

    /* renamed from: h, reason: collision with root package name */
    private static g f2954h;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f2955a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f2956b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f2957c;

    /* renamed from: d, reason: collision with root package name */
    private HashSet f2958d;

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f2959e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized g a() {
            g gVar;
            try {
                if (g.f2954h == null) {
                    g.f2954h = new g(null);
                }
                gVar = g.f2954h;
                Intrinsics.d(gVar, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            } catch (Throwable th) {
                throw th;
            }
            return gVar;
        }

        public final Bundle b(W1.a aVar, View view, View view2) {
            List<W1.b> c5;
            W1.a aVar2;
            View view3;
            List a5;
            Intrinsics.checkNotNullParameter(view, "rootView");
            Intrinsics.checkNotNullParameter(view2, "hostView");
            Bundle bundle = new Bundle();
            if (aVar != null && (c5 = aVar.c()) != null) {
                for (W1.b bVar : c5) {
                    if (bVar.d() != null && bVar.d().length() > 0) {
                        bundle.putString(bVar.a(), bVar.d());
                    } else if (bVar.b().size() > 0) {
                        if (Intrinsics.a(bVar.c(), "relative")) {
                            c.a aVar3 = c.f2962f;
                            List b5 = bVar.b();
                            String simpleName = view2.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            W1.a aVar4 = aVar;
                            a5 = aVar3.a(aVar4, view2, b5, 0, -1, simpleName);
                            view3 = view;
                            aVar2 = aVar4;
                        } else {
                            c.a aVar5 = c.f2962f;
                            aVar2 = aVar;
                            List b6 = bVar.b();
                            String simpleName2 = view.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                            view3 = view;
                            a5 = aVar5.a(aVar2, view3, b6, 0, -1, simpleName2);
                        }
                        Iterator it = a5.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            b bVar2 = (b) it.next();
                            if (bVar2.a() != null) {
                                String k5 = W1.f.k(bVar2.a());
                                if (k5.length() > 0) {
                                    bundle.putString(bVar.a(), k5);
                                    break;
                                }
                            }
                        }
                        aVar = aVar2;
                        view = view3;
                    }
                }
            }
            return bundle;
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2960a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2961b;

        public b(View view, String str) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(str, "viewMapKey");
            this.f2960a = new WeakReference(view);
            this.f2961b = str;
        }

        public final View a() {
            WeakReference weakReference = this.f2960a;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        public final String b() {
            return this.f2961b;
        }
    }

    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        /* renamed from: f, reason: collision with root package name */
        public static final a f2962f = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f2963a;

        /* renamed from: b, reason: collision with root package name */
        private List f2964b;

        /* renamed from: c, reason: collision with root package name */
        private final Handler f2965c;

        /* renamed from: d, reason: collision with root package name */
        private final HashSet f2966d;

        /* renamed from: e, reason: collision with root package name */
        private final String f2967e;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final List b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt.getVisibility() == 0) {
                        Intrinsics.c(childAt);
                        arrayList.add(childAt);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.a(r10.getClass().getSimpleName(), (java.lang.String) r12.get(r12.size() - 1)) == false) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private final boolean c(android.view.View r10, W1.c r11, int r12) {
                /*
                    Method dump skipped, instructions count: 320
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: V1.g.c.a.c(android.view.View, W1.c, int):boolean");
            }

            public final List a(W1.a aVar, View view, List list, int i5, int i6, String str) {
                W1.a aVar2;
                List list2;
                a aVar3;
                Intrinsics.checkNotNullParameter(list, "path");
                Intrinsics.checkNotNullParameter(str, "mapKey");
                String str2 = str + "." + i6;
                ArrayList arrayList = new ArrayList();
                if (view != null) {
                    if (i5 >= list.size()) {
                        arrayList.add(new b(view, str2));
                        aVar2 = aVar;
                        list2 = list;
                        aVar3 = this;
                    } else {
                        W1.c cVar = (W1.c) list.get(i5);
                        if (Intrinsics.a(cVar.a(), "..")) {
                            ViewParent parent = view.getParent();
                            if (parent instanceof ViewGroup) {
                                List b5 = b((ViewGroup) parent);
                                int size = b5.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    W1.a aVar4 = aVar;
                                    List list3 = list;
                                    arrayList.addAll(a(aVar4, (View) b5.get(i7), list3, i5 + 1, i7, str2));
                                    i7++;
                                    aVar = aVar4;
                                    list = list3;
                                }
                            }
                        } else {
                            aVar2 = aVar;
                            list2 = list;
                            aVar3 = this;
                            if (Intrinsics.a(cVar.a(), ".")) {
                                arrayList.add(new b(view, str2));
                                return arrayList;
                            }
                            if (c(view, cVar, i6)) {
                                if (i5 == list2.size() - 1) {
                                    arrayList.add(new b(view, str2));
                                }
                            }
                        }
                    }
                    if (view instanceof ViewGroup) {
                        List b6 = b((ViewGroup) view);
                        int size2 = b6.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            W1.a aVar5 = aVar2;
                            arrayList.addAll(aVar3.a(aVar5, (View) b6.get(i8), list2, i5 + 1, i8, str2));
                            i8++;
                            aVar3 = this;
                            aVar2 = aVar5;
                        }
                    }
                }
                return arrayList;
            }

            private a() {
            }
        }

        public c(View view, Handler handler, HashSet hashSet, String str) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(hashSet, "listenerSet");
            Intrinsics.checkNotNullParameter(str, "activityName");
            this.f2963a = new WeakReference(view);
            this.f2965c = handler;
            this.f2966d = hashSet;
            this.f2967e = str;
            handler.postDelayed(this, 200L);
        }

        private final void a(b bVar, View view, W1.a aVar) {
            if (aVar == null) {
                return;
            }
            try {
                View a5 = bVar.a();
                if (a5 == null) {
                    return;
                }
                View a6 = W1.f.a(a5);
                if (a6 != null && W1.f.f3270a.p(a5, a6)) {
                    d(bVar, view, aVar);
                    return;
                }
                String name = a5.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.J(name, "com.facebook.react", false, 2, (Object) null)) {
                    return;
                }
                if (!(a5 instanceof AdapterView)) {
                    b(bVar, view, aVar);
                } else if (a5 instanceof ListView) {
                    c(bVar, view, aVar);
                }
            } catch (Exception e5) {
                W.j0(g.f2953g, e5);
            }
        }

        private final void b(b bVar, View view, W1.a aVar) {
            boolean z5;
            View a5 = bVar.a();
            if (a5 == null) {
                return;
            }
            String b5 = bVar.b();
            View.OnClickListener g5 = W1.f.g(a5);
            if (g5 instanceof b.a) {
                Intrinsics.d(g5, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                if (((b.a) g5).a()) {
                    z5 = true;
                    if (!this.f2966d.contains(b5) || z5) {
                    }
                    a5.setOnClickListener(V1.b.b(aVar, view, a5));
                    this.f2966d.add(b5);
                    return;
                }
            }
            z5 = false;
            if (this.f2966d.contains(b5)) {
            }
        }

        private final void c(b bVar, View view, W1.a aVar) {
            boolean z5;
            AdapterView adapterView = (AdapterView) bVar.a();
            if (adapterView == null) {
                return;
            }
            String b5 = bVar.b();
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if (onItemClickListener instanceof b.C0063b) {
                Intrinsics.d(onItemClickListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                if (((b.C0063b) onItemClickListener).a()) {
                    z5 = true;
                    if (!this.f2966d.contains(b5) || z5) {
                    }
                    adapterView.setOnItemClickListener(V1.b.c(aVar, view, adapterView));
                    this.f2966d.add(b5);
                    return;
                }
            }
            z5 = false;
            if (this.f2966d.contains(b5)) {
            }
        }

        private final void d(b bVar, View view, W1.a aVar) {
            boolean z5;
            View a5 = bVar.a();
            if (a5 == null) {
                return;
            }
            String b5 = bVar.b();
            View.OnTouchListener h5 = W1.f.h(a5);
            if (h5 instanceof h.a) {
                Intrinsics.d(h5, "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                if (((h.a) h5).a()) {
                    z5 = true;
                    if (!this.f2966d.contains(b5) || z5) {
                    }
                    a5.setOnTouchListener(h.a(aVar, view, a5));
                    this.f2966d.add(b5);
                    return;
                }
            }
            z5 = false;
            if (this.f2966d.contains(b5)) {
            }
        }

        private final void e(W1.a aVar, View view) {
            if (aVar == null || view == null) {
                return;
            }
            String a5 = aVar.a();
            if (a5 == null || a5.length() == 0 || Intrinsics.a(aVar.a(), this.f2967e)) {
                List d5 = aVar.d();
                if (d5.size() > 25) {
                    return;
                }
                Iterator it = f2962f.a(aVar, view, d5, 0, -1, this.f2967e).iterator();
                while (it.hasNext()) {
                    a((b) it.next(), view, aVar);
                }
            }
        }

        private final void f() {
            List list = this.f2964b;
            if (list == null || this.f2963a.get() == null) {
                return;
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                e((W1.a) list.get(i5), (View) this.f2963a.get());
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            f();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            f();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            C2235w f5 = C2200A.f(com.facebook.e.m());
            if (f5 == null || !f5.b()) {
                return;
            }
            List b5 = W1.a.f3225j.b(f5.e());
            this.f2964b = b5;
            if (b5 == null || (view = (View) this.f2963a.get()) == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                viewTreeObserver.addOnScrollChangedListener(this);
            }
            f();
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void g() {
        for (Activity activity : this.f2956b) {
            if (activity != null) {
                View e5 = a2.g.e(activity);
                String simpleName = activity.getClass().getSimpleName();
                Handler handler = this.f2955a;
                HashSet hashSet = this.f2958d;
                Intrinsics.c(simpleName);
                this.f2957c.add(new c(e5, handler, hashSet, simpleName));
            }
        }
    }

    private final void i() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            g();
        } else {
            this.f2955a.post(new Runnable() { // from class: V1.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.j(g.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        gVar.g();
    }

    public final void e(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C2204E.b()) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new R1.j("Can't add activity to CodelessMatcher on non-UI thread");
        }
        this.f2956b.add(activity);
        this.f2958d.clear();
        HashSet hashSet = (HashSet) this.f2959e.get(Integer.valueOf(activity.hashCode()));
        if (hashSet != null) {
            this.f2958d = hashSet;
        }
        i();
    }

    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f2959e.remove(Integer.valueOf(activity.hashCode()));
    }

    public final void h(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C2204E.b()) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new R1.j("Can't remove activity from CodelessMatcher on non-UI thread");
        }
        this.f2956b.remove(activity);
        this.f2957c.clear();
        HashMap hashMap = this.f2959e;
        Integer valueOf = Integer.valueOf(activity.hashCode());
        Object clone = this.f2958d.clone();
        Intrinsics.d(clone, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }");
        hashMap.put(valueOf, (HashSet) clone);
        this.f2958d.clear();
    }

    private g() {
        this.f2955a = new Handler(Looper.getMainLooper());
        Set newSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(newSetFromMap, "newSetFromMap(...)");
        this.f2956b = newSetFromMap;
        this.f2957c = new LinkedHashSet();
        this.f2958d = new HashSet();
        this.f2959e = new HashMap();
    }
}
