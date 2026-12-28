package x4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import y.i;

/* renamed from: x4.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2502c {

    /* renamed from: a, reason: collision with root package name */
    private final i f24014a = new i();

    /* renamed from: b, reason: collision with root package name */
    private final i f24015b = new i();

    private static void a(C2502c c2502c, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c2502c.e(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c2502c.f(objectAnimator.getPropertyName(), C2503d.a(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    public static C2502c b(Context context, TypedArray typedArray, int i5) {
        int resourceId;
        if (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0) {
            return null;
        }
        return c(context, resourceId);
    }

    public static C2502c c(Context context, int i5) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i5);
            if (loadAnimator instanceof AnimatorSet) {
                return d(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return d(arrayList);
        } catch (Exception e5) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i5), e5);
            return null;
        }
    }

    private static C2502c d(List list) {
        C2502c c2502c = new C2502c();
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            a(c2502c, (Animator) list.get(i5));
        }
        return c2502c;
    }

    public void e(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f24015b.put(str, propertyValuesHolderArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2502c) {
            return this.f24014a.equals(((C2502c) obj).f24014a);
        }
        return false;
    }

    public void f(String str, C2503d c2503d) {
        this.f24014a.put(str, c2503d);
    }

    public int hashCode() {
        return this.f24014a.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f24014a + "}\n";
    }
}
