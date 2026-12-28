package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    final androidx.recyclerview.widget.h.a f11121a;

    interface a {
        void a(androidx.recyclerview.widget.a.b bVar);

        androidx.recyclerview.widget.a.b b(int i9, int i10, int i11, java.lang.Object obj);
    }

    h(androidx.recyclerview.widget.h.a aVar) {
        this.f11121a = aVar;
    }

    private int a(java.util.List list) {
        boolean z9 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((androidx.recyclerview.widget.a.b) list.get(size)).f10993a != 8) {
                z9 = true;
            } else if (z9) {
                return size;
            }
        }
        return -1;
    }

    private void c(java.util.List list, int i9, androidx.recyclerview.widget.a.b bVar, int i10, androidx.recyclerview.widget.a.b bVar2) {
        int i11 = bVar.f10996d;
        int i12 = bVar2.f10994b;
        int i13 = i11 < i12 ? -1 : 0;
        int i14 = bVar.f10994b;
        if (i14 < i12) {
            i13++;
        }
        if (i12 <= i14) {
            bVar.f10994b = i14 + bVar2.f10996d;
        }
        int i15 = bVar2.f10994b;
        if (i15 <= i11) {
            bVar.f10996d = i11 + bVar2.f10996d;
        }
        bVar2.f10994b = i15 + i13;
        list.set(i9, bVar2);
        list.set(i10, bVar);
    }

    private void d(java.util.List list, int i9, int i10) {
        androidx.recyclerview.widget.a.b bVar = (androidx.recyclerview.widget.a.b) list.get(i9);
        androidx.recyclerview.widget.a.b bVar2 = (androidx.recyclerview.widget.a.b) list.get(i10);
        int i11 = bVar2.f10993a;
        if (i11 == 1) {
            c(list, i9, bVar, i10, bVar2);
        } else if (i11 == 2) {
            e(list, i9, bVar, i10, bVar2);
        } else {
            if (i11 != 4) {
                return;
            }
            f(list, i9, bVar, i10, bVar2);
        }
    }

    void b(java.util.List list) {
        while (true) {
            int a9 = a(list);
            if (a9 == -1) {
                return;
            } else {
                d(list, a9, a9 + 1);
            }
        }
    }

    void e(java.util.List list, int i9, androidx.recyclerview.widget.a.b bVar, int i10, androidx.recyclerview.widget.a.b bVar2) {
        boolean z9;
        int i11 = bVar.f10994b;
        int i12 = bVar.f10996d;
        boolean z10 = false;
        if (i11 < i12) {
            if (bVar2.f10994b == i11 && bVar2.f10996d == i12 - i11) {
                z9 = false;
                z10 = true;
            } else {
                z9 = false;
            }
        } else if (bVar2.f10994b == i12 + 1 && bVar2.f10996d == i11 - i12) {
            z9 = true;
            z10 = true;
        } else {
            z9 = true;
        }
        int i13 = bVar2.f10994b;
        if (i12 < i13) {
            bVar2.f10994b = i13 - 1;
        } else {
            int i14 = bVar2.f10996d;
            if (i12 < i13 + i14) {
                bVar2.f10996d = i14 - 1;
                bVar.f10993a = 2;
                bVar.f10996d = 1;
                if (bVar2.f10996d == 0) {
                    list.remove(i10);
                    this.f11121a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i15 = bVar.f10994b;
        int i16 = bVar2.f10994b;
        androidx.recyclerview.widget.a.b bVar3 = null;
        if (i15 <= i16) {
            bVar2.f10994b = i16 + 1;
        } else {
            int i17 = bVar2.f10996d;
            if (i15 < i16 + i17) {
                bVar3 = this.f11121a.b(2, i15 + 1, (i16 + i17) - i15, null);
                bVar2.f10996d = bVar.f10994b - bVar2.f10994b;
            }
        }
        if (z10) {
            list.set(i9, bVar2);
            list.remove(i10);
            this.f11121a.a(bVar);
            return;
        }
        if (z9) {
            if (bVar3 != null) {
                int i18 = bVar.f10994b;
                if (i18 > bVar3.f10994b) {
                    bVar.f10994b = i18 - bVar3.f10996d;
                }
                int i19 = bVar.f10996d;
                if (i19 > bVar3.f10994b) {
                    bVar.f10996d = i19 - bVar3.f10996d;
                }
            }
            int i20 = bVar.f10994b;
            if (i20 > bVar2.f10994b) {
                bVar.f10994b = i20 - bVar2.f10996d;
            }
            int i21 = bVar.f10996d;
            if (i21 > bVar2.f10994b) {
                bVar.f10996d = i21 - bVar2.f10996d;
            }
        } else {
            if (bVar3 != null) {
                int i22 = bVar.f10994b;
                if (i22 >= bVar3.f10994b) {
                    bVar.f10994b = i22 - bVar3.f10996d;
                }
                int i23 = bVar.f10996d;
                if (i23 >= bVar3.f10994b) {
                    bVar.f10996d = i23 - bVar3.f10996d;
                }
            }
            int i24 = bVar.f10994b;
            if (i24 >= bVar2.f10994b) {
                bVar.f10994b = i24 - bVar2.f10996d;
            }
            int i25 = bVar.f10996d;
            if (i25 >= bVar2.f10994b) {
                bVar.f10996d = i25 - bVar2.f10996d;
            }
        }
        list.set(i9, bVar2);
        if (bVar.f10994b != bVar.f10996d) {
            list.set(i10, bVar);
        } else {
            list.remove(i10);
        }
        if (bVar3 != null) {
            list.add(i9, bVar3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(java.util.List r9, int r10, androidx.recyclerview.widget.a.b r11, int r12, androidx.recyclerview.widget.a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f10996d
            int r1 = r13.f10994b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f10994b = r1
            goto L20
        Ld:
            int r5 = r13.f10996d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f10996d = r5
            androidx.recyclerview.widget.h$a r0 = r8.f11121a
            int r1 = r11.f10994b
            java.lang.Object r5 = r13.f10995c
            androidx.recyclerview.widget.a$b r0 = r0.b(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f10994b
            int r5 = r13.f10994b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f10994b = r5
            goto L41
        L2b:
            int r6 = r13.f10996d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.h$a r4 = r8.f11121a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f10995c
            androidx.recyclerview.widget.a$b r4 = r4.b(r2, r1, r5, r3)
            int r1 = r13.f10996d
            int r1 = r1 - r5
            r13.f10996d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f10996d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.h$a r11 = r8.f11121a
            r11.a(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.h.f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}
