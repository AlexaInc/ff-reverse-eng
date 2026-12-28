package e2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final e2.c f23470a = new e2.c();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.List f23471b = kotlin.collections.CollectionsKt.n(android.widget.Switch.class, android.widget.Spinner.class, android.widget.DatePicker.class, android.widget.TimePicker.class, android.widget.RadioGroup.class, android.widget.RatingBar.class, android.widget.EditText.class, android.widget.AdapterView.class);

    private c() {
    }

    public static final java.util.List a(android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = f23471b.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (view.isClickable()) {
                    arrayList.add(view);
                }
                java.util.Iterator it2 = W1.f.b(view).iterator();
                while (it2.hasNext()) {
                    arrayList.addAll(a((android.view.View) it2.next()));
                }
            } else if (((java.lang.Class) it.next()).isInstance(view)) {
                break;
            }
        }
        return arrayList;
    }

    public static final org.json.JSONObject b(android.view.View view, android.view.View clickedView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clickedView, "clickedView");
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        if (view == clickedView) {
            try {
                jSONObject.put("is_interacted", true);
            } catch (org.json.JSONException unused) {
            }
        }
        e(view, jSONObject);
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        java.util.Iterator it = W1.f.b(view).iterator();
        while (it.hasNext()) {
            jSONArray.put(b((android.view.View) it.next(), clickedView));
        }
        jSONObject.put("childviews", jSONArray);
        return jSONObject;
    }

    private final java.util.List c(android.view.View view) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (android.view.View view2 : W1.f.b(view)) {
            java.lang.String k9 = W1.f.k(view2);
            if (k9.length() > 0) {
                arrayList.add(k9);
            }
            arrayList.addAll(c(view2));
        }
        return arrayList;
    }

    public static final java.lang.String d(android.view.View hostView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
        java.lang.String k9 = W1.f.k(hostView);
        if (k9.length() > 0) {
            return k9;
        }
        java.lang.String join = android.text.TextUtils.join(" ", f23470a.c(hostView));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(join, "join(...)");
        return join;
    }

    public static final void e(android.view.View view, org.json.JSONObject json) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        try {
            java.lang.String k9 = W1.f.k(view);
            java.lang.String i9 = W1.f.i(view);
            json.put("classname", view.getClass().getSimpleName());
            json.put("classtypebitmask", W1.f.c(view));
            if (k9.length() > 0) {
                json.put("text", k9);
            }
            if (i9.length() > 0) {
                json.put("hint", i9);
            }
            if (view instanceof android.widget.EditText) {
                json.put("inputtype", ((android.widget.EditText) view).getInputType());
            }
        } catch (org.json.JSONException unused) {
        }
    }
}
