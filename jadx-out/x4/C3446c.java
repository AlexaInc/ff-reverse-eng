package x4;

/* renamed from: x4.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3446c {

    /* renamed from: a, reason: collision with root package name */
    private final y.i f32279a = new y.i();

    /* renamed from: b, reason: collision with root package name */
    private final y.i f32280b = new y.i();

    private static void a(x4.C3446c c3446c, android.animation.Animator animator) {
        if (animator instanceof android.animation.ObjectAnimator) {
            android.animation.ObjectAnimator objectAnimator = (android.animation.ObjectAnimator) animator;
            c3446c.e(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c3446c.f(objectAnimator.getPropertyName(), x4.C3447d.a(objectAnimator));
        } else {
            throw new java.lang.IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    public static x4.C3446c b(android.content.Context context, android.content.res.TypedArray typedArray, int i9) {
        int resourceId;
        if (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0) {
            return null;
        }
        return c(context, resourceId);
    }

    public static x4.C3446c c(android.content.Context context, int i9) {
        try {
            android.animation.Animator loadAnimator = android.animation.AnimatorInflater.loadAnimator(context, i9);
            if (loadAnimator instanceof android.animation.AnimatorSet) {
                return d(((android.animation.AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.add(loadAnimator);
            return d(arrayList);
        } catch (java.lang.Exception e9) {
            android.util.Log.w("MotionSpec", "Can't load animation resource ID #0x" + java.lang.Integer.toHexString(i9), e9);
            return null;
        }
    }

    private static x4.C3446c d(java.util.List list) {
        x4.C3446c c3446c = new x4.C3446c();
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            a(c3446c, (android.animation.Animator) list.get(i9));
        }
        return c3446c;
    }

    public void e(java.lang.String str, android.animation.PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f32280b.put(str, propertyValuesHolderArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x4.C3446c) {
            return this.f32279a.equals(((x4.C3446c) obj).f32279a);
        }
        return false;
    }

    public void f(java.lang.String str, x4.C3447d c3447d) {
        this.f32279a.put(str, c3447d);
    }

    public int hashCode() {
        return this.f32279a.hashCode();
    }

    public java.lang.String toString() {
        return '\n' + getClass().getName() + '{' + java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + " timings: " + this.f32279a + "}\n";
    }
}
