package p2;

/* renamed from: p2.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3113k {

    /* renamed from: a, reason: collision with root package name */
    public static final p2.C3113k f30149a = new p2.C3113k();

    private C3113k() {
    }

    public static final boolean d(java.lang.String str) {
        java.io.File f9 = f();
        if (f9 == null || str == null) {
            return false;
        }
        return new java.io.File(f9, str).delete();
    }

    public static final java.lang.String e(java.lang.Throwable th) {
        if (th == null) {
            return null;
        }
        return th.getCause() == null ? th.toString() : java.lang.String.valueOf(th.getCause());
    }

    public static final java.io.File f() {
        java.io.File file = new java.io.File(com.facebook.e.l().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final java.lang.String g(java.lang.Thread thread) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(thread, "thread");
        java.lang.StackTraceElement[] stackTrace = thread.getStackTrace();
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        kotlin.jvm.internal.Intrinsics.c(stackTrace);
        for (java.lang.StackTraceElement stackTraceElement : stackTrace) {
            jSONArray.put(stackTraceElement.toString());
        }
        return jSONArray.toString();
    }

    public static final java.lang.String h(java.lang.Throwable th) {
        java.lang.Throwable th2 = null;
        if (th == null) {
            return null;
        }
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        while (th != null && th != th2) {
            java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (java.lang.StackTraceElement stackTraceElement : stackTrace) {
                jSONArray.put(stackTraceElement.toString());
            }
            th2 = th;
            th = th.getCause();
        }
        return jSONArray.toString();
    }

    public static final boolean i(java.lang.StackTraceElement element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        java.lang.String className = element.getClassName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        if (kotlin.text.StringsKt.J(className, "com.facebook", false, 2, null)) {
            return true;
        }
        java.lang.String className2 = element.getClassName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
        return kotlin.text.StringsKt.J(className2, "com.meta", false, 2, null);
    }

    public static final boolean j(java.lang.Throwable th) {
        if (th == null) {
            return false;
        }
        java.lang.Throwable th2 = null;
        while (th != null && th != th2) {
            java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (java.lang.StackTraceElement stackTraceElement : stackTrace) {
                kotlin.jvm.internal.Intrinsics.c(stackTraceElement);
                if (i(stackTraceElement)) {
                    return true;
                }
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    public static final boolean k(java.lang.Thread thread) {
        java.lang.StackTraceElement[] stackTrace;
        if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
            for (java.lang.StackTraceElement stackTraceElement : stackTrace) {
                kotlin.jvm.internal.Intrinsics.c(stackTraceElement);
                if (i(stackTraceElement)) {
                    java.lang.String className = stackTraceElement.getClassName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                    if (!kotlin.text.StringsKt.J(className, "com.facebook.appevents.codeless", false, 2, null)) {
                        java.lang.String className2 = stackTraceElement.getClassName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                        if (!kotlin.text.StringsKt.J(className2, "com.facebook.appevents.suggestedevents", false, 2, null)) {
                            return true;
                        }
                    }
                    java.lang.String methodName = stackTraceElement.getMethodName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
                    if (kotlin.text.StringsKt.J(methodName, "onClick", false, 2, null)) {
                        continue;
                    } else {
                        java.lang.String methodName2 = stackTraceElement.getMethodName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodName2, "getMethodName(...)");
                        if (kotlin.text.StringsKt.J(methodName2, "onItemClick", false, 2, null)) {
                            continue;
                        } else {
                            java.lang.String methodName3 = stackTraceElement.getMethodName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodName3, "getMethodName(...)");
                            if (!kotlin.text.StringsKt.J(methodName3, "onTouch", false, 2, null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final java.io.File[] l() {
        java.io.File f9 = f();
        if (f9 == null) {
            return new java.io.File[0];
        }
        java.io.File[] listFiles = f9.listFiles(new java.io.FilenameFilter() { // from class: p2.i
            @Override // java.io.FilenameFilter
            public final boolean accept(java.io.File file, java.lang.String str) {
                boolean m9;
                m9 = p2.C3113k.m(file, str);
                return m9;
            }
        });
        return listFiles == null ? new java.io.File[0] : listFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(java.io.File file, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.c(str);
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("^%s[0-9]+.json$", java.util.Arrays.copyOf(new java.lang.Object[]{"anr_log_"}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return new kotlin.text.Regex(format).h(str);
    }

    public static final java.io.File[] n() {
        java.io.File f9 = f();
        if (f9 == null) {
            return new java.io.File[0];
        }
        java.io.File[] listFiles = f9.listFiles(new java.io.FilenameFilter() { // from class: p2.j
            @Override // java.io.FilenameFilter
            public final boolean accept(java.io.File file, java.lang.String str) {
                boolean o9;
                o9 = p2.C3113k.o(file, str);
                return o9;
            }
        });
        return listFiles == null ? new java.io.File[0] : listFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(java.io.File file, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.c(str);
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("^%s[0-9]+.json$", java.util.Arrays.copyOf(new java.lang.Object[]{"analysis_log_"}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return new kotlin.text.Regex(format).h(str);
    }

    public static final java.io.File[] p() {
        java.io.File f9 = f();
        if (f9 == null) {
            return new java.io.File[0];
        }
        java.io.File[] listFiles = f9.listFiles(new java.io.FilenameFilter() { // from class: p2.h
            @Override // java.io.FilenameFilter
            public final boolean accept(java.io.File file, java.lang.String str) {
                boolean q9;
                q9 = p2.C3113k.q(file, str);
                return q9;
            }
        });
        return listFiles == null ? new java.io.File[0] : listFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(java.io.File file, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.c(str);
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("^(%s|%s|%s)[0-9]+.json$", java.util.Arrays.copyOf(new java.lang.Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return new kotlin.text.Regex(format).h(str);
    }

    public static final org.json.JSONObject r(java.lang.String str, boolean z9) {
        java.io.File f9 = f();
        if (f9 != null && str != null) {
            try {
                return new org.json.JSONObject(n2.W.v0(new java.io.FileInputStream(new java.io.File(f9, str))));
            } catch (java.lang.Exception unused) {
                if (z9) {
                    d(str);
                }
            }
        }
        return null;
    }

    public static final void s(java.lang.String str, org.json.JSONArray reports, com.facebook.GraphRequest.b bVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reports, "reports");
        if (reports.length() == 0) {
            return;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put(str, reports.toString());
            org.json.JSONObject C9 = n2.W.C();
            if (C9 != null) {
                java.util.Iterator<java.lang.String> keys = C9.keys();
                while (keys.hasNext()) {
                    java.lang.String next = keys.next();
                    jSONObject.put(next, C9.get(next));
                }
            }
            com.facebook.GraphRequest.c cVar = com.facebook.GraphRequest.f14128n;
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format("%s/instruments", java.util.Arrays.copyOf(new java.lang.Object[]{com.facebook.e.m()}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            cVar.A(null, format, jSONObject, bVar).l();
        } catch (org.json.JSONException unused) {
        }
    }

    public static final void t(java.lang.String str, java.lang.String str2) {
        java.io.File f9 = f();
        if (f9 == null || str == null || str2 == null) {
            return;
        }
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(new java.io.File(f9, str));
            byte[] bytes = str2.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (java.lang.Exception unused) {
        }
    }
}
