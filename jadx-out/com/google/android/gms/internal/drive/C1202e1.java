package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.e1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1202e1 extends com.google.android.gms.internal.drive.AbstractC1196c1 {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Class f17065c = j$.util.DesugarCollections.unmodifiableList(java.util.Collections.EMPTY_LIST).getClass();

    private C1202e1() {
        super();
    }

    private static java.util.List e(java.lang.Object obj, long j9) {
        return (java.util.List) com.google.android.gms.internal.drive.a2.G(obj, j9);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1196c1
    final void a(java.lang.Object obj, long j9) {
        java.lang.Object unmodifiableList;
        java.util.List list = (java.util.List) com.google.android.gms.internal.drive.a2.G(obj, j9);
        if (list instanceof com.google.android.gms.internal.drive.InterfaceC1193b1) {
            unmodifiableList = ((com.google.android.gms.internal.drive.InterfaceC1193b1) list).Y1();
        } else if (f17065c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = j$.util.DesugarCollections.unmodifiableList(list);
        }
        com.google.android.gms.internal.drive.a2.g(obj, j9, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.drive.AbstractC1196c1
    final void b(java.lang.Object obj, java.lang.Object obj2, long j9) {
        com.google.android.gms.internal.drive.C1190a1 c1190a1;
        java.util.List e9 = e(obj2, j9);
        int size = e9.size();
        java.util.List e10 = e(obj, j9);
        if (e10.isEmpty()) {
            e10 = e10 instanceof com.google.android.gms.internal.drive.InterfaceC1193b1 ? new com.google.android.gms.internal.drive.C1190a1(size) : new java.util.ArrayList(size);
            com.google.android.gms.internal.drive.a2.g(obj, j9, e10);
        } else {
            if (f17065c.isAssignableFrom(e10.getClass())) {
                java.util.ArrayList arrayList = new java.util.ArrayList(e10.size() + size);
                arrayList.addAll(e10);
                com.google.android.gms.internal.drive.a2.g(obj, j9, arrayList);
                c1190a1 = arrayList;
            } else if (e10 instanceof com.google.android.gms.internal.drive.X1) {
                com.google.android.gms.internal.drive.C1190a1 c1190a12 = new com.google.android.gms.internal.drive.C1190a1(e10.size() + size);
                c1190a12.addAll((com.google.android.gms.internal.drive.X1) e10);
                com.google.android.gms.internal.drive.a2.g(obj, j9, c1190a12);
                c1190a1 = c1190a12;
            }
            e10 = c1190a1;
        }
        int size2 = e10.size();
        int size3 = e9.size();
        if (size2 > 0 && size3 > 0) {
            e10.addAll(e9);
        }
        if (size2 > 0) {
            e9 = e10;
        }
        com.google.android.gms.internal.drive.a2.g(obj, j9, e9);
    }
}
