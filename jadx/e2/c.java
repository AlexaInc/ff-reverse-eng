package e2;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f18425a = new c();

    /* renamed from: b, reason: collision with root package name */
    private static final List f18426b = CollectionsKt.n(new Class[]{Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class});

    private c() {
    }

    public static final List a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        Iterator it = f18426b.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (view.isClickable()) {
                    arrayList.add(view);
                }
                Iterator it2 = W1.f.b(view).iterator();
                while (it2.hasNext()) {
                    arrayList.addAll(a((View) it2.next()));
                }
            } else if (((Class) it.next()).isInstance(view)) {
                break;
            }
        }
        return arrayList;
    }

    public static final JSONObject b(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view2, "clickedView");
        JSONObject jSONObject = new JSONObject();
        if (view == view2) {
            try {
                jSONObject.put("is_interacted", true);
            } catch (JSONException unused) {
            }
        }
        e(view, jSONObject);
        JSONArray jSONArray = new JSONArray();
        Iterator it = W1.f.b(view).iterator();
        while (it.hasNext()) {
            jSONArray.put(b((View) it.next(), view2));
        }
        jSONObject.put("childviews", jSONArray);
        return jSONObject;
    }

    private final List c(View view) {
        ArrayList arrayList = new ArrayList();
        for (View view2 : W1.f.b(view)) {
            String k5 = W1.f.k(view2);
            if (k5.length() > 0) {
                arrayList.add(k5);
            }
            arrayList.addAll(c(view2));
        }
        return arrayList;
    }

    public static final String d(View view) {
        Intrinsics.checkNotNullParameter(view, "hostView");
        String k5 = W1.f.k(view);
        if (k5.length() > 0) {
            return k5;
        }
        String join = TextUtils.join(" ", f18425a.c(view));
        Intrinsics.checkNotNullExpressionValue(join, "join(...)");
        return join;
    }

    public static final void e(View view, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        try {
            String k5 = W1.f.k(view);
            String i5 = W1.f.i(view);
            jSONObject.put("classname", view.getClass().getSimpleName());
            jSONObject.put("classtypebitmask", W1.f.c(view));
            if (k5.length() > 0) {
                jSONObject.put("text", k5);
            }
            if (i5.length() > 0) {
                jSONObject.put("hint", i5);
            }
            if (view instanceof EditText) {
                jSONObject.put("inputtype", ((EditText) view).getInputType());
            }
        } catch (JSONException unused) {
        }
    }
}
