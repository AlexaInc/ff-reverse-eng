package com.beetalk.sdk.networking;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f10385a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10386b;

    public p(T t5, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "dataJson");
        this.f10385a = t5;
        this.f10386b = str;
    }

    public final String a() {
        return this.f10386b;
    }

    public final Object b() {
        return this.f10385a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.a(this.f10385a, pVar.f10385a) && Intrinsics.a(this.f10386b, pVar.f10386b);
    }

    public int hashCode() {
        Object obj = this.f10385a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f10386b.hashCode();
    }

    public String toString() {
        return "ParsedResponse(value=" + this.f10385a + ", dataJson=" + this.f10386b + ")";
    }
}
