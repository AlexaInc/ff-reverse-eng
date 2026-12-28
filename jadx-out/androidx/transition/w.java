package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f11431a;

    static class a {
        static android.graphics.Bitmap a(android.graphics.Picture picture) {
            return android.graphics.Bitmap.createBitmap(picture);
        }
    }

    static {
        f11431a = android.os.Build.VERSION.SDK_INT >= 28;
    }

    static android.view.View a(android.view.ViewGroup viewGroup, android.view.View view, android.view.View view2) {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        androidx.transition.A.g(view, matrix);
        androidx.transition.A.h(viewGroup, matrix);
        android.graphics.RectF rectF = new android.graphics.RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int round = java.lang.Math.round(rectF.left);
        int round2 = java.lang.Math.round(rectF.top);
        int round3 = java.lang.Math.round(rectF.right);
        int round4 = java.lang.Math.round(rectF.bottom);
        android.widget.ImageView imageView = new android.widget.ImageView(view.getContext());
        imageView.setScaleType(android.widget.ImageView.ScaleType.CENTER_CROP);
        android.graphics.Bitmap b9 = b(view, matrix, rectF, viewGroup);
        if (b9 != null) {
            imageView.setImageBitmap(b9);
        }
        imageView.measure(android.view.View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
        imageView.layout(round, round2, round3, round4);
        return imageView;
    }

    private static android.graphics.Bitmap b(android.view.View view, android.graphics.Matrix matrix, android.graphics.RectF rectF, android.view.ViewGroup viewGroup) {
        android.view.ViewGroup viewGroup2;
        int i9;
        boolean isAttachedToWindow = view.isAttachedToWindow();
        boolean z9 = viewGroup != null && viewGroup.isAttachedToWindow();
        android.graphics.Bitmap bitmap = null;
        if (isAttachedToWindow) {
            viewGroup2 = null;
            i9 = 0;
        } else {
            if (!z9) {
                return null;
            }
            viewGroup2 = (android.view.ViewGroup) view.getParent();
            i9 = viewGroup2.indexOfChild(view);
            viewGroup.getOverlay().add(view);
        }
        int round = java.lang.Math.round(rectF.width());
        int round2 = java.lang.Math.round(rectF.height());
        if (round > 0 && round2 > 0) {
            float min = java.lang.Math.min(1.0f, 1048576.0f / (round * round2));
            int round3 = java.lang.Math.round(round * min);
            int round4 = java.lang.Math.round(round2 * min);
            matrix.postTranslate(-rectF.left, -rectF.top);
            matrix.postScale(min, min);
            if (f11431a) {
                android.graphics.Picture picture = new android.graphics.Picture();
                android.graphics.Canvas beginRecording = picture.beginRecording(round3, round4);
                beginRecording.concat(matrix);
                view.draw(beginRecording);
                picture.endRecording();
                bitmap = androidx.transition.w.a.a(picture);
            } else {
                bitmap = android.graphics.Bitmap.createBitmap(round3, round4, android.graphics.Bitmap.Config.ARGB_8888);
                android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
                canvas.concat(matrix);
                view.draw(canvas);
            }
        }
        if (!isAttachedToWindow) {
            viewGroup.getOverlay().remove(view);
            viewGroup2.addView(view, i9);
        }
        return bitmap;
    }

    static android.animation.Animator c(android.animation.Animator animator, android.animation.Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }
}
