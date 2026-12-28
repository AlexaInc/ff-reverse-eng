package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f12978a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12979b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ActivityResultLauncher f12980c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ GoogleApiAvailability f12981d;

    s(GoogleApiAvailability googleApiAvailability, Activity activity, int i5, ActivityResultLauncher activityResultLauncher) {
        this.f12978a = activity;
        this.f12979b = i5;
        this.f12980c = activityResultLauncher;
        this.f12981d = googleApiAvailability;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        dialogInterface.dismiss();
        PendingIntent errorResolutionPendingIntent = this.f12981d.getErrorResolutionPendingIntent(this.f12978a, this.f12979b, 0);
        if (errorResolutionPendingIntent == null) {
            return;
        }
        this.f12980c.a(new IntentSenderRequest.a(errorResolutionPendingIntent.getIntentSender()).a());
    }
}
