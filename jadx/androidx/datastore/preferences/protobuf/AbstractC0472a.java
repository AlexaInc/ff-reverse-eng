package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.J;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0472a implements J {
    protected int memoizedHashCode = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0098a implements J.a {
        protected static void b(Iterable iterable, List list) {
            AbstractC0491u.a(iterable);
            c(iterable, list);
        }

        private static void c(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        protected static e0 d(J j5) {
            return new e0(j5);
        }
    }

    protected static void b(Iterable iterable, List list) {
        AbstractC0098a.b(iterable, list);
    }

    abstract int c(Y y5);

    e0 d() {
        return new e0(this);
    }

    public void e(OutputStream outputStream) {
        AbstractC0480i Y5 = AbstractC0480i.Y(outputStream, AbstractC0480i.C(getSerializedSize()));
        a(Y5);
        Y5.V();
    }
}
