package i;

/* renamed from: i.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2096c {

    /* renamed from: h, reason: collision with root package name */
    private static final i.AbstractC2096c.b f24770h = new i.AbstractC2096c.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f24771a = new java.util.LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f24772b = new java.util.LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f24773c = new java.util.LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f24774d = new java.util.ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final transient java.util.Map f24775e = new java.util.LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Map f24776f = new java.util.LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    private final android.os.Bundle f24777g = new android.os.Bundle();

    /* renamed from: i.c$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final i.InterfaceC2094a f24778a;

        /* renamed from: b, reason: collision with root package name */
        private final j.AbstractC2289a f24779b;

        public a(i.InterfaceC2094a callback, j.AbstractC2289a contract) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contract, "contract");
            this.f24778a = callback;
            this.f24779b = contract;
        }

        public final i.InterfaceC2094a a() {
            return this.f24778a;
        }

        public final j.AbstractC2289a b() {
            return this.f24779b;
        }
    }

    /* renamed from: i.c$b */
    private static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* renamed from: i.c$c, reason: collision with other inner class name */
    private static final class C0327c {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.AbstractC0853k f24780a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.List f24781b;

        public C0327c(androidx.lifecycle.AbstractC0853k lifecycle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.f24780a = lifecycle;
            this.f24781b = new java.util.ArrayList();
        }

        public final void a(androidx.lifecycle.InterfaceC0857o observer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observer, "observer");
            this.f24780a.a(observer);
            this.f24781b.add(observer);
        }

        public final void b() {
            java.util.Iterator it = this.f24781b.iterator();
            while (it.hasNext()) {
                this.f24780a.d((androidx.lifecycle.InterfaceC0857o) it.next());
            }
            this.f24781b.clear();
        }
    }

    /* renamed from: i.c$d */
    static final class d extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final i.AbstractC2096c.d f24782b = new i.AbstractC2096c.d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final java.lang.Integer invoke() {
            return java.lang.Integer.valueOf(kotlin.random.c.f27373a.d(2147418112) + 65536);
        }
    }

    /* renamed from: i.c$e */
    public static final class e extends androidx.activity.result.ActivityResultLauncher {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.String f24784b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ j.AbstractC2289a f24785c;

        e(java.lang.String str, j.AbstractC2289a abstractC2289a) {
            this.f24784b = str;
            this.f24785c = abstractC2289a;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void b(java.lang.Object obj, androidx.core.app.c cVar) {
            java.lang.Object obj2 = i.AbstractC2096c.this.f24772b.get(this.f24784b);
            j.AbstractC2289a abstractC2289a = this.f24785c;
            if (obj2 != null) {
                int intValue = ((java.lang.Number) obj2).intValue();
                i.AbstractC2096c.this.f24774d.add(this.f24784b);
                try {
                    i.AbstractC2096c.this.i(intValue, this.f24785c, obj, cVar);
                    return;
                } catch (java.lang.Exception e9) {
                    i.AbstractC2096c.this.f24774d.remove(this.f24784b);
                    throw e9;
                }
            }
            throw new java.lang.IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC2289a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void c() {
            i.AbstractC2096c.this.p(this.f24784b);
        }
    }

    /* renamed from: i.c$f */
    public static final class f extends androidx.activity.result.ActivityResultLauncher {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.String f24787b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ j.AbstractC2289a f24788c;

        f(java.lang.String str, j.AbstractC2289a abstractC2289a) {
            this.f24787b = str;
            this.f24788c = abstractC2289a;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void b(java.lang.Object obj, androidx.core.app.c cVar) {
            java.lang.Object obj2 = i.AbstractC2096c.this.f24772b.get(this.f24787b);
            j.AbstractC2289a abstractC2289a = this.f24788c;
            if (obj2 != null) {
                int intValue = ((java.lang.Number) obj2).intValue();
                i.AbstractC2096c.this.f24774d.add(this.f24787b);
                try {
                    i.AbstractC2096c.this.i(intValue, this.f24788c, obj, cVar);
                    return;
                } catch (java.lang.Exception e9) {
                    i.AbstractC2096c.this.f24774d.remove(this.f24787b);
                    throw e9;
                }
            }
            throw new java.lang.IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC2289a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void c() {
            i.AbstractC2096c.this.p(this.f24787b);
        }
    }

    private final void d(int i9, java.lang.String str) {
        this.f24771a.put(java.lang.Integer.valueOf(i9), str);
        this.f24772b.put(str, java.lang.Integer.valueOf(i9));
    }

    private final void g(java.lang.String str, int i9, android.content.Intent intent, i.AbstractC2096c.a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f24774d.contains(str)) {
            this.f24776f.remove(str);
            this.f24777g.putParcelable(str, new androidx.activity.result.ActivityResult(i9, intent));
        } else {
            aVar.a().a(aVar.b().c(i9, intent));
            this.f24774d.remove(str);
        }
    }

    private final int h() {
        for (java.lang.Number number : M7.i.g(i.AbstractC2096c.d.f24782b)) {
            if (!this.f24771a.containsKey(java.lang.Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new java.util.NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(i.AbstractC2096c this$0, java.lang.String key, i.InterfaceC2094a callback, j.AbstractC2289a contract, androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "$key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "$callback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contract, "$contract");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (androidx.lifecycle.AbstractC0853k.a.ON_START != event) {
            if (androidx.lifecycle.AbstractC0853k.a.ON_STOP == event) {
                this$0.f24775e.remove(key);
                return;
            } else {
                if (androidx.lifecycle.AbstractC0853k.a.ON_DESTROY == event) {
                    this$0.p(key);
                    return;
                }
                return;
            }
        }
        this$0.f24775e.put(key, new i.AbstractC2096c.a(callback, contract));
        if (this$0.f24776f.containsKey(key)) {
            java.lang.Object obj = this$0.f24776f.get(key);
            this$0.f24776f.remove(key);
            callback.a(obj);
        }
        androidx.activity.result.ActivityResult activityResult = (androidx.activity.result.ActivityResult) R.b.a(this$0.f24777g, key, androidx.activity.result.ActivityResult.class);
        if (activityResult != null) {
            this$0.f24777g.remove(key);
            callback.a(contract.c(activityResult.l(), activityResult.i()));
        }
    }

    private final void o(java.lang.String str) {
        if (((java.lang.Integer) this.f24772b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i9, int i10, android.content.Intent intent) {
        java.lang.String str = (java.lang.String) this.f24771a.get(java.lang.Integer.valueOf(i9));
        if (str == null) {
            return false;
        }
        g(str, i10, intent, (i.AbstractC2096c.a) this.f24775e.get(str));
        return true;
    }

    public final boolean f(int i9, java.lang.Object obj) {
        java.lang.String str = (java.lang.String) this.f24771a.get(java.lang.Integer.valueOf(i9));
        if (str == null) {
            return false;
        }
        i.AbstractC2096c.a aVar = (i.AbstractC2096c.a) this.f24775e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f24777g.remove(str);
            this.f24776f.put(str, obj);
            return true;
        }
        i.InterfaceC2094a a9 = aVar.a();
        kotlin.jvm.internal.Intrinsics.d(a9, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f24774d.remove(str)) {
            return true;
        }
        a9.a(obj);
        return true;
    }

    public abstract void i(int i9, j.AbstractC2289a abstractC2289a, java.lang.Object obj, androidx.core.app.c cVar);

    public final void j(android.os.Bundle bundle) {
        if (bundle == null) {
            return;
        }
        java.util.ArrayList<java.lang.Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        java.util.ArrayList<java.lang.String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        java.util.ArrayList<java.lang.String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f24774d.addAll(stringArrayList2);
        }
        android.os.Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f24777g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            java.lang.String str = stringArrayList.get(i9);
            if (this.f24772b.containsKey(str)) {
                java.lang.Integer num = (java.lang.Integer) this.f24772b.remove(str);
                if (!this.f24777g.containsKey(str)) {
                    kotlin.jvm.internal.a.b(this.f24771a).remove(num);
                }
            }
            java.lang.Integer num2 = integerArrayList.get(i9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(num2, "rcs[i]");
            int intValue = num2.intValue();
            java.lang.String str2 = stringArrayList.get(i9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "keys[i]");
            d(intValue, str2);
        }
    }

    public final void k(android.os.Bundle outState) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new java.util.ArrayList<>(this.f24772b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new java.util.ArrayList<>(this.f24772b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new java.util.ArrayList<>(this.f24774d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new android.os.Bundle(this.f24777g));
    }

    public final androidx.activity.result.ActivityResultLauncher l(final java.lang.String key, androidx.lifecycle.r lifecycleOwner, final j.AbstractC2289a contract, final i.InterfaceC2094a callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contract, "contract");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        androidx.lifecycle.AbstractC0853k lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.b().b(androidx.lifecycle.AbstractC0853k.b.STARTED)) {
            throw new java.lang.IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(key);
        i.AbstractC2096c.C0327c c0327c = (i.AbstractC2096c.C0327c) this.f24773c.get(key);
        if (c0327c == null) {
            c0327c = new i.AbstractC2096c.C0327c(lifecycle);
        }
        c0327c.a(new androidx.lifecycle.InterfaceC0857o() { // from class: i.b
            @Override // androidx.lifecycle.InterfaceC0857o
            public final void d(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar) {
                i.AbstractC2096c.n(i.AbstractC2096c.this, key, callback, contract, rVar, aVar);
            }
        });
        this.f24773c.put(key, c0327c);
        return new i.AbstractC2096c.e(key, contract);
    }

    public final androidx.activity.result.ActivityResultLauncher m(java.lang.String key, j.AbstractC2289a contract, i.InterfaceC2094a callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contract, "contract");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        o(key);
        this.f24775e.put(key, new i.AbstractC2096c.a(callback, contract));
        if (this.f24776f.containsKey(key)) {
            java.lang.Object obj = this.f24776f.get(key);
            this.f24776f.remove(key);
            callback.a(obj);
        }
        androidx.activity.result.ActivityResult activityResult = (androidx.activity.result.ActivityResult) R.b.a(this.f24777g, key, androidx.activity.result.ActivityResult.class);
        if (activityResult != null) {
            this.f24777g.remove(key);
            callback.a(contract.c(activityResult.l(), activityResult.i()));
        }
        return new i.AbstractC2096c.f(key, contract);
    }

    public final void p(java.lang.String key) {
        java.lang.Integer num;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f24774d.contains(key) && (num = (java.lang.Integer) this.f24772b.remove(key)) != null) {
            this.f24771a.remove(num);
        }
        this.f24775e.remove(key);
        if (this.f24776f.containsKey(key)) {
            android.util.Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + this.f24776f.get(key));
            this.f24776f.remove(key);
        }
        if (this.f24777g.containsKey(key)) {
            android.util.Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((androidx.activity.result.ActivityResult) R.b.a(this.f24777g, key, androidx.activity.result.ActivityResult.class)));
            this.f24777g.remove(key);
        }
        i.AbstractC2096c.C0327c c0327c = (i.AbstractC2096c.C0327c) this.f24773c.get(key);
        if (c0327c != null) {
            c0327c.b();
            this.f24773c.remove(key);
        }
    }
}
