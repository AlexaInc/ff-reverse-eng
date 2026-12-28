package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {
    public static com.google.android.play.core.review.b a(android.content.Context context) {
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new com.google.android.play.core.review.e(new com.google.android.play.core.review.j(context));
    }
}
