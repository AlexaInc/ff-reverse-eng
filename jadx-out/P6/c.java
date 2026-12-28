package P6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final P6.c.a f3341b = new P6.c.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f3342a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(java.util.List responseTypeConverters) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseTypeConverters, "responseTypeConverters");
        this.f3342a = responseTypeConverters;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039 A[Catch: JSONException -> 0x0028, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0028, blocks: (B:8:0x000e, B:9:0x0014, B:11:0x001a, B:15:0x002b, B:17:0x002f, B:19:0x0039), top: B:7:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject a(java.io.InputStream r19, java.lang.String r20, java.lang.String r21) {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 0
            if (r0 != 0) goto La
            return r3
        La:
            if (r1 == 0) goto L34
            r4 = r18
            java.util.List r5 = r4.f3342a     // Catch: org.json.JSONException -> L28
            java.util.Iterator r5 = r5.iterator()     // Catch: org.json.JSONException -> L28
        L14:
            boolean r6 = r5.hasNext()     // Catch: org.json.JSONException -> L28
            if (r6 == 0) goto L2a
            java.lang.Object r6 = r5.next()     // Catch: org.json.JSONException -> L28
            r7 = r6
            P6.b r7 = (P6.b) r7     // Catch: org.json.JSONException -> L28
            boolean r7 = r7.b(r1)     // Catch: org.json.JSONException -> L28
            if (r7 == 0) goto L14
            goto L2b
        L28:
            r0 = move-exception
            goto L49
        L2a:
            r6 = r3
        L2b:
            P6.b r6 = (P6.b) r6     // Catch: org.json.JSONException -> L28
            if (r6 == 0) goto L36
            org.json.JSONObject r1 = r6.a(r0)     // Catch: org.json.JSONException -> L28
            goto L37
        L34:
            r4 = r18
        L36:
            r1 = r3
        L37:
            if (r1 != 0) goto L7f
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L28
            r1.<init>()     // Catch: org.json.JSONException -> L28
            java.lang.String r5 = "root_response"
            r6 = 1
            java.lang.String r0 = L6.b.b(r0, r3, r6, r3)     // Catch: org.json.JSONException -> L28
            r1.put(r5, r0)     // Catch: org.json.JSONException -> L28
            return r1
        L49:
            K6.g r5 = new K6.g
            if (r2 != 0) goto L51
            java.lang.String r1 = "no_path"
            r7 = r1
            goto L52
        L51:
            r7 = r2
        L52:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r3 = 91
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = "] "
            r1.append(r2)
            java.lang.String r0 = r0.getLocalizedMessage()
            r1.append(r0)
            java.lang.String r9 = r1.toString()
            r16 = 1008(0x3f0, float:1.413E-42)
            r17 = 0
            r6 = -2
            r8 = 1
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            throw r5
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P6.c.a(java.io.InputStream, java.lang.String, java.lang.String):org.json.JSONObject");
    }
}
