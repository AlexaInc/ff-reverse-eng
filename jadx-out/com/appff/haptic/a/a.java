package com.appff.haptic.a;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends com.appff.haptic.base.d {

    /* renamed from: a, reason: collision with root package name */
    public static java.util.concurrent.atomic.AtomicInteger f12906a = new java.util.concurrent.atomic.AtomicInteger();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f12907b = "PatternHeImpl";

    /* renamed from: c, reason: collision with root package name */
    private final android.os.Vibrator f12908c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12909d = false;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Class<?> f12910e;

    @android.annotation.SuppressLint({"PrivateApi"})
    public a(android.content.Context context) {
        this.f12908c = (android.os.Vibrator) context.getSystemService("vibrator");
        try {
            this.f12910e = java.lang.Class.forName("android.os.RichTapVibrationEffect");
        } catch (java.lang.ClassNotFoundException unused) {
            android.util.Log.i(f12907b, "failed to reflect class: ...VibrationEffect!");
        }
        if (this.f12910e == null) {
            try {
                this.f12910e = java.lang.Class.forName("android.os.VibrationEffect");
            } catch (java.lang.ClassNotFoundException unused2) {
                android.util.Log.i(f12907b, "failed to reflect class: \"android.os.VibrationEffect\"!");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f12907b, "haven't get type value");
     */
    @Override // com.appff.haptic.base.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.a.a.a(java.lang.String):int");
    }

    @Override // com.appff.haptic.base.d
    public void b(int i9) {
        a(i9, -1, -1);
    }

    @Override // com.appff.haptic.base.d
    public void c(int i9) {
        a(-1, i9, -1);
    }

    private boolean c(int i9, int i10, int i11) {
        return i9 >= i10 && i9 <= i11;
    }

    @Override // com.appff.haptic.base.d
    public void a() {
        a(0, 0, 0);
    }

    @Override // com.appff.haptic.base.d
    public void b(int i9, int i10) {
        int[] a9 = new com.appff.haptic.a.g(com.appff.haptic.base.Utils.TRANSIENT_EVENT, 0, 0, i9, i10).a();
        try {
            if (android.os.Build.VERSION.SDK_INT < 26) {
                android.util.Log.e(f12907b, "The system is low than 26,does not support rt!!");
                return;
            }
            java.lang.Class<?> cls = this.f12910e;
            java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
            this.f12908c.vibrate(com.appff.haptic.a.j.a(cls.getMethod("createPatternHeWithParam", int[].class, cls2, cls2, cls2, cls2).invoke(null, a9, 1, 0, java.lang.Integer.valueOf(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE), 0)));
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            android.util.Log.w(f12907b, "The system doesn't integrate rt software");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0123, code lost:
    
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0124, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014a, code lost:
    
        r21 = r0;
        r30 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0254, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f12907b, "intensity or frequency must between 0 and 100");
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x025a, code lost:
    
        r13 = r24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.appff.haptic.a.e[] c(java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.a.a.c(java.lang.String):com.appff.haptic.a.e[]");
    }

    @Override // com.appff.haptic.base.d
    public void a(int i9) {
        a(-1, -1, i9);
    }

    @Override // com.appff.haptic.base.d
    public void b(java.io.File file, int i9, int i10, int i11, int i12) {
        if (com.appff.haptic.base.Utils.validatePath(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            android.util.Log.d(f12907b, "looper:" + i9 + " interval:" + i10 + " amplitude:" + i11 + " freq:" + i12);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            try {
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file)));
                while (true) {
                    java.lang.String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else {
                        sb.append(readLine);
                    }
                }
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
            b(sb.toString(), i9, i10, i11, i12);
        }
    }

    @Override // com.appff.haptic.base.d
    public void a(int i9, int i10, int i11) {
        try {
            if (android.os.Build.VERSION.SDK_INT < 26) {
                android.util.Log.e(f12907b, "The system apk is low than 26,does not support rt!!");
                return;
            }
            java.lang.Class<?> cls = this.f12910e;
            java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
            this.f12908c.vibrate(com.appff.haptic.a.j.a(cls.getMethod("createPatternHeParameter", cls2, cls2, cls2).invoke(null, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11))));
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            android.util.Log.w(f12907b, "The system doesn't integrate rt software");
        }
    }

    @Override // com.appff.haptic.base.d
    public void b(java.lang.String str, int i9, int i10, int i11, int i12) {
        android.os.VibrationEffect createWaveform;
        int i13;
        java.lang.String str2;
        if (this.f12908c == null) {
            str2 = "Please call the init method";
        } else {
            android.util.Log.d(f12907b, "play new he api, applyPatternHeWithStringOn No FF");
            if (i9 >= 1) {
                try {
                    org.json.JSONArray jSONArray = new org.json.JSONObject(str).getJSONArray(com.appff.haptic.base.Utils.PATTERN_KEY_PATTERN);
                    int min = java.lang.Math.min(jSONArray.length(), 16);
                    int i14 = min * 2;
                    long[] jArr = new long[i14];
                    int[] iArr = new int[i14];
                    java.util.Arrays.fill(iArr, 0);
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        if (i15 >= min) {
                            break;
                        }
                        org.json.JSONObject jSONObject = jSONArray.getJSONObject(i15).getJSONObject(com.appff.haptic.base.Utils.EVENT_KEY_EVENT);
                        java.lang.String string = jSONObject.getString(com.appff.haptic.base.Utils.EVENT_KEY_HE_TYPE);
                        org.json.JSONArray jSONArray2 = jSONArray;
                        int i18 = min;
                        if (!android.text.TextUtils.equals(com.appff.haptic.base.Utils.EVENT_TYPE_HE_CONTINUOUS_NAME, string)) {
                            i13 = i15;
                            if (!android.text.TextUtils.equals(com.appff.haptic.base.Utils.EVENT_TYPE_HE_TRANSIENT_NAME, string)) {
                                android.util.Log.e(f12907b, "haven't get type value");
                                break;
                            }
                            int i19 = i13 * 2;
                            long j9 = (jSONObject.getInt(com.appff.haptic.base.Utils.EVENT_KEY_RELATIVE_TIME) - i16) - i17;
                            jArr[i19] = j9;
                            if (j9 < 0) {
                                jArr[i19] = 50;
                            }
                            iArr[i19] = 0;
                            org.json.JSONObject jSONObject2 = jSONObject.getJSONObject(com.appff.haptic.base.Utils.EVENT_KEY_HE_PARAMETERS);
                            int i20 = jSONObject2.getInt(com.appff.haptic.base.Utils.EVENT_KEY_HE_INTENSITY);
                            int a9 = com.appff.haptic.base.d.a(i20, jSONObject2.getInt(com.appff.haptic.base.Utils.EVENT_KEY_HE_FREQUENCY));
                            int i21 = i19 + 1;
                            jArr[i21] = a9;
                            iArr[i21] = java.lang.Math.max(1, java.lang.Math.min((int) (((i11 * 1.0d) * i20) / 100.0d), com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
                            i17 = a9;
                            i16 = jSONObject.getInt(com.appff.haptic.base.Utils.EVENT_KEY_RELATIVE_TIME);
                        } else {
                            int i22 = i15 * 2;
                            long j10 = (jSONObject.getInt(com.appff.haptic.base.Utils.EVENT_KEY_RELATIVE_TIME) - i16) - i17;
                            jArr[i22] = j10;
                            if (j10 < 0) {
                                jArr[i22] = 50;
                            }
                            iArr[i22] = 0;
                            int i23 = jSONObject.getInt(com.appff.haptic.base.Utils.EVENT_KEY_DURATION);
                            if (i23 > 50 && i23 < 100) {
                                i23 = 50;
                            } else if (i23 > 100) {
                                i23 -= 50;
                            }
                            int i24 = i22 + 1;
                            jArr[i24] = i23;
                            org.json.JSONObject jSONObject3 = jSONObject.getJSONObject(com.appff.haptic.base.Utils.EVENT_KEY_HE_PARAMETERS);
                            org.json.JSONArray jSONArray3 = jSONObject3.getJSONArray(com.appff.haptic.base.Utils.EVENT_KEY_HE_CURVE);
                            i13 = i15;
                            int i25 = i23;
                            int max = java.lang.Math.max(java.lang.Math.min((int) (jSONArray3.getJSONObject(1).getDouble(com.appff.haptic.base.Utils.EVENT_KEY_HE_INTENSITY) * 255.0d), com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE), java.lang.Math.min((int) (jSONArray3.getJSONObject(2).getDouble(com.appff.haptic.base.Utils.EVENT_KEY_HE_INTENSITY) * 255.0d), com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
                            int i26 = jSONObject3.getInt(com.appff.haptic.base.Utils.EVENT_KEY_HE_INTENSITY);
                            int i27 = jSONObject3.getInt(com.appff.haptic.base.Utils.EVENT_KEY_HE_FREQUENCY);
                            int max2 = java.lang.Math.max(1, (int) (((max * (i26 / 100.0d)) * i11) / 255.0d));
                            if (i27 < 30) {
                                max2 = 0;
                            }
                            iArr[i24] = max2;
                            i16 = jSONObject.getInt(com.appff.haptic.base.Utils.EVENT_KEY_RELATIVE_TIME);
                            i17 = i25;
                        }
                        i15 = i13 + 1;
                        jSONArray = jSONArray2;
                        min = i18;
                    }
                    android.util.Log.d(f12907b, "times:" + java.util.Arrays.toString(jArr));
                    int i28 = 0;
                    for (int i29 = 0; i29 < i14; i29++) {
                        i28 = (int) (i28 + jArr[i29]);
                    }
                    if (i28 > 30000) {
                        android.util.Log.e(f12907b, "Pattern's duration is less than 30000");
                        return;
                    } else {
                        if (android.os.Build.VERSION.SDK_INT >= 26) {
                            android.os.Vibrator vibrator = this.f12908c;
                            createWaveform = android.os.VibrationEffect.createWaveform(jArr, iArr, -1);
                            vibrator.vibrate(createWaveform);
                            return;
                        }
                        this.f12908c.vibrate(jArr, -1);
                        return;
                    }
                } catch (java.lang.Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            }
            str2 = "The minimum count of loop pattern is 1";
        }
        android.util.Log.e(f12907b, str2);
    }

    private boolean b(int i9, int i10, int i11) {
        java.lang.String str;
        if (i9 >= 22) {
            if (i9 == 22) {
                if (i11 != 1) {
                    str = "rt version is " + java.lang.String.format("%x", java.lang.Integer.valueOf(i9)) + " can not support he version: " + i11;
                }
            } else if (i9 == 23 && i11 != 1 && i11 != 2) {
                return false;
            }
            return true;
        }
        str = "can not support he in rt version:" + java.lang.String.format("%x02", java.lang.Integer.valueOf(i9));
        android.util.Log.e(f12907b, str);
        return false;
    }

    @Override // com.appff.haptic.base.d
    public void a(java.io.File file, int i9, int i10, int i11, int i12) {
        if (com.appff.haptic.base.Utils.validatePath(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            android.util.Log.d(f12907b, "looper:" + i9 + " interval:" + i10 + " amplitude:" + i11 + " freq:" + i12);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            try {
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file)));
                while (true) {
                    java.lang.String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else {
                        sb.append(readLine);
                    }
                }
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
            a(sb.toString(), i9, i10, i11, i12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01da, code lost:
    
        r0 = "intensity or frequency must between 0 and 100";
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0093, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f12907b, "relativeTime must between 0 and 50000");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0098, code lost:
    
        r20 = r7;
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0110, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f12907b, r0);
        r12 = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int[] b(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.a.a.b(java.lang.String):int[]");
    }

    @Override // com.appff.haptic.base.d
    public void a(java.lang.String str, int i9, int i10, int i11, int i12) {
        int i13;
        java.lang.String str2;
        java.lang.String str3;
        if (this.f12908c == null) {
            str3 = "Please call the init method";
        } else {
            android.util.Log.d(f12907b, "play new he api applyPatternHeWithString(String patternString, int loop,int interval,int amplitude,int freq)");
            if (i9 >= 1) {
                try {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                    boolean isNonFFVersionInFramework = com.appff.haptic.base.Utils.isNonFFVersionInFramework();
                    if (isNonFFVersionInFramework) {
                        i13 = 0;
                    } else {
                        i13 = jSONObject.getJSONObject(com.appff.haptic.base.Utils.HE_META_DATA_KEY).getInt(com.appff.haptic.base.Utils.HE_VERSION_KEY);
                        int majorVersion = com.appff.haptic.base.Utils.getMajorVersion();
                        if (!b(majorVersion, com.appff.haptic.base.Utils.getMinorVersion(), i13)) {
                            str2 = "rt version check failed, MajorVersion:" + java.lang.String.format("%x02", java.lang.Integer.valueOf(majorVersion)) + " heVersion:" + i13;
                            android.util.Log.e(f12907b, str2);
                            return;
                        }
                    }
                    java.lang.Class<?> cls = java.lang.Integer.TYPE;
                    if (i13 == 1) {
                        int[] b9 = b(str);
                        if (b9 == null) {
                            str2 = "serialize he failed!! ,heVersion:" + i13;
                            android.util.Log.e(f12907b, str2);
                            return;
                        }
                        int length = b9.length;
                        try {
                            if (android.os.Build.VERSION.SDK_INT < 26) {
                                android.util.Log.e(f12907b, "The system is low than 26,does not support rt!!");
                                return;
                            }
                            java.lang.reflect.Method method = this.f12910e.getMethod("createPatternHeWithParam", int[].class, cls, cls, cls, cls);
                            if (!isNonFFVersionInFramework) {
                                int[] iArr = new int[length + 1];
                                iArr[0] = i13;
                                java.lang.System.arraycopy(b9, 0, iArr, 1, b9.length);
                                b9 = iArr;
                            }
                            this.f12908c.vibrate(com.appff.haptic.a.j.a(method.invoke(null, b9, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11), java.lang.Integer.valueOf(i12))));
                            return;
                        } catch (java.lang.Exception e9) {
                            e9.printStackTrace();
                            android.util.Log.w(f12907b, "for createPatternHe, The system doesn't integrate rt software");
                            return;
                        }
                    }
                    if (i13 != 2) {
                        android.util.Log.e(f12907b, "unsupport he version heVersion:" + i13);
                        return;
                    }
                    com.appff.haptic.a.e[] c9 = c(str);
                    if (c9 == null || c9.length == 0) {
                        str2 = "serialize he failed!!, heVersion:" + i13;
                        android.util.Log.e(f12907b, str2);
                        return;
                    }
                    int[] a9 = a(2, i13, c9.length, android.os.Process.myPid(), f12906a.getAndIncrement(), 0, c9);
                    try {
                        if (android.os.Build.VERSION.SDK_INT >= 26) {
                            this.f12908c.vibrate(com.appff.haptic.a.j.a(this.f12910e.getMethod("createPatternHeWithParam", int[].class, cls, cls, cls, cls).invoke(null, a9, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11), java.lang.Integer.valueOf(i12))));
                        } else {
                            android.util.Log.e(f12907b, "The system is low than 26,does not support rt!!");
                        }
                        return;
                    } catch (java.lang.Exception e10) {
                        e10.printStackTrace();
                        android.util.Log.w(f12907b, "for createPatternHe, The system doesn't integrate rt software");
                        return;
                    }
                } catch (java.lang.Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            str3 = "The minimum count of loop pattern is 1";
        }
        android.util.Log.e(f12907b, str3);
    }

    int[] a(int i9, int i10, int i11, int i12, int i13, int i14, com.appff.haptic.a.e[] eVarArr) {
        int i15 = 0;
        for (com.appff.haptic.a.e eVar : eVarArr) {
            i15 += eVar.b();
        }
        int i16 = 5;
        int[] iArr = new int[i15 + 5];
        java.util.Arrays.fill(iArr, 0);
        iArr[0] = i9;
        iArr[1] = i10;
        iArr[2] = i12;
        iArr[3] = i13;
        int i17 = (i11 & 65535) | iArr[4];
        iArr[4] = i17;
        iArr[4] = i17 | ((eVarArr.length << 16) & (-65536));
        for (com.appff.haptic.a.e eVar2 : eVarArr) {
            int[] a9 = eVar2.a(i14);
            java.lang.System.arraycopy(a9, 0, iArr, i16, a9.length);
            i16 += a9.length;
            i14++;
        }
        return iArr;
    }
}
