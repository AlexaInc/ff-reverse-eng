package z3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: z3.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2544i {

    /* renamed from: z3.i$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f24156a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f24157b;

        /* synthetic */ a(Object obj, byte[] bArr) {
            AbstractC2546k.l(obj);
            this.f24157b = obj;
            this.f24156a = new ArrayList();
        }

        public a a(String str, Object obj) {
            AbstractC2546k.l(str);
            int length = str.length();
            String valueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(length + 1 + valueOf.length());
            sb.append(str);
            sb.append("=");
            sb.append(valueOf);
            this.f24156a.add(sb.toString());
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f24157b.getClass().getSimpleName());
            sb.append('{');
            List list = this.f24156a;
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                sb.append((String) list.get(i5));
                if (i5 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
