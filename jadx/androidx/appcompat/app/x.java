package androidx.appcompat.app;

import W.X;
import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0447c;
import androidx.appcompat.widget.C0448d;
import androidx.appcompat.widget.C0449e;
import androidx.appcompat.widget.C0453i;
import androidx.appcompat.widget.C0456l;
import androidx.appcompat.widget.C0458n;
import androidx.appcompat.widget.C0461q;
import androidx.appcompat.widget.C0463t;
import androidx.appcompat.widget.T;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class x {

    /* renamed from: b, reason: collision with root package name */
    private static final Class[] f4360b = {Context.class, AttributeSet.class};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f4361c = {R.attr.onClick};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f4362d = {R.attr.accessibilityHeading};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f4363e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f4364f = {R.attr.screenReaderFocusable};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f4365g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h, reason: collision with root package name */
    private static final y.i f4366h = new y.i();

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f4367a = new Object[2];

    private static class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final View f4368a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4369b;

        /* renamed from: c, reason: collision with root package name */
        private Method f4370c;

        /* renamed from: d, reason: collision with root package name */
        private Context f4371d;

        public a(View view, String str) {
            this.f4368a = view;
            this.f4369b = str;
        }

        private void a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f4369b, View.class)) != null) {
                        this.f4370c = method;
                        this.f4371d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.f4368a.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.f4368a.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f4369b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f4368a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f4370c == null) {
                a(this.f4368a.getContext());
            }
            try {
                this.f4370c.invoke(this.f4371d, view);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e5);
            } catch (InvocationTargetException e6) {
                throw new IllegalStateException("Could not execute method for android:onClick", e6);
            }
        }
    }

    private void a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4362d);
        if (obtainStyledAttributes.hasValue(0)) {
            X.p0(view, obtainStyledAttributes.getBoolean(0, false));
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f4363e);
        if (obtainStyledAttributes2.hasValue(0)) {
            X.r0(view, obtainStyledAttributes2.getString(0));
        }
        obtainStyledAttributes2.recycle();
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f4364f);
        if (obtainStyledAttributes3.hasValue(0)) {
            X.D0(view, obtainStyledAttributes3.getBoolean(0, false));
        }
        obtainStyledAttributes3.recycle();
    }

    private void b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4361c);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    private View s(Context context, String str, String str2) {
        String str3;
        y.i iVar = f4366h;
        Constructor constructor = (Constructor) iVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f4360b);
            iVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f4367a);
    }

    private View t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f4367a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return s(context, str, null);
            }
            int i5 = 0;
            while (true) {
                String[] strArr = f4365g;
                if (i5 >= strArr.length) {
                    return null;
                }
                View s5 = s(context, str, strArr[i5]);
                if (s5 != null) {
                    return s5;
                }
                i5++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f4367a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    private static Context u(Context context, AttributeSet attributeSet, boolean z5, boolean z6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f22140J3, 0, 0);
        int resourceId = z5 ? obtainStyledAttributes.getResourceId(n.j.f22145K3, 0) : 0;
        if (z6 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(n.j.f22150L3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof androidx.appcompat.view.d) && ((androidx.appcompat.view.d) context).c() == resourceId)) ? context : new androidx.appcompat.view.d(context, resourceId);
    }

    private void v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    protected C0447c c(Context context, AttributeSet attributeSet) {
        return new C0447c(context, attributeSet);
    }

    protected AppCompatButton d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    protected C0448d e(Context context, AttributeSet attributeSet) {
        return new C0448d(context, attributeSet);
    }

    protected C0449e f(Context context, AttributeSet attributeSet) {
        return new C0449e(context, attributeSet);
    }

    protected C0453i g(Context context, AttributeSet attributeSet) {
        return new C0453i(context, attributeSet);
    }

    protected C0456l h(Context context, AttributeSet attributeSet) {
        return new C0456l(context, attributeSet);
    }

    protected AppCompatImageView i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    protected C0458n j(Context context, AttributeSet attributeSet) {
        return new C0458n(context, attributeSet);
    }

    protected C0461q k(Context context, AttributeSet attributeSet) {
        return new C0461q(context, attributeSet);
    }

    protected androidx.appcompat.widget.r l(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.r(context, attributeSet);
    }

    protected C0463t m(Context context, AttributeSet attributeSet) {
        return new C0463t(context, attributeSet);
    }

    protected AppCompatSpinner n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    protected AppCompatTextView o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    protected androidx.appcompat.widget.B p(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.B(context, attributeSet);
    }

    protected View q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public final View r(View view, String str, Context context, AttributeSet attributeSet, boolean z5, boolean z6, boolean z7, boolean z8) {
        Context context2;
        View l5;
        context2 = (!z5 || view == null) ? context : view.getContext();
        if (z6 || z7) {
            context2 = u(context2, attributeSet, z6, z7);
        }
        if (z8) {
            context2 = T.b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                l5 = l(context2, attributeSet);
                v(l5, str);
                break;
            case "CheckedTextView":
                l5 = f(context2, attributeSet);
                v(l5, str);
                break;
            case "MultiAutoCompleteTextView":
                l5 = j(context2, attributeSet);
                v(l5, str);
                break;
            case "TextView":
                l5 = o(context2, attributeSet);
                v(l5, str);
                break;
            case "ImageButton":
                l5 = h(context2, attributeSet);
                v(l5, str);
                break;
            case "SeekBar":
                l5 = m(context2, attributeSet);
                v(l5, str);
                break;
            case "Spinner":
                l5 = n(context2, attributeSet);
                v(l5, str);
                break;
            case "RadioButton":
                l5 = k(context2, attributeSet);
                v(l5, str);
                break;
            case "ToggleButton":
                l5 = p(context2, attributeSet);
                v(l5, str);
                break;
            case "ImageView":
                l5 = i(context2, attributeSet);
                v(l5, str);
                break;
            case "AutoCompleteTextView":
                l5 = c(context2, attributeSet);
                v(l5, str);
                break;
            case "CheckBox":
                l5 = e(context2, attributeSet);
                v(l5, str);
                break;
            case "EditText":
                l5 = g(context2, attributeSet);
                v(l5, str);
                break;
            case "Button":
                l5 = d(context2, attributeSet);
                v(l5, str);
                break;
            default:
                l5 = q(context2, str, attributeSet);
                break;
        }
        if (l5 == null && context != context2) {
            l5 = t(context2, str, attributeSet);
        }
        if (l5 != null) {
            b(l5, attributeSet);
            a(context2, l5, attributeSet);
        }
        return l5;
    }
}
