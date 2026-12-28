package W1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final W1.f f5414a = new W1.f();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f5415b = W1.f.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.ref.WeakReference f5416c = new java.lang.ref.WeakReference(null);

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.reflect.Method f5417d;

    private f() {
    }

    public static final android.view.View a(android.view.View view) {
        while (view != null) {
            if (f5414a.q(view)) {
                return view;
            }
            java.lang.Object parent = view.getParent();
            if (!(parent instanceof android.view.View)) {
                return null;
            }
            view = (android.view.View) parent;
        }
        return null;
    }

    public static final java.util.List b(android.view.View view) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                arrayList.add(viewGroup.getChildAt(i9));
            }
        }
        return arrayList;
    }

    public static final int c(android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        int i9 = view instanceof android.widget.ImageView ? 2 : 0;
        if (view.isClickable()) {
            i9 |= 32;
        }
        if (o(view)) {
            i9 |= 512;
        }
        if (!(view instanceof android.widget.TextView)) {
            return ((view instanceof android.widget.Spinner) || (view instanceof android.widget.DatePicker)) ? i9 | 4096 : view instanceof android.widget.RatingBar ? 65536 | i9 : view instanceof android.widget.RadioGroup ? i9 | 16384 : ((view instanceof android.view.ViewGroup) && f5414a.p(view, (android.view.View) f5416c.get())) ? i9 | 64 : i9;
        }
        int i10 = i9 | 1025;
        if (view instanceof android.widget.Button) {
            i10 = i9 | 1029;
            if (view instanceof android.widget.Switch) {
                i10 = i9 | 9221;
            } else if (view instanceof android.widget.CheckBox) {
                i10 = 33797 | i9;
            }
        }
        return view instanceof android.widget.EditText ? i10 | 2048 : i10;
    }

    public static final org.json.JSONObject d(android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        if (kotlin.jvm.internal.Intrinsics.a(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
            f5416c = new java.lang.ref.WeakReference(view);
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            s(view, jSONObject);
            org.json.JSONArray jSONArray = new org.json.JSONArray();
            java.util.List b9 = b(view);
            int size = b9.size();
            for (int i9 = 0; i9 < size; i9++) {
                jSONArray.put(d((android.view.View) b9.get(i9)));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (org.json.JSONException e9) {
            android.util.Log.e(f5415b, "Failed to create JSONObject for view.", e9);
            return jSONObject;
        }
    }

    private final org.json.JSONObject e(android.view.View view) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put("top", view.getTop());
            jSONObject.put("left", view.getLeft());
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("scrollx", view.getScrollX());
            jSONObject.put("scrolly", view.getScrollY());
            jSONObject.put("visibility", view.getVisibility());
            return jSONObject;
        } catch (org.json.JSONException e9) {
            android.util.Log.e(f5415b, "Failed to create JSONObject for dimension.", e9);
            return jSONObject;
        }
    }

    private final java.lang.Class f(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }

    public static final android.view.View.OnClickListener g(android.view.View view) {
        java.lang.reflect.Field declaredField;
        try {
            java.lang.reflect.Field declaredField2 = java.lang.Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            java.lang.Object obj = declaredField2.get(view);
            if (obj != null && (declaredField = java.lang.Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) != null) {
                declaredField.setAccessible(true);
                java.lang.Object obj2 = declaredField.get(obj);
                kotlin.jvm.internal.Intrinsics.d(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
                return (android.view.View.OnClickListener) obj2;
            }
        } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.NoSuchFieldException unused) {
        }
        return null;
    }

    public static final android.view.View.OnTouchListener h(android.view.View view) {
        java.lang.reflect.Field declaredField;
        try {
            java.lang.reflect.Field declaredField2 = java.lang.Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            java.lang.Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = java.lang.Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            java.lang.Object obj2 = declaredField.get(obj);
            kotlin.jvm.internal.Intrinsics.d(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
            return (android.view.View.OnTouchListener) obj2;
        } catch (java.lang.ClassNotFoundException e9) {
            n2.W.j0(f5415b, e9);
            return null;
        } catch (java.lang.IllegalAccessException e10) {
            n2.W.j0(f5415b, e10);
            return null;
        } catch (java.lang.NoSuchFieldException e11) {
            n2.W.j0(f5415b, e11);
            return null;
        }
    }

    public static final java.lang.String i(android.view.View view) {
        java.lang.String obj;
        java.lang.CharSequence hint = view instanceof android.widget.EditText ? ((android.widget.EditText) view).getHint() : view instanceof android.widget.TextView ? ((android.widget.TextView) view).getHint() : null;
        return (hint == null || (obj = hint.toString()) == null) ? "" : obj;
    }

    public static final android.view.ViewGroup j(android.view.View view) {
        if (view == null) {
            return null;
        }
        android.view.ViewParent parent = view.getParent();
        if (parent instanceof android.view.ViewGroup) {
            return (android.view.ViewGroup) parent;
        }
        return null;
    }

    public static final java.lang.String k(android.view.View view) {
        java.lang.CharSequence valueOf;
        java.lang.Object selectedItem;
        java.lang.String obj;
        if (view instanceof android.widget.TextView) {
            valueOf = ((android.widget.TextView) view).getText();
            if (view instanceof android.widget.Switch) {
                valueOf = ((android.widget.Switch) view).isChecked() ? "1" : "0";
            }
        } else if (view instanceof android.widget.Spinner) {
            android.widget.Spinner spinner = (android.widget.Spinner) view;
            if (spinner.getCount() > 0 && (selectedItem = spinner.getSelectedItem()) != null) {
                valueOf = selectedItem.toString();
            }
            valueOf = null;
        } else if (view instanceof android.widget.DatePicker) {
            android.widget.DatePicker datePicker = (android.widget.DatePicker) view;
            int year = datePicker.getYear();
            int month = datePicker.getMonth();
            int dayOfMonth = datePicker.getDayOfMonth();
            G7.G g9 = G7.G.f1234a;
            valueOf = java.lang.String.format("%04d-%02d-%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(year), java.lang.Integer.valueOf(month), java.lang.Integer.valueOf(dayOfMonth)}, 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(valueOf, "format(format, *args)");
        } else if (view instanceof android.widget.TimePicker) {
            android.widget.TimePicker timePicker = (android.widget.TimePicker) view;
            java.lang.Integer currentHour = timePicker.getCurrentHour();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(currentHour, "getCurrentHour(...)");
            int intValue = currentHour.intValue();
            java.lang.Integer currentMinute = timePicker.getCurrentMinute();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(currentMinute, "getCurrentMinute(...)");
            int intValue2 = currentMinute.intValue();
            G7.G g10 = G7.G.f1234a;
            valueOf = java.lang.String.format("%02d:%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(intValue), java.lang.Integer.valueOf(intValue2)}, 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(valueOf, "format(format, *args)");
        } else if (view instanceof android.widget.RadioGroup) {
            android.widget.RadioGroup radioGroup = (android.widget.RadioGroup) view;
            int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
            int childCount = radioGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                android.view.View childAt = radioGroup.getChildAt(i9);
                if (childAt.getId() == checkedRadioButtonId && (childAt instanceof android.widget.RadioButton)) {
                    valueOf = ((android.widget.RadioButton) childAt).getText();
                    break;
                }
            }
            valueOf = null;
        } else {
            if (view instanceof android.widget.RatingBar) {
                valueOf = java.lang.String.valueOf(((android.widget.RatingBar) view).getRating());
            }
            valueOf = null;
        }
        return (valueOf == null || (obj = valueOf.toString()) == null) ? "" : obj;
    }

    private final android.view.View l(float[] fArr, android.view.View view) {
        n();
        java.lang.reflect.Method method = f5417d;
        if (method != null && view != null) {
            try {
                if (method == null) {
                    throw new java.lang.IllegalStateException("Required value was null.");
                }
                java.lang.Object invoke = method.invoke(null, fArr, view);
                kotlin.jvm.internal.Intrinsics.d(invoke, "null cannot be cast to non-null type android.view.View");
                android.view.View view2 = (android.view.View) invoke;
                if (view2.getId() > 0) {
                    java.lang.Object parent = view2.getParent();
                    kotlin.jvm.internal.Intrinsics.d(parent, "null cannot be cast to non-null type android.view.View");
                    return (android.view.View) parent;
                }
            } catch (java.lang.IllegalAccessException e9) {
                n2.W.j0(f5415b, e9);
            } catch (java.lang.reflect.InvocationTargetException e10) {
                n2.W.j0(f5415b, e10);
            }
        }
        return null;
    }

    private final float[] m(android.view.View view) {
        view.getLocationOnScreen(new int[2]);
        return new float[]{r1[0], r1[1]};
    }

    private final void n() {
        if (f5417d != null) {
            return;
        }
        try {
            java.lang.reflect.Method declaredMethod = java.lang.Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, android.view.ViewGroup.class);
            f5417d = declaredMethod;
            if (declaredMethod == null) {
                throw new java.lang.IllegalStateException("Required value was null.");
            }
            declaredMethod.setAccessible(true);
        } catch (java.lang.ClassNotFoundException e9) {
            n2.W.j0(f5415b, e9);
        } catch (java.lang.NoSuchMethodException e10) {
            n2.W.j0(f5415b, e10);
        }
    }

    private static final boolean o(android.view.View view) {
        android.view.ViewParent parent = view.getParent();
        if (parent instanceof android.widget.AdapterView) {
            return true;
        }
        W1.f fVar = f5414a;
        java.lang.Class f9 = fVar.f("android.support.v4.view.NestedScrollingChild");
        if (f9 != null && f9.isInstance(parent)) {
            return true;
        }
        java.lang.Class f10 = fVar.f("androidx.core.view.NestedScrollingChild");
        return f10 != null && f10.isInstance(parent);
    }

    private final boolean q(android.view.View view) {
        return kotlin.jvm.internal.Intrinsics.a(view.getClass().getName(), "com.facebook.react.ReactRootView");
    }

    public static final void r(android.view.View view, android.view.View.OnClickListener onClickListener) {
        java.lang.reflect.Field field;
        java.lang.reflect.Field field2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        java.lang.Object obj = null;
        try {
            try {
                field = java.lang.Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            } catch (java.lang.ClassNotFoundException | java.lang.NoSuchFieldException unused) {
                field = null;
            }
            try {
                field2 = java.lang.Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            } catch (java.lang.ClassNotFoundException | java.lang.NoSuchFieldException unused2) {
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
            } catch (java.lang.IllegalAccessException unused3) {
            }
            if (obj == null) {
                view.setOnClickListener(onClickListener);
            } else {
                field2.set(obj, onClickListener);
            }
        } catch (java.lang.Exception unused4) {
        }
    }

    public static final void s(android.view.View view, org.json.JSONObject json) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        try {
            java.lang.String k9 = k(view);
            java.lang.String i9 = i(view);
            java.lang.Object tag = view.getTag();
            java.lang.CharSequence contentDescription = view.getContentDescription();
            json.put("classname", view.getClass().getCanonicalName());
            json.put("classtypebitmask", c(view));
            json.put("id", view.getId());
            if (W1.d.g(view)) {
                json.put("text", "");
                json.put("is_user_input", true);
            } else {
                json.put("text", n2.W.k(n2.W.I0(k9), ""));
            }
            json.put("hint", n2.W.k(n2.W.I0(i9), ""));
            if (tag != null) {
                json.put("tag", n2.W.k(n2.W.I0(tag.toString()), ""));
            }
            if (contentDescription != null) {
                json.put("description", n2.W.k(n2.W.I0(contentDescription.toString()), ""));
            }
            json.put("dimension", f5414a.e(view));
        } catch (org.json.JSONException e9) {
            n2.W.j0(f5415b, e9);
        }
    }

    public final boolean p(android.view.View view, android.view.View view2) {
        android.view.View l9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
        return kotlin.jvm.internal.Intrinsics.a(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") && (l9 = l(m(view), view2)) != null && l9.getId() == view.getId();
    }
}
