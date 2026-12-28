package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class m {
    static boolean a(java.util.List list, java.lang.Object obj) {
        if (obj == X4.h.h(list)) {
            return true;
        }
        if (!(obj instanceof java.util.List)) {
            return false;
        }
        java.util.List list2 = (java.util.List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof java.util.RandomAccess) || !(list2 instanceof java.util.RandomAccess)) {
            return com.google.common.collect.l.a(list.iterator(), list2.iterator());
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (!X4.f.a(list.get(i9), list2.get(i9))) {
                return false;
            }
        }
        return true;
    }

    static int b(java.util.List list, java.lang.Object obj) {
        if (list instanceof java.util.RandomAccess) {
            return c(list, obj);
        }
        java.util.ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (X4.f.a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int c(java.util.List list, java.lang.Object obj) {
        int size = list.size();
        int i9 = 0;
        if (obj == null) {
            while (i9 < size) {
                if (list.get(i9) == null) {
                    return i9;
                }
                i9++;
            }
            return -1;
        }
        while (i9 < size) {
            if (obj.equals(list.get(i9))) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    static int d(java.util.List list, java.lang.Object obj) {
        if (list instanceof java.util.RandomAccess) {
            return e(list, obj);
        }
        java.util.ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (X4.f.a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int e(java.util.List list, java.lang.Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }
}
