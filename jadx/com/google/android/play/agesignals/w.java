package com.google.android.play.agesignals;

import com.google.android.play.agesignals.g;
import java.util.Date;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class w extends g.a {

    /* renamed from: a, reason: collision with root package name */
    private Integer f18153a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f18154b;

    /* renamed from: c, reason: collision with root package name */
    private Integer f18155c;

    /* renamed from: d, reason: collision with root package name */
    private Date f18156d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f18157e;

    /* renamed from: f, reason: collision with root package name */
    private String f18158f;

    w() {
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g a() {
        return new y(this.f18153a, this.f18154b, this.f18155c, this.f18156d, this.f18157e, this.f18158f, null);
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g.a b(Integer num) {
        this.f18154b = num;
        return this;
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g.a c(Integer num) {
        this.f18153a = num;
        return this;
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g.a d(Integer num) {
        this.f18155c = num;
        return this;
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g.a e(String str) {
        this.f18158f = str;
        return this;
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g.a f(Date date) {
        this.f18156d = date;
        return this;
    }

    @Override // com.google.android.play.agesignals.g.a
    public final g.a g(Integer num) {
        this.f18157e = num;
        return this;
    }
}
