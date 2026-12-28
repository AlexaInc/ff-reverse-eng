package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import x3.InterfaceC2478e;
import x3.InterfaceC2483j;
import z3.AbstractC2546k;
import z3.C2539d;

/* renamed from: com.google.android.gms.common.internal.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0817c extends AbstractC0816b implements a.f {

    /* renamed from: J, reason: collision with root package name */
    private static volatile Executor f12890J;

    /* renamed from: G, reason: collision with root package name */
    private final C2539d f12891G;

    /* renamed from: H, reason: collision with root package name */
    private final Set f12892H;

    /* renamed from: I, reason: collision with root package name */
    private final Account f12893I;

    protected AbstractC0817c(Context context, Looper looper, int i5, C2539d c2539d, c.a aVar, c.b bVar) {
        this(context, looper, i5, c2539d, (InterfaceC2478e) aVar, (InterfaceC2483j) bVar);
    }

    private final Set m0(Set set) {
        Set l02 = l0(set);
        Iterator it = l02.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return l02;
    }

    public static void n0(Executor executor) {
        f12890J = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected final Set C() {
        return this.f12892H;
    }

    public Set a() {
        return n() ? this.f12892H : Collections.EMPTY_SET;
    }

    protected final C2539d k0() {
        return this.f12891G;
    }

    protected Set l0(Set set) {
        return set;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    public final Account u() {
        return this.f12893I;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b
    protected Executor w() {
        return f12890J;
    }

    protected AbstractC0817c(Context context, Looper looper, int i5, C2539d c2539d, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        this(context, looper, AbstractC0818d.a(context), GoogleApiAvailability.getInstance(), i5, c2539d, (InterfaceC2478e) AbstractC2546k.l(interfaceC2478e), (InterfaceC2483j) AbstractC2546k.l(interfaceC2483j));
    }

    protected AbstractC0817c(Context context, Looper looper, AbstractC0818d abstractC0818d, GoogleApiAvailability googleApiAvailability, int i5, C2539d c2539d, InterfaceC2478e interfaceC2478e, InterfaceC2483j interfaceC2483j) {
        super(context, looper, abstractC0818d, googleApiAvailability, i5, interfaceC2478e == null ? null : new i(interfaceC2478e), interfaceC2483j != null ? new j(interfaceC2483j) : null, c2539d.l());
        this.f12891G = c2539d;
        this.f12893I = c2539d.a();
        this.f12892H = m0(c2539d.d());
    }
}
