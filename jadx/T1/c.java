package T1;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2498a = new c();

    private c() {
    }

    public static final List a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        ViewGroup j5 = W1.f.j(view);
        if (j5 != null) {
            for (View view2 : W1.f.b(j5)) {
                if (view != view2) {
                    arrayList.addAll(f2498a.c(view2));
                }
            }
        }
        return arrayList;
    }

    public static final List b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        arrayList.add(W1.f.i(view));
        Object tag = view.getTag();
        if (tag != null) {
            arrayList.add(tag.toString());
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null) {
            arrayList.add(contentDescription.toString());
        }
        int i5 = 0;
        try {
            if (view.getId() != -1) {
                String resourceName = view.getResources().getResourceName(view.getId());
                Intrinsics.c(resourceName);
                String[] strArr = (String[]) new Regex("/").j(resourceName, 0).toArray(new String[0]);
                if (strArr.length == 2) {
                    arrayList.add(strArr[1]);
                }
            }
        } catch (Resources.NotFoundException unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            String str = (String) obj;
            if (str.length() > 0 && str.length() <= 100) {
                String lowerCase = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                arrayList2.add(lowerCase);
            }
        }
        return arrayList2;
    }

    private final List c(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof EditText) {
            return arrayList;
        }
        if (view instanceof TextView) {
            String obj = ((TextView) view).getText().toString();
            if (obj.length() > 0) {
                if (obj.length() < 100) {
                    String lowerCase = obj.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                }
            }
            return arrayList;
        }
        Iterator it = W1.f.b(view).iterator();
        while (it.hasNext()) {
            arrayList.addAll(c((View) it.next()));
        }
        return arrayList;
    }

    private final boolean d(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.P(str, (String) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean e(List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "indicators");
        Intrinsics.checkNotNullParameter(list2, "keys");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (f2498a.d((String) it.next(), list2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "rule");
        return new Regex(str2).h(str);
    }
}
