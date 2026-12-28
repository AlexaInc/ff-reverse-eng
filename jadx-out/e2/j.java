package e2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j implements android.view.View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public static final e2.j.a f23488e = new e2.j.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.Set f23489f = new java.util.HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final android.view.View.OnClickListener f23490a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.ref.WeakReference f23491b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.ref.WeakReference f23492c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f23493d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(java.lang.String str, java.lang.String str2, float[] fArr) {
            if (e2.e.f(str)) {
                new S1.F(com.facebook.e.l()).e(str, str2);
            } else if (e2.e.e(str)) {
                h(str, str2, fArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(java.lang.String str, final java.lang.String str2) {
            final java.lang.String d9 = e2.b.d(str);
            if (d9 == null) {
                return false;
            }
            if (kotlin.jvm.internal.Intrinsics.a(d9, "other")) {
                return true;
            }
            n2.W.E0(new java.lang.Runnable() { // from class: e2.i
                @Override // java.lang.Runnable
                public final void run() {
                    e2.j.a.g(d9, str2);
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(java.lang.String queriedEvent, java.lang.String buttonText) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queriedEvent, "$queriedEvent");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            e2.j.f23488e.e(queriedEvent, buttonText, new float[0]);
        }

        private final void h(java.lang.String str, java.lang.String str2, float[] fArr) {
            android.os.Bundle bundle = new android.os.Bundle();
            try {
                bundle.putString("event_name", str);
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                for (float f9 : fArr) {
                    sb.append(f9);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                com.facebook.GraphRequest.c cVar = com.facebook.GraphRequest.f14128n;
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format(java.util.Locale.US, "%s/suggested_events", java.util.Arrays.copyOf(new java.lang.Object[]{com.facebook.e.m()}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                com.facebook.GraphRequest A9 = cVar.A(null, format, null, null);
                A9.H(bundle);
                A9.k();
            } catch (org.json.JSONException unused) {
            }
        }

        public final void d(android.view.View hostView, android.view.View rootView, java.lang.String activityName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityName, "activityName");
            int hashCode = hostView.hashCode();
            if (e2.j.f23489f.contains(java.lang.Integer.valueOf(hashCode))) {
                return;
            }
            W1.f.r(hostView, new e2.j(hostView, rootView, activityName, null));
            e2.j.f23489f.add(java.lang.Integer.valueOf(hashCode));
        }

        private a() {
        }
    }

    public /* synthetic */ j(android.view.View view, android.view.View view2, java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, str);
    }

    private final void c(final java.lang.String str, final java.lang.String str2, final org.json.JSONObject jSONObject) {
        n2.W.E0(new java.lang.Runnable() { // from class: e2.h
            @Override // java.lang.Runnable
            public final void run() {
                e2.j.d(jSONObject, str2, this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(org.json.JSONObject viewData, java.lang.String buttonText, e2.j this$0, java.lang.String pathID) {
        java.lang.String[] q9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(viewData, "$viewData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pathID, "$pathID");
        try {
            java.lang.String lowerCase = n2.W.u(com.facebook.e.l()).toLowerCase();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            float[] a9 = e2.C1924a.a(viewData, lowerCase);
            java.lang.String c9 = e2.C1924a.c(buttonText, this$0.f23493d, lowerCase);
            if (a9 != null && (q9 = b2.f.q(b2.f.a.f11915b, new float[][]{a9}, new java.lang.String[]{c9})) != null) {
                java.lang.String str = q9[0];
                e2.b.a(pathID, str);
                if (kotlin.jvm.internal.Intrinsics.a(str, "other")) {
                    return;
                }
                f23488e.e(str, buttonText, a9);
            }
        } catch (java.lang.Exception unused) {
        }
    }

    private final void e() {
        android.view.View view = (android.view.View) this.f23491b.get();
        android.view.View view2 = (android.view.View) this.f23492c.get();
        if (view == null || view2 == null) {
            return;
        }
        try {
            java.lang.String d9 = e2.c.d(view2);
            java.lang.String b9 = e2.b.b(view2, d9);
            if (b9 != null && !f23488e.f(b9, d9)) {
                org.json.JSONObject jSONObject = new org.json.JSONObject();
                jSONObject.put("view", e2.c.b(view, view2));
                jSONObject.put("screenname", this.f23493d);
                c(b9, d9, jSONObject);
            }
        } catch (java.lang.Exception unused) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        android.view.View.OnClickListener onClickListener = this.f23490a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        e();
    }

    private j(android.view.View view, android.view.View view2, java.lang.String str) {
        this.f23490a = W1.f.g(view);
        this.f23491b = new java.lang.ref.WeakReference(view2);
        this.f23492c = new java.lang.ref.WeakReference(view);
        java.lang.String lowerCase = str.toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        this.f23493d = kotlin.text.StringsKt.F(lowerCase, "activity", "", false, 4, null);
    }
}
