package com.google.android.gms.common;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.core.app.q;
import androidx.fragment.app.AbstractActivityC0504h;
import androidx.fragment.app.Fragment;
import com.dts.freefireth.AbstractC0779q;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabu;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.internal.zag;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Arrays;
import u3.AbstractC2416a;
import u3.AbstractC2417b;
import x3.C2464K;
import x3.C2479f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GoogleApiAvailability extends GoogleApiAvailabilityLight {

    @NonNull
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    private String zac;
    private static final Object zaa = new Object();
    private static final GoogleApiAvailability zab = new GoogleApiAvailability();
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;

    @NonNull
    public static GoogleApiAvailability getInstance() {
        return zab;
    }

    @NonNull
    public static final Task zai(@NonNull HasApiKey hasApiKey, @NonNull HasApiKey... hasApiKeyArr) {
        AbstractC2546k.m(hasApiKey, "Requested API must not be null.");
        for (HasApiKey hasApiKey2 : hasApiKeyArr) {
            AbstractC2546k.m(hasApiKey2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(hasApiKeyArr.length + 1);
        arrayList.add(hasApiKey);
        arrayList.addAll(Arrays.asList(hasApiKeyArr));
        return C2479f.u().x(arrayList);
    }

    @NonNull
    public Task<Void> checkApiAvailability(@NonNull GoogleApi googleApi, @NonNull GoogleApi... googleApiArr) {
        return zai(googleApi, googleApiArr).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.gms.common.r
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task a(Object obj) {
                int i5 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
                return AbstractC1429c.f(null);
            }
        });
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int getClientVersion(@NonNull Context context) {
        return super.getClientVersion(context);
    }

    public Dialog getErrorDialog(@NonNull Activity activity, int i5, int i6) {
        return getErrorDialog(activity, i5, i6, (DialogInterface.OnCancelListener) null);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public Intent getErrorResolutionIntent(Context context, int i5, String str) {
        return super.getErrorResolutionIntent(context, i5, str);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context context, int i5, int i6) {
        return super.getErrorResolutionPendingIntent(context, i5, i6);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    @NonNull
    public final String getErrorString(int i5) {
        return super.getErrorString(i5);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int isGooglePlayServicesAvailable(@NonNull Context context) {
        return super.isGooglePlayServicesAvailable(context);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final boolean isUserResolvableError(int i5) {
        return super.isUserResolvableError(i5);
    }

    @NonNull
    public Task<Void> makeGooglePlayServicesAvailable(@NonNull Activity activity) {
        int i5 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
        AbstractC2546k.e("makeGooglePlayServicesAvailable must be called from the main thread");
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(activity, i5);
        if (isGooglePlayServicesAvailable == 0) {
            return AbstractC1429c.f(null);
        }
        C2464K t5 = C2464K.t(activity);
        t5.s(new ConnectionResult(isGooglePlayServicesAvailable, null), 0);
        return t5.u();
    }

    @TargetApi(26)
    public void setDefaultNotificationChannelId(@NonNull Context context, @NonNull String str) {
        NotificationChannel notificationChannel;
        if (com.google.android.gms.common.util.o.g()) {
            notificationChannel = ((NotificationManager) AbstractC2546k.l(context.getSystemService("notification"))).getNotificationChannel(str);
            AbstractC2546k.l(notificationChannel);
        }
        synchronized (zaa) {
            this.zac = str;
        }
    }

    public boolean showErrorDialogFragment(@NonNull Activity activity, int i5, int i6) {
        return showErrorDialogFragment(activity, i5, i6, (DialogInterface.OnCancelListener) null);
    }

    public void showErrorNotification(@NonNull Context context, int i5) {
        zae(context, i5, null, getErrorResolutionPendingIntent(context, i5, 0, "n"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    final Dialog zaa(@NonNull Context context, int i5, zag zagVar, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i5 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(z3.t.c(context, i5));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String b5 = z3.t.b(context, i5);
        if (b5 != null) {
            if (zagVar == null) {
                zagVar = onClickListener;
            }
            builder.setPositiveButton(b5, zagVar);
        }
        String f5 = z3.t.f(context, i5);
        if (f5 != null) {
            builder.setTitle(f5);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i5)), new IllegalArgumentException());
        return builder.create();
    }

    @NonNull
    public final Dialog zab(@NonNull Activity activity, @NonNull DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(z3.t.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        zad(activity, create, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return create;
    }

    public final zabv zac(Context context, zabu zabuVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabv zabvVar = new zabv(zabuVar);
        androidx.core.content.b.n(context, zabvVar, intentFilter, 2);
        zabvVar.a(context);
        if (isUninstalledAppPossiblyUpdating(context, "com.google.android.gms")) {
            return zabvVar;
        }
        zabuVar.a();
        zabvVar.b();
        return null;
    }

    final void zad(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC0504h) {
                C0825o.Y1(dialog, onCancelListener).X1(((AbstractActivityC0504h) activity).g0(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC0807b.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    final void zae(Context context, int i5, String str, PendingIntent pendingIntent) {
        int i6;
        String str2;
        NotificationChannel notificationChannel;
        CharSequence name;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i5), null), new IllegalArgumentException());
        if (i5 == 18) {
            zaf(context);
            return;
        }
        if (pendingIntent == null) {
            if (i5 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String e5 = z3.t.e(context, i5);
        String d5 = z3.t.d(context, i5);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC2546k.l(context.getSystemService("notification"));
        q.e w5 = new q.e(context).p(true).e(true).j(e5).w(new q.c().h(d5));
        boolean c5 = com.google.android.gms.common.util.i.c(context);
        int i7 = R.drawable.stat_sys_warning;
        if (c5) {
            AbstractC2546k.p(com.google.android.gms.common.util.o.d());
            int i8 = context.getApplicationInfo().icon;
            if (i8 != 0) {
                i7 = i8;
            }
            w5.t(i7).r(2);
            if (com.google.android.gms.common.util.i.d(context)) {
                w5.a(AbstractC2416a.f23133a, resources.getString(AbstractC2417b.f23148o), pendingIntent);
            } else {
                w5.h(pendingIntent);
            }
        } else {
            w5.t(R.drawable.stat_sys_warning).x(resources.getString(AbstractC2417b.f23141h)).A(System.currentTimeMillis()).h(pendingIntent).i(d5);
        }
        if (com.google.android.gms.common.util.o.g()) {
            AbstractC2546k.p(com.google.android.gms.common.util.o.g());
            synchronized (zaa) {
                str2 = this.zac;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(AbstractC2417b.f23140g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC0779q.a("com.google.android.gms.availability", string, 4));
                } else {
                    name = notificationChannel.getName();
                    if (!string.contentEquals(name)) {
                        notificationChannel.setName(string);
                        notificationManager.createNotificationChannel(notificationChannel);
                    }
                }
            }
            w5.f(str2);
        }
        Notification b5 = w5.b();
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            AbstractC0820j.f12945b.set(false);
            i6 = 10436;
        } else {
            i6 = 39789;
        }
        notificationManager.notify(i6, b5);
    }

    final void zaf(Context context) {
        new t(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean zag(@NonNull Activity activity, @NonNull LifecycleFragment lifecycleFragment, int i5, int i6, DialogInterface.OnCancelListener onCancelListener) {
        Dialog zaa2 = zaa(activity, i5, zag.d(lifecycleFragment, getErrorResolutionIntent(activity, i5, "d"), 2), onCancelListener, null);
        if (zaa2 == null) {
            return false;
        }
        zad(activity, zaa2, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean zah(@NonNull Context context, @NonNull ConnectionResult connectionResult, int i5) {
        PendingIntent errorResolutionPendingIntent;
        if (I3.b.a(context) || (errorResolutionPendingIntent = getErrorResolutionPendingIntent(context, connectionResult)) == null) {
            return false;
        }
        zae(context, connectionResult.J2(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, errorResolutionPendingIntent, i5, true), d4.f.f18375a | 134217728));
        return true;
    }

    public Dialog getErrorDialog(@NonNull Activity activity, int i5, int i6, DialogInterface.OnCancelListener onCancelListener) {
        return zaa(activity, i5, zag.b(activity, getErrorResolutionIntent(activity, i5, "d"), i6), onCancelListener, null);
    }

    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context context, @NonNull ConnectionResult connectionResult) {
        return connectionResult.M2() ? connectionResult.L2() : getErrorResolutionPendingIntent(context, connectionResult.J2(), 0);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int isGooglePlayServicesAvailable(@NonNull Context context, int i5) {
        return super.isGooglePlayServicesAvailable(context, i5);
    }

    public boolean showErrorDialogFragment(@NonNull Activity activity, int i5, int i6, DialogInterface.OnCancelListener onCancelListener) {
        Dialog errorDialog = getErrorDialog(activity, i5, i6, onCancelListener);
        if (errorDialog == null) {
            return false;
        }
        zad(activity, errorDialog, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    @NonNull
    public Task<Void> checkApiAvailability(@NonNull HasApiKey hasApiKey, @NonNull HasApiKey... hasApiKeyArr) {
        return zai(hasApiKey, hasApiKeyArr).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.gms.common.q
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task a(Object obj) {
                int i5 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
                return AbstractC1429c.f(null);
            }
        });
    }

    public void showErrorNotification(@NonNull Context context, @NonNull ConnectionResult connectionResult) {
        zae(context, connectionResult.J2(), null, getErrorResolutionPendingIntent(context, connectionResult));
    }

    public Dialog getErrorDialog(@NonNull Fragment fragment, int i5, int i6) {
        return getErrorDialog(fragment, i5, i6, (DialogInterface.OnCancelListener) null);
    }

    public boolean showErrorDialogFragment(@NonNull Activity activity, int i5, @NonNull ActivityResultLauncher activityResultLauncher, DialogInterface.OnCancelListener onCancelListener) {
        Dialog zaa2 = zaa(activity, i5, null, onCancelListener, new s(this, activity, i5, activityResultLauncher));
        if (zaa2 == null) {
            return false;
        }
        zad(activity, zaa2, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public Dialog getErrorDialog(@NonNull Fragment fragment, int i5, int i6, DialogInterface.OnCancelListener onCancelListener) {
        return zaa(fragment.t1(), i5, zag.c(fragment, getErrorResolutionIntent(fragment.t1(), i5, "d"), i6), onCancelListener, null);
    }
}
