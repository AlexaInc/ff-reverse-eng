package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class C0 {
    static int a(java.util.Set set) {
        java.util.Iterator it = set.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            i9 += next != null ? next.hashCode() : 0;
        }
        return i9;
    }

    static boolean b(java.util.Set set, java.lang.Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set2 = (java.util.Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            }
        }
        return false;
    }

    static boolean c(java.util.Set set, java.util.Collection collection) {
        collection.getClass();
        if (!(collection instanceof java.util.Set) || collection.size() <= set.size()) {
            return d(set, collection.iterator());
        }
        java.util.Iterator it = set.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z9 = true;
            }
        }
        return z9;
    }

    static boolean d(java.util.Set set, java.util.Iterator it) {
        boolean z9 = false;
        while (it.hasNext()) {
            z9 |= set.remove(it.next());
        }
        return z9;
    }
}
