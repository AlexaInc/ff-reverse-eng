package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f5612a;

        /* renamed from: b, reason: collision with root package name */
        private final X4.d.b.a f5613b;

        /* renamed from: c, reason: collision with root package name */
        private X4.d.b.a f5614c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f5615d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f5616e;

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            java.lang.String f5617a;

            /* renamed from: b, reason: collision with root package name */
            java.lang.Object f5618b;

            /* renamed from: c, reason: collision with root package name */
            X4.d.b.a f5619c;

            private a() {
            }
        }

        private X4.d.b.a a() {
            X4.d.b.a aVar = new X4.d.b.a();
            this.f5614c.f5619c = aVar;
            this.f5614c = aVar;
            return aVar;
        }

        private X4.d.b b(java.lang.Object obj) {
            a().f5618b = obj;
            return this;
        }

        private static boolean d(java.lang.Object obj) {
            return obj instanceof java.lang.CharSequence ? ((java.lang.CharSequence) obj).length() == 0 : obj instanceof java.util.Collection ? ((java.util.Collection) obj).isEmpty() : obj instanceof java.util.Map ? ((java.util.Map) obj).isEmpty() : obj instanceof X4.g ? !((X4.g) obj).c() : obj.getClass().isArray() && java.lang.reflect.Array.getLength(obj) == 0;
        }

        public X4.d.b c(java.lang.Object obj) {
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
                boolean r1 = r8.f5615d
                boolean r2 = r8.f5616e
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r4 = 32
                r3.<init>(r4)
                java.lang.String r4 = r8.f5612a
                r3.append(r4)
                r4 = 123(0x7b, float:1.72E-43)
                r3.append(r4)
                X4.d$b$a r4 = r8.f5613b
                X4.d$b$a r4 = r4.f5619c
                java.lang.String r5 = ""
            L1c:
                if (r4 == 0) goto L62
                java.lang.Object r6 = r4.f5618b
                if (r6 != 0) goto L25
                if (r1 != 0) goto L5f
                goto L2d
            L25:
                if (r2 == 0) goto L2d
                boolean r7 = d(r6)
                if (r7 != 0) goto L5f
            L2d:
                r3.append(r5)
                java.lang.String r5 = r4.f5617a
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
                X4.d$b$a r4 = r4.f5619c
                goto L1c
            L62:
                r0 = 125(0x7d, float:1.75E-43)
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X4.d.b.toString():java.lang.String");
        }

        private b(java.lang.String str) {
            X4.d.b.a aVar = new X4.d.b.a();
            this.f5613b = aVar;
            this.f5614c = aVar;
            this.f5615d = false;
            this.f5616e = false;
            this.f5612a = (java.lang.String) X4.h.h(str);
        }
    }

    public static X4.d.b a(java.lang.Object obj) {
        return new X4.d.b(obj.getClass().getSimpleName());
    }
}
