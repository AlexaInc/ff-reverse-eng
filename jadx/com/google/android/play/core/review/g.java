package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g extends T4.j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18220b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ j f18221c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(j jVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f18221c = jVar;
        this.f18220b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T4.f, android.os.IInterface] */
    @Override // T4.j
    protected final void a() {
        T4.i iVar;
        String str;
        String str2;
        String str3;
        try {
            ?? e5 = this.f18221c.f18227a.e();
            str2 = this.f18221c.f18228b;
            Bundle a5 = k.a();
            j jVar = this.f18221c;
            TaskCompletionSource taskCompletionSource = this.f18220b;
            str3 = jVar.f18228b;
            e5.f1(str2, a5, new i(jVar, taskCompletionSource, str3));
        } catch (RemoteException e6) {
            iVar = j.f18226c;
            str = this.f18221c.f18228b;
            iVar.c(e6, "error requesting in-app review for %s", str);
            this.f18220b.d(new RuntimeException(e6));
        }
    }
}
