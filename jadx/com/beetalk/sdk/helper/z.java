package com.beetalk.sdk.helper;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f10326a = new LinkedHashSet();

    public final void a() {
        List m02 = CollectionsKt.m0(this.f10326a);
        this.f10326a.clear();
        Iterator it = m02.iterator();
        while (it.hasNext()) {
            ((y) it.next()).a();
        }
    }

    public final void b(y yVar) {
        Intrinsics.checkNotNullParameter(yVar, "callback");
        this.f10326a.add(yVar);
    }
}
