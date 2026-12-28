package O8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final O8.a.c[] f3183a;

    /* renamed from: c, reason: collision with root package name */
    static volatile O8.a.c[] f3185c;

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.List f3184b = new java.util.ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private static final O8.a.c f3186d = new O8.a.C0058a();

    /* renamed from: O8.a$a, reason: collision with other inner class name */
    static class C0058a extends O8.a.c {
        C0058a() {
        }

        @Override // O8.a.c
        public void a(java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.a(str, objArr);
            }
        }

        @Override // O8.a.c
        public void b(java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.b(str, objArr);
            }
        }

        @Override // O8.a.c
        public void c(java.lang.Throwable th) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.c(th);
            }
        }

        @Override // O8.a.c
        public void d(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.d(th, str, objArr);
            }
        }

        @Override // O8.a.c
        public void h(java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.h(str, objArr);
            }
        }

        @Override // O8.a.c
        public void i(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.i(th, str, objArr);
            }
        }

        @Override // O8.a.c
        protected void l(int i9, java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            throw new java.lang.AssertionError("Missing override for log method.");
        }

        @Override // O8.a.c
        public void n(java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.n(str, objArr);
            }
        }

        @Override // O8.a.c
        public void o(java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.o(str, objArr);
            }
        }

        @Override // O8.a.c
        public void p(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            for (O8.a.c cVar : O8.a.f3185c) {
                cVar.p(th, str, objArr);
            }
        }
    }

    public static class b extends O8.a.c {

        /* renamed from: b, reason: collision with root package name */
        private static final java.util.regex.Pattern f3187b = java.util.regex.Pattern.compile("(\\$\\d+)+$");

        @Override // O8.a.c
        final java.lang.String g() {
            java.lang.String g9 = super.g();
            if (g9 != null) {
                return g9;
            }
            java.lang.StackTraceElement[] stackTrace = new java.lang.Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return q(stackTrace[5]);
            }
            throw new java.lang.IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        @Override // O8.a.c
        protected void l(int i9, java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            int min;
            if (str2.length() < 4000) {
                if (i9 == 7) {
                    android.util.Log.wtf(str, str2);
                    return;
                } else {
                    android.util.Log.println(i9, str, str2);
                    return;
                }
            }
            int length = str2.length();
            int i10 = 0;
            while (i10 < length) {
                int indexOf = str2.indexOf(10, i10);
                if (indexOf == -1) {
                    indexOf = length;
                }
                while (true) {
                    min = java.lang.Math.min(indexOf, i10 + 4000);
                    java.lang.String substring = str2.substring(i10, min);
                    if (i9 == 7) {
                        android.util.Log.wtf(str, substring);
                    } else {
                        android.util.Log.println(i9, str, substring);
                    }
                    if (min >= indexOf) {
                        break;
                    } else {
                        i10 = min;
                    }
                }
                i10 = min + 1;
            }
        }

        protected java.lang.String q(java.lang.StackTraceElement stackTraceElement) {
            java.lang.String className = stackTraceElement.getClassName();
            java.util.regex.Matcher matcher = f3187b.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            java.lang.String substring = className.substring(className.lastIndexOf(46) + 1);
            return (substring.length() <= 23 || android.os.Build.VERSION.SDK_INT >= 24) ? substring : substring.substring(0, 23);
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.ThreadLocal f3188a = new java.lang.ThreadLocal();

        private java.lang.String f(java.lang.Throwable th) {
            java.io.StringWriter stringWriter = new java.io.StringWriter(256);
            java.io.PrintWriter printWriter = new java.io.PrintWriter((java.io.Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }

        private void m(int i9, java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            java.lang.String g9 = g();
            if (k(g9, i9)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = e(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + f(th);
                    }
                } else if (th == null) {
                    return;
                } else {
                    str = f(th);
                }
                l(i9, g9, str, th);
            }
        }

        public void a(java.lang.String str, java.lang.Object... objArr) {
            m(3, null, str, objArr);
        }

        public void b(java.lang.String str, java.lang.Object... objArr) {
            m(6, null, str, objArr);
        }

        public void c(java.lang.Throwable th) {
            m(6, th, null, new java.lang.Object[0]);
        }

        public void d(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            m(6, th, str, objArr);
        }

        protected java.lang.String e(java.lang.String str, java.lang.Object[] objArr) {
            return java.lang.String.format(str, objArr);
        }

        java.lang.String g() {
            java.lang.String str = (java.lang.String) this.f3188a.get();
            if (str != null) {
                this.f3188a.remove();
            }
            return str;
        }

        public void h(java.lang.String str, java.lang.Object... objArr) {
            m(4, null, str, objArr);
        }

        public void i(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            m(4, th, str, objArr);
        }

        protected boolean j(int i9) {
            return true;
        }

        protected boolean k(java.lang.String str, int i9) {
            return j(i9);
        }

        protected abstract void l(int i9, java.lang.String str, java.lang.String str2, java.lang.Throwable th);

        public void n(java.lang.String str, java.lang.Object... objArr) {
            m(2, null, str, objArr);
        }

        public void o(java.lang.String str, java.lang.Object... objArr) {
            m(5, null, str, objArr);
        }

        public void p(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
            m(5, th, str, objArr);
        }
    }

    static {
        O8.a.c[] cVarArr = new O8.a.c[0];
        f3183a = cVarArr;
        f3185c = cVarArr;
    }

    public static void a(java.lang.String str, java.lang.Object... objArr) {
        f3186d.a(str, objArr);
    }

    public static void b(java.lang.String str, java.lang.Object... objArr) {
        f3186d.b(str, objArr);
    }

    public static void c(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
        f3186d.d(th, str, objArr);
    }

    public static void d(java.lang.String str, java.lang.Object... objArr) {
        f3186d.h(str, objArr);
    }

    public static void e(O8.a.c cVar) {
        if (cVar == null) {
            throw new java.lang.NullPointerException("tree == null");
        }
        if (cVar == f3186d) {
            throw new java.lang.IllegalArgumentException("Cannot plant Timber into itself.");
        }
        java.util.List list = f3184b;
        synchronized (list) {
            list.add(cVar);
            f3185c = (O8.a.c[]) list.toArray(new O8.a.c[list.size()]);
        }
    }

    public static O8.a.c f(java.lang.String str) {
        for (O8.a.c cVar : f3185c) {
            cVar.f3188a.set(str);
        }
        return f3186d;
    }

    public static int g() {
        int size;
        java.util.List list = f3184b;
        synchronized (list) {
            size = list.size();
        }
        return size;
    }

    public static void h(java.lang.String str, java.lang.Object... objArr) {
        f3186d.o(str, objArr);
    }

    public static void i(java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
        f3186d.p(th, str, objArr);
    }
}
