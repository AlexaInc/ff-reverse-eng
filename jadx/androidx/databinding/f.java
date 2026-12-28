package androidx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static e f6372a = new DataBinderMapperImpl();

    /* renamed from: b, reason: collision with root package name */
    private static DataBindingComponent f6373b = null;

    static n a(DataBindingComponent dataBindingComponent, View view, int i5) {
        return f6372a.b(dataBindingComponent, view, i5);
    }

    static n b(DataBindingComponent dataBindingComponent, View[] viewArr, int i5) {
        return f6372a.c(dataBindingComponent, viewArr, i5);
    }

    private static n c(DataBindingComponent dataBindingComponent, ViewGroup viewGroup, int i5, int i6) {
        int childCount = viewGroup.getChildCount();
        int i7 = childCount - i5;
        if (i7 == 1) {
            return a(dataBindingComponent, viewGroup.getChildAt(childCount - 1), i6);
        }
        View[] viewArr = new View[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            viewArr[i8] = viewGroup.getChildAt(i8 + i5);
        }
        return b(dataBindingComponent, viewArr, i6);
    }

    public static DataBindingComponent d() {
        return f6373b;
    }

    public static n e(LayoutInflater layoutInflater, int i5, ViewGroup viewGroup, boolean z5, DataBindingComponent dataBindingComponent) {
        boolean z6 = viewGroup != null && z5;
        return z6 ? c(dataBindingComponent, viewGroup, z6 ? viewGroup.getChildCount() : 0, i5) : a(dataBindingComponent, layoutInflater.inflate(i5, viewGroup, z5), i5);
    }
}
