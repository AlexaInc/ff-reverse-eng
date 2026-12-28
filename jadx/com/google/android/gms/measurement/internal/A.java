package com.google.android.gms.measurement.internal;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A {

    /* renamed from: a, reason: collision with root package name */
    final String f15702a;

    /* renamed from: b, reason: collision with root package name */
    final String f15703b;

    /* renamed from: c, reason: collision with root package name */
    final long f15704c;

    /* renamed from: d, reason: collision with root package name */
    final long f15705d;

    /* renamed from: e, reason: collision with root package name */
    final long f15706e;

    /* renamed from: f, reason: collision with root package name */
    final long f15707f;

    /* renamed from: g, reason: collision with root package name */
    final long f15708g;

    /* renamed from: h, reason: collision with root package name */
    final Long f15709h;

    /* renamed from: i, reason: collision with root package name */
    final Long f15710i;

    /* renamed from: j, reason: collision with root package name */
    final Long f15711j;

    /* renamed from: k, reason: collision with root package name */
    final Boolean f15712k;

    A(String str, String str2, long j5, long j6, long j7, long j8, long j9, Long l5, Long l6, Long l7, Boolean bool) {
        AbstractC2546k.f(str);
        AbstractC2546k.f(str2);
        AbstractC2546k.a(j5 >= 0);
        AbstractC2546k.a(j6 >= 0);
        AbstractC2546k.a(j7 >= 0);
        AbstractC2546k.a(j9 >= 0);
        this.f15702a = str;
        this.f15703b = str2;
        this.f15704c = j5;
        this.f15705d = j6;
        this.f15706e = j7;
        this.f15707f = j8;
        this.f15708g = j9;
        this.f15709h = l5;
        this.f15710i = l6;
        this.f15711j = l7;
        this.f15712k = bool;
    }

    final A a(Long l5, Long l6, Boolean bool) {
        return new A(this.f15702a, this.f15703b, this.f15704c, this.f15705d, this.f15706e, this.f15707f, this.f15708g, this.f15709h, l5, l6, bool);
    }

    final A b(long j5, long j6) {
        return new A(this.f15702a, this.f15703b, this.f15704c, this.f15705d, this.f15706e, this.f15707f, j5, Long.valueOf(j6), this.f15710i, this.f15711j, this.f15712k);
    }

    final A c(long j5) {
        return new A(this.f15702a, this.f15703b, this.f15704c, this.f15705d, this.f15706e, j5, this.f15708g, this.f15709h, this.f15710i, this.f15711j, this.f15712k);
    }
}
