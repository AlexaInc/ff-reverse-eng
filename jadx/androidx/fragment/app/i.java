package androidx.fragment.app;

import W.J;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import n0.AbstractC2195a;
import n0.AbstractC2196b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class i {
    private static int a(Fragment fragment, boolean z5, boolean z6) {
        return z6 ? z5 ? fragment.J() : fragment.K() : z5 ? fragment.v() : fragment.y();
    }

    static a b(Context context, Fragment fragment, boolean z5, boolean z6) {
        int F5 = fragment.F();
        int a5 = a(fragment, z5, z6);
        fragment.y1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.f6952k1;
        if (viewGroup != null && viewGroup.getTag(AbstractC2196b.f22353c) != null) {
            fragment.f6952k1.setTag(AbstractC2196b.f22353c, null);
        }
        ViewGroup viewGroup2 = fragment.f6952k1;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation r02 = fragment.r0(F5, z5, a5);
        if (r02 != null) {
            return new a(r02);
        }
        Animator s02 = fragment.s0(F5, z5, a5);
        if (s02 != null) {
            return new a(s02);
        }
        if (a5 == 0 && F5 != 0) {
            a5 = d(context, F5, z5);
        }
        if (a5 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(a5));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, a5);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                } catch (Resources.NotFoundException e5) {
                    throw e5;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, a5);
                if (loadAnimator != null) {
                    return new a(loadAnimator);
                }
            } catch (RuntimeException e6) {
                if (equals) {
                    throw e6;
                }
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a5);
                if (loadAnimation2 != null) {
                    return new a(loadAnimation2);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i5) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i5});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i5, boolean z5) {
        if (i5 == 4097) {
            return z5 ? AbstractC2195a.f22349e : AbstractC2195a.f22350f;
        }
        if (i5 == 8194) {
            return z5 ? AbstractC2195a.f22345a : AbstractC2195a.f22346b;
        }
        if (i5 == 8197) {
            return z5 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i5 == 4099) {
            return z5 ? AbstractC2195a.f22347c : AbstractC2195a.f22348d;
        }
        if (i5 != 4100) {
            return -1;
        }
        return z5 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f7180a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f7181b;

        a(Animation animation) {
            this.f7180a = animation;
            this.f7181b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f7180a = null;
            this.f7181b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    static class b extends AnimationSet implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final ViewGroup f7182a;

        /* renamed from: b, reason: collision with root package name */
        private final View f7183b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f7184c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7185d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f7186e;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f7186e = true;
            this.f7182a = viewGroup;
            this.f7183b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j5, Transformation transformation) {
            this.f7186e = true;
            if (this.f7184c) {
                return !this.f7185d;
            }
            if (!super.getTransformation(j5, transformation)) {
                this.f7184c = true;
                J.a(this.f7182a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7184c || !this.f7186e) {
                this.f7182a.endViewTransition(this.f7183b);
                this.f7185d = true;
            } else {
                this.f7186e = false;
                this.f7182a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j5, Transformation transformation, float f5) {
            this.f7186e = true;
            if (this.f7184c) {
                return !this.f7185d;
            }
            if (!super.getTransformation(j5, transformation, f5)) {
                this.f7184c = true;
                J.a(this.f7182a, this);
            }
            return true;
        }
    }
}
