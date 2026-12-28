package com.facebook;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final com.facebook.i.a f14253c = new com.facebook.i.a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f14254d = com.facebook.i.class.getSimpleName();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14255a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.SharedPreferences f14256b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final java.util.Date b(android.os.Bundle bundle, java.lang.String str) {
            if (bundle == null) {
                return null;
            }
            long j9 = bundle.getLong(str, Long.MIN_VALUE);
            if (j9 == Long.MIN_VALUE) {
                return null;
            }
            return new java.util.Date(j9);
        }

        public final java.lang.String a(android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            return bundle.getString("com.facebook.TokenCachingStrategy.ApplicationId");
        }

        public final java.util.Date c(android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            return b(bundle, "com.facebook.TokenCachingStrategy.ExpirationDate");
        }

        public final java.util.Date d(android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            return b(bundle, "com.facebook.TokenCachingStrategy.LastRefreshDate");
        }

        public final R1.EnumC0610c e(android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            return bundle.containsKey("com.facebook.TokenCachingStrategy.AccessTokenSource") ? (R1.EnumC0610c) bundle.getSerializable("com.facebook.TokenCachingStrategy.AccessTokenSource") : bundle.getBoolean("com.facebook.TokenCachingStrategy.IsSSO") ? R1.EnumC0610c.f3755c : R1.EnumC0610c.f3758f;
        }

        public final java.lang.String f(android.os.Bundle bundle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            return bundle.getString("com.facebook.TokenCachingStrategy.Token");
        }

        public final boolean g(android.os.Bundle bundle) {
            java.lang.String string;
            return (bundle == null || (string = bundle.getString("com.facebook.TokenCachingStrategy.Token")) == null || string.length() == 0 || bundle.getLong("com.facebook.TokenCachingStrategy.ExpirationDate", 0L) == 0) ? false : true;
        }

        private a() {
        }
    }

    public i(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        str = (str == null || str.length() == 0) ? "com.facebook.SharedPreferencesTokenCachingStrategy.DEFAULT_KEY" : str;
        this.f14255a = str;
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.SharedPreferences sharedPreferences = (applicationContext != null ? applicationContext : context).getSharedPreferences(str, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f14256b = sharedPreferences;
    }

    private final void b(java.lang.String str, android.os.Bundle bundle) {
        java.lang.String str2;
        java.lang.String string;
        java.lang.String string2 = this.f14256b.getString(str, "{}");
        if (string2 == null) {
            throw new java.lang.IllegalStateException("Required value was null.");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "checkNotNull(...)");
        org.json.JSONObject jSONObject = new org.json.JSONObject(string2);
        java.lang.String string3 = jSONObject.getString("valueType");
        if (string3 != null) {
            int i9 = 0;
            switch (string3.hashCode()) {
                case -1573317553:
                    if (string3.equals("stringList")) {
                        org.json.JSONArray jSONArray = jSONObject.getJSONArray("value");
                        int length = jSONArray.length();
                        java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList<>(length);
                        while (i9 < length) {
                            java.lang.Object obj = jSONArray.get(i9);
                            if (obj == org.json.JSONObject.NULL) {
                                str2 = null;
                            } else {
                                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                                str2 = (java.lang.String) obj;
                            }
                            arrayList.add(i9, str2);
                            i9++;
                        }
                        bundle.putStringArrayList(str, arrayList);
                        return;
                    }
                    return;
                case -1383386164:
                    if (string3.equals("bool[]")) {
                        org.json.JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        boolean[] zArr = new boolean[length2];
                        while (i9 < length2) {
                            zArr[i9] = jSONArray2.getBoolean(i9);
                            i9++;
                        }
                        bundle.putBooleanArray(str, zArr);
                        return;
                    }
                    return;
                case -1374008726:
                    if (string3.equals("byte[]")) {
                        org.json.JSONArray jSONArray3 = jSONObject.getJSONArray("value");
                        int length3 = jSONArray3.length();
                        byte[] bArr = new byte[length3];
                        while (i9 < length3) {
                            bArr[i9] = (byte) jSONArray3.getInt(i9);
                            i9++;
                        }
                        bundle.putByteArray(str, bArr);
                        return;
                    }
                    return;
                case -1361632968:
                    if (string3.equals("char[]")) {
                        org.json.JSONArray jSONArray4 = jSONObject.getJSONArray("value");
                        int length4 = jSONArray4.length();
                        char[] cArr = new char[length4];
                        for (int i10 = 0; i10 < length4; i10++) {
                            java.lang.String string4 = jSONArray4.getString(i10);
                            if (string4 != null && string4.length() == 1) {
                                cArr[i10] = string4.charAt(0);
                            }
                        }
                        bundle.putCharArray(str, cArr);
                        return;
                    }
                    return;
                case -1325958191:
                    if (string3.equals("double")) {
                        bundle.putDouble(str, jSONObject.getDouble("value"));
                        return;
                    }
                    return;
                case -1097129250:
                    if (string3.equals("long[]")) {
                        org.json.JSONArray jSONArray5 = jSONObject.getJSONArray("value");
                        int length5 = jSONArray5.length();
                        long[] jArr = new long[length5];
                        while (i9 < length5) {
                            jArr[i9] = jSONArray5.getLong(i9);
                            i9++;
                        }
                        bundle.putLongArray(str, jArr);
                        return;
                    }
                    return;
                case -891985903:
                    if (string3.equals("string")) {
                        bundle.putString(str, jSONObject.getString("value"));
                        return;
                    }
                    return;
                case -766441794:
                    if (string3.equals("float[]")) {
                        org.json.JSONArray jSONArray6 = jSONObject.getJSONArray("value");
                        int length6 = jSONArray6.length();
                        float[] fArr = new float[length6];
                        while (i9 < length6) {
                            fArr[i9] = (float) jSONArray6.getDouble(i9);
                            i9++;
                        }
                        bundle.putFloatArray(str, fArr);
                        return;
                    }
                    return;
                case 104431:
                    if (string3.equals("int")) {
                        bundle.putInt(str, jSONObject.getInt("value"));
                        return;
                    }
                    return;
                case 3029738:
                    if (string3.equals("bool")) {
                        bundle.putBoolean(str, jSONObject.getBoolean("value"));
                        return;
                    }
                    return;
                case 3039496:
                    if (string3.equals("byte")) {
                        bundle.putByte(str, (byte) jSONObject.getInt("value"));
                        return;
                    }
                    return;
                case 3052374:
                    if (string3.equals("char") && (string = jSONObject.getString("value")) != null && string.length() == 1) {
                        bundle.putChar(str, string.charAt(0));
                        return;
                    }
                    return;
                case 3118337:
                    if (string3.equals("enum")) {
                        try {
                            java.lang.Class<?> cls = java.lang.Class.forName(jSONObject.getString("enumType"));
                            kotlin.jvm.internal.Intrinsics.d(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
                            bundle.putSerializable(str, java.lang.Enum.valueOf(cls, jSONObject.getString("value")));
                            return;
                        } catch (java.lang.ClassNotFoundException | java.lang.IllegalArgumentException unused) {
                            return;
                        }
                    }
                    return;
                case 3327612:
                    if (string3.equals("long")) {
                        bundle.putLong(str, jSONObject.getLong("value"));
                        return;
                    }
                    return;
                case 97526364:
                    if (string3.equals("float")) {
                        bundle.putFloat(str, (float) jSONObject.getDouble("value"));
                        return;
                    }
                    return;
                case 100361105:
                    if (string3.equals("int[]")) {
                        org.json.JSONArray jSONArray7 = jSONObject.getJSONArray("value");
                        int length7 = jSONArray7.length();
                        int[] iArr = new int[length7];
                        while (i9 < length7) {
                            iArr[i9] = jSONArray7.getInt(i9);
                            i9++;
                        }
                        bundle.putIntArray(str, iArr);
                        return;
                    }
                    return;
                case 109413500:
                    if (string3.equals("short")) {
                        bundle.putShort(str, (short) jSONObject.getInt("value"));
                        return;
                    }
                    return;
                case 1359468275:
                    if (string3.equals("double[]")) {
                        org.json.JSONArray jSONArray8 = jSONObject.getJSONArray("value");
                        int length8 = jSONArray8.length();
                        double[] dArr = new double[length8];
                        while (i9 < length8) {
                            dArr[i9] = jSONArray8.getDouble(i9);
                            i9++;
                        }
                        bundle.putDoubleArray(str, dArr);
                        return;
                    }
                    return;
                case 2067161310:
                    if (string3.equals("short[]")) {
                        org.json.JSONArray jSONArray9 = jSONObject.getJSONArray("value");
                        int length9 = jSONArray9.length();
                        short[] sArr = new short[length9];
                        while (i9 < length9) {
                            sArr[i9] = (short) jSONArray9.getInt(i9);
                            i9++;
                        }
                        bundle.putShortArray(str, sArr);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public final void a() {
        this.f14256b.edit().clear().apply();
    }

    public final android.os.Bundle c() {
        android.os.Bundle bundle = new android.os.Bundle();
        for (java.lang.String str : this.f14256b.getAll().keySet()) {
            try {
                kotlin.jvm.internal.Intrinsics.c(str);
                b(str, bundle);
            } catch (org.json.JSONException e9) {
                n2.C2981H.a aVar = n2.C2981H.f29405e;
                R1.B b9 = R1.B.f3733d;
                java.lang.String TAG = f14254d;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                aVar.a(b9, 5, TAG, "Error reading cached value for key: '" + str + "' -- " + e9);
                return null;
            }
        }
        return bundle;
    }

    public /* synthetic */ i(android.content.Context context, java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? null : str);
    }
}
