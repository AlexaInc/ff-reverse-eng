package w5;

/* renamed from: w5.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C3375g {

    /* renamed from: b, reason: collision with root package name */
    private static final java.nio.charset.Charset f31910b = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.FileStore f31911a;

    /* renamed from: w5.g$a */
    class a extends org.json.JSONObject {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f31912a;

        a(java.lang.String str) {
            this.f31912a = str;
            put("userId", str);
        }
    }

    public C3375g(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        this.f31911a = fileStore;
    }

    private static java.util.Map e(java.lang.String str) {
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.Iterator<java.lang.String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            java.lang.String next = keys.next();
            hashMap.put(next, p(jSONObject, next));
        }
        return hashMap;
    }

    private static java.util.List f(java.lang.String str) {
        org.json.JSONArray jSONArray = new org.json.JSONObject(str).getJSONArray("rolloutsState");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            java.lang.String string = jSONArray.getString(i9);
            try {
                arrayList.add(w5.j.a(string));
            } catch (java.lang.Exception e9) {
                s5.f.f().l("Failed de-serializing rollouts state. " + string, e9);
            }
        }
        return arrayList;
    }

    private java.lang.String g(java.lang.String str) {
        return p(new org.json.JSONObject(str), "userId");
    }

    private static java.lang.String h(java.util.Map map) {
        return new org.json.JSONObject(map).toString();
    }

    private static java.lang.String l(java.util.List list) {
        java.util.HashMap hashMap = new java.util.HashMap();
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        for (int i9 = 0; i9 < list.size(); i9++) {
            try {
                jSONArray.put(new org.json.JSONObject(w5.j.f31938a.encode(list.get(i9))));
            } catch (org.json.JSONException e9) {
                s5.f.f().l("Exception parsing rollout assignment!", e9);
            }
        }
        hashMap.put("rolloutsState", jSONArray);
        return new org.json.JSONObject(hashMap).toString();
    }

    private static void m(java.io.File file) {
        if (file.exists() && file.delete()) {
            s5.f.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    private static void n(java.io.File file, java.lang.String str) {
        if (file.exists() && file.delete()) {
            s5.f.f().g(java.lang.String.format("Deleted corrupt file: %s\nReason: %s", file.getAbsolutePath(), str));
        }
    }

    private static java.lang.String o(java.lang.String str) {
        return new w5.C3375g.a(str).toString();
    }

    private static java.lang.String p(org.json.JSONObject jSONObject, java.lang.String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public java.io.File a(java.lang.String str) {
        return this.f31911a.q(str, "internal-keys");
    }

    public java.io.File b(java.lang.String str) {
        return this.f31911a.q(str, "keys");
    }

    public java.io.File c(java.lang.String str) {
        return this.f31911a.q(str, "rollouts-state");
    }

    public java.io.File d(java.lang.String str) {
        return this.f31911a.q(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [long] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    java.util.Map i(java.lang.String str, boolean z9) {
        java.lang.Throwable th;
        java.io.FileInputStream fileInputStream;
        java.lang.Exception e9;
        java.io.File a9 = z9 ? a(str) : b(str);
        if (a9.exists()) {
            ?? length = a9.length();
            if (length != 0) {
                try {
                    try {
                        fileInputStream = new java.io.FileInputStream(a9);
                        try {
                            java.util.Map e10 = e(com.google.firebase.crashlytics.internal.common.AbstractC1843h.B(fileInputStream));
                            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream, "Failed to close user metadata file.");
                            return e10;
                        } catch (java.lang.Exception e11) {
                            e9 = e11;
                            s5.f.f().l("Error deserializing user metadata.", e9);
                            m(a9);
                            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream, "Failed to close user metadata file.");
                            return java.util.Collections.EMPTY_MAP;
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(length, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (java.lang.Exception e12) {
                    fileInputStream = null;
                    e9 = e12;
                } catch (java.lang.Throwable th3) {
                    length = 0;
                    th = th3;
                    com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(length, "Failed to close user metadata file.");
                    throw th;
                }
            }
        }
        n(a9, "The file has a length of zero for session: " + str);
        return java.util.Collections.EMPTY_MAP;
    }

    public java.util.List j(java.lang.String str) {
        java.io.FileInputStream fileInputStream;
        java.io.File c9 = c(str);
        if (!c9.exists() || c9.length() == 0) {
            n(c9, "The file has a length of zero for session: " + str);
            return java.util.Collections.EMPTY_LIST;
        }
        java.io.FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new java.io.FileInputStream(c9);
            } catch (java.lang.Exception e9) {
                e = e9;
            }
        } catch (java.lang.Throwable th) {
            th = th;
        }
        try {
            java.util.List f9 = f(com.google.firebase.crashlytics.internal.common.AbstractC1843h.B(fileInputStream));
            s5.f.f().b("Loaded rollouts state:\n" + f9 + "\nfor session " + str);
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream, "Failed to close rollouts state file.");
            return f9;
        } catch (java.lang.Exception e10) {
            e = e10;
            fileInputStream2 = fileInputStream;
            s5.f.f().l("Error deserializing rollouts state.", e);
            m(c9);
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream2, "Failed to close rollouts state file.");
            return java.util.Collections.EMPTY_LIST;
        } catch (java.lang.Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    public java.lang.String k(java.lang.String str) {
        java.io.FileInputStream fileInputStream;
        java.io.File d9 = d(str);
        java.io.FileInputStream fileInputStream2 = null;
        if (!d9.exists() || d9.length() == 0) {
            s5.f.f().b("No userId set for session " + str);
            m(d9);
            return null;
        }
        try {
            fileInputStream = new java.io.FileInputStream(d9);
            try {
                try {
                    java.lang.String g9 = g(com.google.firebase.crashlytics.internal.common.AbstractC1843h.B(fileInputStream));
                    s5.f.f().b("Loaded userId " + g9 + " for session " + str);
                    com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream, "Failed to close user metadata file.");
                    return g9;
                } catch (java.lang.Exception e9) {
                    e = e9;
                    s5.f.f().l("Error deserializing user metadata.", e);
                    m(d9);
                    com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (java.lang.Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (java.lang.Exception e10) {
            e = e10;
            fileInputStream = null;
        } catch (java.lang.Throwable th2) {
            th = th2;
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public void q(java.lang.String str, java.util.Map map) {
        r(str, map, false);
    }

    public void r(java.lang.String str, java.util.Map map, boolean z9) {
        java.lang.String h9;
        java.io.BufferedWriter bufferedWriter;
        java.io.File a9 = z9 ? a(str) : b(str);
        java.io.BufferedWriter bufferedWriter2 = null;
        try {
            try {
                h9 = h(map);
                bufferedWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(a9), f31910b));
            } catch (java.lang.Throwable th) {
                th = th;
            }
        } catch (java.lang.Exception e9) {
            e = e9;
        }
        try {
            bufferedWriter.write(h9);
            bufferedWriter.flush();
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter, "Failed to close key/value metadata file.");
        } catch (java.lang.Exception e10) {
            e = e10;
            bufferedWriter2 = bufferedWriter;
            s5.f.f().l("Error serializing key/value metadata.", e);
            m(a9);
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter2, "Failed to close key/value metadata file.");
        } catch (java.lang.Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    public void s(java.lang.String str, java.util.List list) {
        java.lang.Throwable th;
        java.io.BufferedWriter bufferedWriter;
        java.lang.Exception e9;
        java.io.File c9 = c(str);
        ?? isEmpty = list.isEmpty();
        if (isEmpty != 0) {
            n(c9, "Rollout state is empty for session: " + str);
            return;
        }
        try {
            try {
                java.lang.String l9 = l(list);
                bufferedWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(c9), f31910b));
                try {
                    bufferedWriter.write(l9);
                    bufferedWriter.flush();
                    com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter, "Failed to close rollouts state file.");
                } catch (java.lang.Exception e10) {
                    e9 = e10;
                    s5.f.f().l("Error serializing rollouts state.", e9);
                    m(c9);
                    com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter, "Failed to close rollouts state file.");
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(isEmpty, "Failed to close rollouts state file.");
                throw th;
            }
        } catch (java.lang.Exception e11) {
            bufferedWriter = null;
            e9 = e11;
        } catch (java.lang.Throwable th3) {
            isEmpty = 0;
            th = th3;
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(isEmpty, "Failed to close rollouts state file.");
            throw th;
        }
    }

    public void t(java.lang.String str, java.lang.String str2) {
        java.lang.String o9;
        java.io.BufferedWriter bufferedWriter;
        java.io.File d9 = d(str);
        java.io.BufferedWriter bufferedWriter2 = null;
        try {
            try {
                o9 = o(str2);
                bufferedWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(d9), f31910b));
            } catch (java.lang.Exception e9) {
                e = e9;
            }
        } catch (java.lang.Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(o9);
            bufferedWriter.flush();
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter, "Failed to close user metadata file.");
        } catch (java.lang.Exception e10) {
            e = e10;
            bufferedWriter2 = bufferedWriter;
            s5.f.f().l("Error serializing user metadata.", e);
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter2, "Failed to close user metadata file.");
        } catch (java.lang.Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(bufferedWriter2, "Failed to close user metadata file.");
            throw th;
        }
    }
}
