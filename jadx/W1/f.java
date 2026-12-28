package W1;

import G7.G;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.appff.haptic.base.Utils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f3270a = new f();

    /* renamed from: b, reason: collision with root package name */
    private static final String f3271b = f.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static WeakReference f3272c = new WeakReference(null);

    /* renamed from: d, reason: collision with root package name */
    private static Method f3273d;

    private f() {
    }

    public static final View a(View view) {
        while (view != null) {
            if (f3270a.q(view)) {
                return view;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
        return null;
    }

    public static final List b(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                arrayList.add(viewGroup.getChildAt(i5));
            }
        }
        return arrayList;
    }

    public static final int c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i5 = view instanceof ImageView ? 2 : 0;
        if (view.isClickable()) {
            i5 |= 32;
        }
        if (o(view)) {
            i5 |= 512;
        }
        if (!(view instanceof TextView)) {
            return ((view instanceof Spinner) || (view instanceof DatePicker)) ? i5 | Utils.CONTINUOUS_EVENT : view instanceof RatingBar ? 65536 | i5 : view instanceof RadioGroup ? i5 | 16384 : ((view instanceof ViewGroup) && f3270a.p(view, (View) f3272c.get())) ? i5 | 64 : i5;
        }
        int i6 = i5 | 1025;
        if (view instanceof Button) {
            i6 = i5 | 1029;
            if (view instanceof Switch) {
                i6 = i5 | 9221;
            } else if (view instanceof CheckBox) {
                i6 = 33797 | i5;
            }
        }
        return view instanceof EditText ? i6 | 2048 : i6;
    }

    public static final JSONObject d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.a(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
            f3272c = new WeakReference(view);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            s(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            List b5 = b(view);
            int size = b5.size();
            for (int i5 = 0; i5 < size; i5++) {
                jSONArray.put(d((View) b5.get(i5)));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (JSONException e5) {
            Log.e(f3271b, "Failed to create JSONObject for view.", e5);
            return jSONObject;
        }
    }

    private final JSONObject e(View view) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("top", view.getTop());
            jSONObject.put("left", view.getLeft());
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("scrollx", view.getScrollX());
            jSONObject.put("scrolly", view.getScrollY());
            jSONObject.put("visibility", view.getVisibility());
            return jSONObject;
        } catch (JSONException e5) {
            Log.e(f3271b, "Failed to create JSONObject for dimension.", e5);
            return jSONObject;
        }
    }

    private final Class f(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final View.OnClickListener g(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj != null && (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) != null) {
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                Intrinsics.d(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
                return (View.OnClickListener) obj2;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        return null;
    }

    public static final View.OnTouchListener h(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
            return (View.OnTouchListener) obj2;
        } catch (ClassNotFoundException e5) {
            W.j0(f3271b, e5);
            return null;
        } catch (IllegalAccessException e6) {
            W.j0(f3271b, e6);
            return null;
        } catch (NoSuchFieldException e7) {
            W.j0(f3271b, e7);
            return null;
        }
    }

    public static final String i(View view) {
        String obj;
        CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
        return (hint == null || (obj = hint.toString()) == null) ? "" : obj;
    }

    public static final ViewGroup j(View view) {
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static final String k(View view) {
        CharSequence valueOf;
        Object selectedItem;
        String obj;
        if (view instanceof TextView) {
            valueOf = ((TextView) view).getText();
            if (view instanceof Switch) {
                valueOf = ((Switch) view).isChecked() ? "1" : "0";
            }
        } else if (view instanceof Spinner) {
            Spinner spinner = (Spinner) view;
            if (spinner.getCount() > 0 && (selectedItem = spinner.getSelectedItem()) != null) {
                valueOf = selectedItem.toString();
            }
            valueOf = null;
        } else if (view instanceof DatePicker) {
            DatePicker datePicker = (DatePicker) view;
            int year = datePicker.getYear();
            int month = datePicker.getMonth();
            int dayOfMonth = datePicker.getDayOfMonth();
            G g5 = G.a;
            valueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(dayOfMonth)}, 3));
            Intrinsics.checkNotNullExpressionValue(valueOf, "format(format, *args)");
        } else if (view instanceof TimePicker) {
            TimePicker timePicker = (TimePicker) view;
            Integer currentHour = timePicker.getCurrentHour();
            Intrinsics.checkNotNullExpressionValue(currentHour, "getCurrentHour(...)");
            int intValue = currentHour.intValue();
            Integer currentMinute = timePicker.getCurrentMinute();
            Intrinsics.checkNotNullExpressionValue(currentMinute, "getCurrentMinute(...)");
            int intValue2 = currentMinute.intValue();
            G g6 = G.a;
            valueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(intValue2)}, 2));
            Intrinsics.checkNotNullExpressionValue(valueOf, "format(format, *args)");
        } else if (view instanceof RadioGroup) {
            RadioGroup radioGroup = (RadioGroup) view;
            int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
            int childCount = radioGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = radioGroup.getChildAt(i5);
                if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                    valueOf = ((RadioButton) childAt).getText();
                    break;
                }
            }
            valueOf = null;
        } else {
            if (view instanceof RatingBar) {
                valueOf = String.valueOf(((RatingBar) view).getRating());
            }
            valueOf = null;
        }
        return (valueOf == null || (obj = valueOf.toString()) == null) ? "" : obj;
    }

    private final View l(float[] fArr, View view) {
        n();
        Method method = f3273d;
        if (method != null && view != null) {
            try {
                if (method == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Object invoke = method.invoke(null, fArr, view);
                Intrinsics.d(invoke, "null cannot be cast to non-null type android.view.View");
                View view2 = (View) invoke;
                if (view2.getId() > 0) {
                    Object parent = view2.getParent();
                    Intrinsics.d(parent, "null cannot be cast to non-null type android.view.View");
                    return (View) parent;
                }
            } catch (IllegalAccessException e5) {
                W.j0(f3271b, e5);
            } catch (InvocationTargetException e6) {
                W.j0(f3271b, e6);
            }
        }
        return null;
    }

    private final float[] m(View view) {
        view.getLocationOnScreen(new int[2]);
        return new float[]{r1[0], r1[1]};
    }

    private final void n() {
        if (f3273d != null) {
            return;
        }
        try {
            Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
            f3273d = declaredMethod;
            if (declaredMethod == null) {
                throw new IllegalStateException("Required value was null.");
            }
            declaredMethod.setAccessible(true);
        } catch (ClassNotFoundException e5) {
            W.j0(f3271b, e5);
        } catch (NoSuchMethodException e6) {
            W.j0(f3271b, e6);
        }
    }

    private static final boolean o(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof AdapterView) {
            return true;
        }
        f fVar = f3270a;
        Class f5 = fVar.f("android.support.v4.view.NestedScrollingChild");
        if (f5 != null && f5.isInstance(parent)) {
            return true;
        }
        Class f6 = fVar.f("androidx.core.view.NestedScrollingChild");
        return f6 != null && f6.isInstance(parent);
    }

    private final boolean q(View view) {
        return Intrinsics.a(view.getClass().getName(), "com.facebook.react.ReactRootView");
    }

    public static final void r(View view, View.OnClickListener onClickListener) {
        Field field;
        Field field2;
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = null;
        try {
            try {
                field = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            } catch (ClassNotFoundException | NoSuchFieldException unused) {
                field = null;
            }
            try {
                field2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                field2 = null;
                if (field != null) {
                }
                view.setOnClickListener(onClickListener);
                return;
            }
            if (field != null || field2 == null) {
                view.setOnClickListener(onClickListener);
                return;
            }
            field.setAccessible(true);
            field2.setAccessible(true);
            try {
                field.setAccessible(true);
                obj = field.get(view);
            } catch (IllegalAccessException unused3) {
            }
            if (obj == null) {
                view.setOnClickListener(onClickListener);
            } else {
                field2.set(obj, onClickListener);
            }
        } catch (Exception unused4) {
        }
    }

    public static final void s(View view, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        try {
            String k5 = k(view);
            String i5 = i(view);
            Object tag = view.getTag();
            CharSequence contentDescription = view.getContentDescription();
            jSONObject.put("classname", view.getClass().getCanonicalName());
            jSONObject.put("classtypebitmask", c(view));
            jSONObject.put("id", view.getId());
            if (d.g(view)) {
                jSONObject.put("text", "");
                jSONObject.put("is_user_input", true);
            } else {
                jSONObject.put("text", W.k(W.I0(k5), ""));
            }
            jSONObject.put("hint", W.k(W.I0(i5), ""));
            if (tag != null) {
                jSONObject.put("tag", W.k(W.I0(tag.toString()), ""));
            }
            if (contentDescription != null) {
                jSONObject.put("description", W.k(W.I0(contentDescription.toString()), ""));
            }
            jSONObject.put("dimension", f3270a.e(view));
        } catch (JSONException e5) {
            W.j0(f3271b, e5);
        }
    }

    public final boolean p(View view, View view2) {
        View l5;
        Intrinsics.checkNotNullParameter(view, "view");
        return Intrinsics.a(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") && (l5 = l(m(view), view2)) != null && l5.getId() == view.getId();
    }
}
