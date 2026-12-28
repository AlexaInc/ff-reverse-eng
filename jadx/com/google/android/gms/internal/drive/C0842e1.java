package com.google.android.gms.internal.drive;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.drive.e1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0842e1 extends AbstractC0836c1 {

    /* renamed from: c, reason: collision with root package name */
    private static final Class f13982c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    private C0842e1() {
        super();
    }

    private static List e(Object obj, long j5) {
        return (List) a2.G(obj, j5);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0836c1
    final void a(Object obj, long j5) {
        Object unmodifiableList;
        List list = (List) a2.G(obj, j5);
        if (list instanceof InterfaceC0833b1) {
            unmodifiableList = ((InterfaceC0833b1) list).Y1();
        } else if (f13982c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        a2.g(obj, j5, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.drive.AbstractC0836c1
    final void b(Object obj, Object obj2, long j5) {
        C0830a1 c0830a1;
        List e5 = e(obj2, j5);
        int size = e5.size();
        List e6 = e(obj, j5);
        if (e6.isEmpty()) {
            e6 = e6 instanceof InterfaceC0833b1 ? new C0830a1(size) : new ArrayList(size);
            a2.g(obj, j5, e6);
        } else {
            if (f13982c.isAssignableFrom(e6.getClass())) {
                ArrayList arrayList = new ArrayList(e6.size() + size);
                arrayList.addAll(e6);
                a2.g(obj, j5, arrayList);
                c0830a1 = arrayList;
            } else if (e6 instanceof X1) {
                C0830a1 c0830a12 = new C0830a1(e6.size() + size);
                c0830a12.addAll((X1) e6);
                a2.g(obj, j5, c0830a12);
                c0830a1 = c0830a12;
            }
            e6 = c0830a1;
        }
        int size2 = e6.size();
        int size3 = e5.size();
        if (size2 > 0 && size3 > 0) {
            e6.addAll(e5);
        }
        if (size2 > 0) {
            e5 = e6;
        }
        a2.g(obj, j5, e5);
    }
}
