package z3;

/* renamed from: z3.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3517i {

    /* renamed from: z3.i$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f33074a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Object f33075b;

        /* synthetic */ a(java.lang.Object obj, byte[] bArr) {
            z3.AbstractC3519k.l(obj);
            this.f33075b = obj;
            this.f33074a = new java.util.ArrayList();
        }

        public z3.AbstractC3517i.a a(java.lang.String str, java.lang.Object obj) {
            z3.AbstractC3519k.l(str);
            int length = str.length();
            java.lang.String valueOf = java.lang.String.valueOf(obj);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 1 + valueOf.length());
            sb.append(str);
            sb.append("=");
            sb.append(valueOf);
            this.f33074a.add(sb.toString());
            return this;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(100);
            sb.append(this.f33075b.getClass().getSimpleName());
            sb.append('{');
            java.util.List list = this.f33074a;
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                sb.append((java.lang.String) list.get(i9));
                if (i9 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(java.lang.Object obj, java.lang.Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(java.lang.Object... objArr) {
        return java.util.Arrays.hashCode(objArr);
    }

    public static z3.AbstractC3517i.a c(java.lang.Object obj) {
        return new z3.AbstractC3517i.a(obj, null);
    }
}
