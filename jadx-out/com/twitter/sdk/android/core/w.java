package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private int f22832a;

    /* renamed from: b, reason: collision with root package name */
    private int f22833b;

    /* renamed from: c, reason: collision with root package name */
    private long f22834c;

    w(Z7.u uVar) {
        if (uVar == null) {
            throw new java.lang.IllegalArgumentException("headers must not be null");
        }
        for (int i9 = 0; i9 < uVar.size(); i9++) {
            if ("x-rate-limit-limit".equals(uVar.c(i9))) {
                this.f22832a = java.lang.Integer.parseInt(uVar.g(i9));
            } else if ("x-rate-limit-remaining".equals(uVar.c(i9))) {
                this.f22833b = java.lang.Integer.parseInt(uVar.g(i9));
            } else if ("x-rate-limit-reset".equals(uVar.c(i9))) {
                this.f22834c = java.lang.Long.parseLong(uVar.g(i9));
            }
        }
    }
}
