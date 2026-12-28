package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class zag implements android.content.DialogInterface.OnClickListener {
    public static com.google.android.gms.common.internal.zag b(android.app.Activity activity, android.content.Intent intent, int i9) {
        return new com.google.android.gms.common.internal.f(intent, activity, i9);
    }

    public static com.google.android.gms.common.internal.zag c(@androidx.annotation.NonNull androidx.fragment.app.Fragment fragment, android.content.Intent intent, int i9) {
        return new com.google.android.gms.common.internal.g(intent, fragment, i9);
    }

    public static com.google.android.gms.common.internal.zag d(@androidx.annotation.NonNull com.google.android.gms.common.api.internal.LifecycleFragment lifecycleFragment, android.content.Intent intent, int i9) {
        return new com.google.android.gms.common.internal.h(intent, lifecycleFragment, 2);
    }

    protected abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface dialogInterface, int i9) {
        try {
            try {
                a();
            } catch (android.content.ActivityNotFoundException e9) {
                android.util.Log.e("DialogRedirect", true == android.os.Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e9);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
