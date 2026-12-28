package com.beetalk.sdk.helper;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J<T> implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    private final Object f10270a;

    /* renamed from: b, reason: collision with root package name */
    private Object f10271b;

    public J(@NotNull Object obj, T t5) {
        Intrinsics.checkNotNullParameter(obj, "lock");
        this.f10270a = obj;
        this.f10271b = t5;
    }

    public Object a(Object obj, L7.i iVar) {
        Object obj2;
        Intrinsics.checkNotNullParameter(iVar, "property");
        synchronized (this.f10270a) {
            obj2 = this.f10271b;
        }
        return obj2;
    }

    public void b(Object obj, L7.i iVar, Object obj2) {
        Intrinsics.checkNotNullParameter(iVar, "property");
        synchronized (this.f10270a) {
            this.f10271b = obj2;
            Unit unit = Unit.a;
        }
    }

    public /* synthetic */ J(Object obj, Object obj2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? new Object() : obj, obj2);
    }
}
