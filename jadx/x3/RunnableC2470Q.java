package x3;

import com.google.android.gms.signin.internal.zak;

/* renamed from: x3.Q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC2470Q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zak f23916a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ BinderC2472T f23917b;

    RunnableC2470Q(BinderC2472T binderC2472T, zak zakVar) {
        this.f23916a = zakVar;
        this.f23917b = binderC2472T;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC2472T.O1(this.f23917b, this.f23916a);
    }
}
