package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0810a implements androidx.datastore.preferences.protobuf.J {
    protected int memoizedHashCode = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0162a implements androidx.datastore.preferences.protobuf.J.a {
        protected static void b(java.lang.Iterable iterable, java.util.List list) {
            androidx.datastore.preferences.protobuf.AbstractC0829u.a(iterable);
            c(iterable, list);
        }

        private static void c(java.lang.Iterable iterable, java.util.List list) {
            if ((list instanceof java.util.ArrayList) && (iterable instanceof java.util.Collection)) {
                ((java.util.ArrayList) list).ensureCapacity(list.size() + ((java.util.Collection) iterable).size());
            }
            int size = list.size();
            for (java.lang.Object obj : iterable) {
                if (obj == null) {
                    java.lang.String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new java.lang.NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static androidx.datastore.preferences.protobuf.e0 d(androidx.datastore.preferences.protobuf.J j9) {
            return new androidx.datastore.preferences.protobuf.e0(j9);
        }
    }

    protected static void b(java.lang.Iterable iterable, java.util.List list) {
        androidx.datastore.preferences.protobuf.AbstractC0810a.AbstractC0162a.b(iterable, list);
    }

    abstract int c(androidx.datastore.preferences.protobuf.Y y9);

    androidx.datastore.preferences.protobuf.e0 d() {
        return new androidx.datastore.preferences.protobuf.e0(this);
    }

    public void e(java.io.OutputStream outputStream) {
        androidx.datastore.preferences.protobuf.AbstractC0818i Y8 = androidx.datastore.preferences.protobuf.AbstractC0818i.Y(outputStream, androidx.datastore.preferences.protobuf.AbstractC0818i.C(getSerializedSize()));
        a(Y8);
        Y8.V();
    }
}
