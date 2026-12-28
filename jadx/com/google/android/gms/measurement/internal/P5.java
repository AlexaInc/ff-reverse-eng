package com.google.android.gms.measurement.internal;

import android.content.Intent;
import java.util.Deque;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class P5 extends AbstractC1392v {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ W5 f15892e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    P5(W5 w5, InterfaceC1403w3 interfaceC1403w3) {
        super(interfaceC1403w3);
        this.f15892e = w5;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1392v
    public final void c() {
        Deque deque;
        W5 w5 = this.f15892e;
        w5.f().h();
        deque = w5.f16020q;
        String str = (String) deque.pollFirst();
        if (str != null) {
            w5.f16002I = w5.d().c();
            w5.b().v().b("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            W5.Q(w5.c(), intent);
        }
        w5.P();
    }
}
