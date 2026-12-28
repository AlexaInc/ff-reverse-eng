package X4;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f3393a;

        /* renamed from: b, reason: collision with root package name */
        private final a f3394b;

        /* renamed from: c, reason: collision with root package name */
        private a f3395c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3396d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f3397e;

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            String f3398a;

            /* renamed from: b, reason: collision with root package name */
            Object f3399b;

            /* renamed from: c, reason: collision with root package name */
            a f3400c;

            private a() {
            }
        }

        private a a() {
            a aVar = new a();
            this.f3395c.f3400c = aVar;
            this.f3395c = aVar;
            return aVar;
        }

        private b b(Object obj) {
            a().f3399b = obj;
            return this;
        }

        private static boolean d(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof g ? !((g) obj).c() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b c(Object obj) {
            return b(obj);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r8 = this;
                r0 = 1
                boolean r1 = r8.f3396d
                boolean r2 = r8.f3397e
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r4 = 32
                r3.<init>(r4)
                java.lang.String r4 = r8.f3393a
                r3.append(r4)
                r4 = 123(0x7b, float:1.72E-43)
                r3.append(r4)
                X4.d$b$a r4 = r8.f3394b
                X4.d$b$a r4 = r4.f3400c
                java.lang.String r5 = ""
            L1c:
                if (r4 == 0) goto L62
                java.lang.Object r6 = r4.f3399b
                if (r6 != 0) goto L25
                if (r1 != 0) goto L5f
                goto L2d
            L25:
                if (r2 == 0) goto L2d
                boolean r7 = d(r6)
                if (r7 != 0) goto L5f
            L2d:
                r3.append(r5)
                java.lang.String r5 = r4.f3398a
                if (r5 == 0) goto L3c
                r3.append(r5)
                r5 = 61
                r3.append(r5)
            L3c:
                if (r6 == 0) goto L5a
                java.lang.Class r5 = r6.getClass()
                boolean r5 = r5.isArray()
                if (r5 == 0) goto L5a
                java.lang.Object[] r5 = new java.lang.Object[r0]
                r7 = 0
                r5[r7] = r6
                java.lang.String r5 = java.util.Arrays.deepToString(r5)
                int r6 = r5.length()
                int r6 = r6 - r0
                r3.append(r5, r0, r6)
                goto L5d
            L5a:
                r3.append(r6)
            L5d:
                java.lang.String r5 = ", "
            L5f:
                X4.d$b$a r4 = r4.f3400c
                goto L1c
            L62:
                r0 = 125(0x7d, float:1.75E-43)
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X4.d.b.toString():java.lang.String");
        }

        private b(String str) {
            a aVar = new a();
            this.f3394b = aVar;
            this.f3395c = aVar;
            this.f3396d = false;
            this.f3397e = false;
            this.f3393a = (String) h.h(str);
        }
    }

    public static b a(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
