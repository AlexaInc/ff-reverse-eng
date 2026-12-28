package x4;

/* renamed from: x4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3445b {
    public static void a(android.animation.AnimatorSet animatorSet, java.util.List list) {
        int size = list.size();
        long j9 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            android.animation.Animator animator = (android.animation.Animator) list.get(i9);
            j9 = java.lang.Math.max(j9, animator.getStartDelay() + animator.getDuration());
        }
        android.animation.ValueAnimator ofInt = android.animation.ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j9);
        list.add(0, ofInt);
        animatorSet.playTogether(list);
    }
}
