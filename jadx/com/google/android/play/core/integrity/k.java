package com.google.android.play.core.integrity;

import V4.C0350f;
import V4.G;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    private final V4.z f18194a;

    /* renamed from: b, reason: collision with root package name */
    private final String f18195b;

    /* renamed from: c, reason: collision with root package name */
    private final s f18196c;

    /* renamed from: d, reason: collision with root package name */
    private final v f18197d;

    /* renamed from: e, reason: collision with root package name */
    final C0350f f18198e;

    k(Context context, V4.z zVar, s sVar, v vVar) {
        this.f18195b = context.getPackageName();
        this.f18194a = zVar;
        this.f18196c = sVar;
        this.f18197d = vVar;
        if (V4.j.a(context)) {
            this.f18198e = new C0350f(context, zVar, "IntegrityService", l.f18199a, new G() { // from class: com.google.android.play.core.integrity.g
                @Override // V4.G
                public final Object a(IBinder iBinder) {
                    return V4.v.g(iBinder);
                }
            }, null);
        } else {
            zVar.a("Phonesky is not installed.", new Object[0]);
            this.f18198e = null;
        }
    }

    static /* bridge */ /* synthetic */ Bundle a(k kVar, byte[] bArr, Long l5, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", kVar.f18195b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l5 != null) {
            bundle.putLong("cloud.prj", l5.longValue());
        }
        ArrayList arrayList = new ArrayList();
        V4.r.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(V4.r.a(arrayList)));
        return bundle;
    }

    public final Task b(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f18198e == null) {
            return AbstractC1429c.e(new C1445a(-2, null));
        }
        try {
            byte[] decode = Base64.decode(integrityTokenRequest.b(), 10);
            Long a5 = integrityTokenRequest.a();
            if (Build.VERSION.SDK_INT >= 23 && (integrityTokenRequest instanceof p)) {
            }
            this.f18194a.c("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f18198e.t(new h(this, taskCompletionSource, decode, a5, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.a();
        } catch (IllegalArgumentException e5) {
            return AbstractC1429c.e(new C1445a(-13, e5));
        }
    }
}
