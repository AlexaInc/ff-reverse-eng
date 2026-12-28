package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        int f2322a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2323b;

        a() {
        }
    }

    private static void a(java.util.ArrayList arrayList, char c9, float[] fArr) {
        arrayList.add(new M.d.b(c9, fArr));
    }

    public static boolean b(M.d.b[] bVarArr, M.d.b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i9 = 0; i9 < bVarArr.length; i9++) {
            if (bVarArr[i9].f2324a != bVarArr2[i9].f2324a || bVarArr[i9].f2325b.length != bVarArr2[i9].f2325b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i9, int i10) {
        if (i9 > i10) {
            throw new java.lang.IllegalArgumentException();
        }
        int length = fArr.length;
        if (i9 < 0 || i9 > length) {
            throw new java.lang.ArrayIndexOutOfBoundsException();
        }
        int i11 = i10 - i9;
        int min = java.lang.Math.min(i11, length - i9);
        float[] fArr2 = new float[i11];
        java.lang.System.arraycopy(fArr, i9, fArr2, 0, min);
        return fArr2;
    }

    public static M.d.b[] d(java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i9 = 1;
        int i10 = 0;
        while (i9 < str.length()) {
            int i11 = i(str, i9);
            java.lang.String trim = str.substring(i10, i11).trim();
            if (!trim.isEmpty()) {
                a(arrayList, trim.charAt(0), h(trim));
            }
            i10 = i11;
            i9 = i11 + 1;
        }
        if (i9 - i10 == 1 && i10 < str.length()) {
            a(arrayList, str.charAt(i10), new float[0]);
        }
        return (M.d.b[]) arrayList.toArray(new M.d.b[0]);
    }

    public static android.graphics.Path e(java.lang.String str) {
        android.graphics.Path path = new android.graphics.Path();
        try {
            M.d.b.i(d(str), path);
            return path;
        } catch (java.lang.RuntimeException e9) {
            throw new java.lang.RuntimeException("Error in parsing " + str, e9);
        }
    }

    public static M.d.b[] f(M.d.b[] bVarArr) {
        M.d.b[] bVarArr2 = new M.d.b[bVarArr.length];
        for (int i9 = 0; i9 < bVarArr.length; i9++) {
            bVarArr2[i9] = new M.d.b(bVarArr[i9]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039 A[LOOP:0: B:2:0x0007->B:14:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void g(java.lang.String r8, int r9, M.d.a r10) {
        /*
            r0 = 0
            r10.f2323b = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3c
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L29
            r6 = 69
            if (r5 == r6) goto L35
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L35
            switch(r5) {
                case 44: goto L29;
                case 45: goto L2c;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L33
        L22:
            if (r3 != 0) goto L27
            r2 = 0
            r3 = 1
            goto L36
        L27:
            r10.f2323b = r7
        L29:
            r2 = 0
            r4 = 1
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.f2323b = r7
            goto L29
        L33:
            r2 = 0
            goto L36
        L35:
            r2 = 1
        L36:
            if (r4 == 0) goto L39
            goto L3c
        L39:
            int r1 = r1 + 1
            goto L7
        L3c:
            r10.f2322a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M.d.g(java.lang.String, int, M.d$a):void");
    }

    private static float[] h(java.lang.String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            M.d.a aVar = new M.d.a();
            int length = str.length();
            int i9 = 1;
            int i10 = 0;
            while (i9 < length) {
                g(str, i9, aVar);
                int i11 = aVar.f2322a;
                if (i9 < i11) {
                    fArr[i10] = java.lang.Float.parseFloat(str.substring(i9, i11));
                    i10++;
                }
                i9 = aVar.f2323b ? i11 : i11 + 1;
            }
            return c(fArr, 0, i10);
        } catch (java.lang.NumberFormatException e9) {
            throw new java.lang.RuntimeException("error in parsing \"" + str + "\"", e9);
        }
    }

    private static int i(java.lang.String str, int i9) {
        while (i9 < str.length()) {
            char charAt = str.charAt(i9);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                break;
            }
            i9++;
        }
        return i9;
    }

    public static void j(M.d.b[] bVarArr, android.graphics.Path path) {
        float[] fArr = new float[6];
        char c9 = 'm';
        for (M.d.b bVar : bVarArr) {
            M.d.b.e(path, fArr, c9, bVar.f2324a, bVar.f2325b);
            c9 = bVar.f2324a;
        }
    }

    public static void k(M.d.b[] bVarArr, M.d.b[] bVarArr2) {
        for (int i9 = 0; i9 < bVarArr2.length; i9++) {
            bVarArr[i9].f2324a = bVarArr2[i9].f2324a;
            for (int i10 = 0; i10 < bVarArr2[i9].f2325b.length; i10++) {
                bVarArr[i9].f2325b[i10] = bVarArr2[i9].f2325b[i10];
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private char f2324a;

        /* renamed from: b, reason: collision with root package name */
        private final float[] f2325b;

        b(char c9, float[] fArr) {
            this.f2324a = c9;
            this.f2325b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void e(android.graphics.Path path, float[] fArr, char c9, char c10, float[] fArr2) {
            int i9;
            int i10;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            android.graphics.Path path2 = path;
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr[2];
            float f25 = fArr[3];
            float f26 = fArr[4];
            float f27 = fArr[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i9 = 7;
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                case com.gamesafe.ano.AnoSdk.ENTRY_ID_OTHERS /* 99 */:
                    i9 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i9 = 1;
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_CHECK_DEVICE_MUTE_RESULT /* 76 */:
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i9 = 2;
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO_MASK_NOTIFY /* 81 */:
                case 'S':
                case 'q':
                case 's':
                    i9 = 4;
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SEND_INTERRUPT_AIAGENT_REQ /* 90 */:
                case 'z':
                    path2.close();
                    path2.moveTo(f26, f27);
                    f22 = f26;
                    f24 = f22;
                    f23 = f27;
                    f25 = f23;
                    i9 = 2;
                    break;
            }
            float f28 = f22;
            float f29 = f23;
            float f30 = f26;
            float f31 = f27;
            int i11 = 0;
            char c11 = c9;
            while (i11 < fArr2.length) {
                if (c10 == 'A') {
                    i10 = i11;
                    int i12 = i10 + 5;
                    int i13 = i10 + 6;
                    g(path, f28, f29, fArr2[i12], fArr2[i13], fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f, fArr2[i10 + 4] != 0.0f);
                    f24 = fArr2[i12];
                    f28 = f24;
                    f25 = fArr2[i13];
                    f29 = f25;
                } else if (c10 == 'C') {
                    i10 = i11;
                    int i14 = i10 + 2;
                    int i15 = i10 + 3;
                    int i16 = i10 + 4;
                    int i17 = i10 + 5;
                    path2.cubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i14], fArr2[i15], fArr2[i16], fArr2[i17]);
                    float f32 = fArr2[i16];
                    float f33 = fArr2[i17];
                    float f34 = fArr2[i14];
                    float f35 = fArr2[i15];
                    f28 = f32;
                    f29 = f33;
                    f25 = f35;
                    f24 = f34;
                } else if (c10 != 'H') {
                    if (c10 != 'Q') {
                        if (c10 == 'V') {
                            i10 = i11;
                            path2.lineTo(f28, fArr2[i10]);
                            f11 = fArr2[i10];
                        } else if (c10 != 'a') {
                            if (c10 == 'c') {
                                int i18 = i11 + 2;
                                int i19 = i11 + 3;
                                int i20 = i11 + 4;
                                int i21 = i11 + 5;
                                path2.rCubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i18], fArr2[i19], fArr2[i20], fArr2[i21]);
                                float f36 = fArr2[i18] + f28;
                                float f37 = fArr2[i19] + f29;
                                f28 += fArr2[i20];
                                f29 += fArr2[i21];
                                f24 = f36;
                                f25 = f37;
                            } else if (c10 != 'h') {
                                if (c10 != 'q') {
                                    if (c10 != 'v') {
                                        if (c10 != 'L') {
                                            if (c10 == 'M') {
                                                f16 = fArr2[i11];
                                                f17 = fArr2[i11 + 1];
                                                if (i11 > 0) {
                                                    path2.lineTo(f16, f17);
                                                } else {
                                                    path2.moveTo(f16, f17);
                                                    f28 = f16;
                                                    f30 = f28;
                                                    f29 = f17;
                                                }
                                            } else if (c10 == 'S') {
                                                if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                    f28 = (f28 * 2.0f) - f24;
                                                    f29 = (f29 * 2.0f) - f25;
                                                }
                                                float f38 = f28;
                                                float f39 = f29;
                                                int i22 = i11 + 1;
                                                int i23 = i11 + 2;
                                                int i24 = i11 + 3;
                                                path2.cubicTo(f38, f39, fArr2[i11], fArr2[i22], fArr2[i23], fArr2[i24]);
                                                f9 = fArr2[i11];
                                                f10 = fArr2[i22];
                                                f28 = fArr2[i23];
                                                f29 = fArr2[i24];
                                                i10 = i11;
                                            } else if (c10 == 'T') {
                                                if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                    f28 = (f28 * 2.0f) - f24;
                                                    f29 = (f29 * 2.0f) - f25;
                                                }
                                                int i25 = i11 + 1;
                                                path2.quadTo(f28, f29, fArr2[i11], fArr2[i25]);
                                                float f40 = fArr2[i11];
                                                f11 = fArr2[i25];
                                                f24 = f28;
                                                f25 = f29;
                                                i10 = i11;
                                                f28 = f40;
                                            } else if (c10 == 'l') {
                                                int i26 = i11 + 1;
                                                path2.rLineTo(fArr2[i11], fArr2[i26]);
                                                f28 += fArr2[i11];
                                                f15 = fArr2[i26];
                                            } else if (c10 == 'm') {
                                                float f41 = fArr2[i11];
                                                f28 += f41;
                                                float f42 = fArr2[i11 + 1];
                                                f29 += f42;
                                                if (i11 > 0) {
                                                    path2.rLineTo(f41, f42);
                                                } else {
                                                    path2.rMoveTo(f41, f42);
                                                    f30 = f28;
                                                }
                                            } else if (c10 == 's') {
                                                if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                    f18 = f29 - f25;
                                                    f19 = f28 - f24;
                                                } else {
                                                    f19 = 0.0f;
                                                    f18 = 0.0f;
                                                }
                                                int i27 = i11 + 1;
                                                int i28 = i11 + 2;
                                                int i29 = i11 + 3;
                                                path2.rCubicTo(f19, f18, fArr2[i11], fArr2[i27], fArr2[i28], fArr2[i29]);
                                                f12 = fArr2[i11] + f28;
                                                f13 = fArr2[i27] + f29;
                                                f28 += fArr2[i28];
                                                f14 = fArr2[i29];
                                            } else if (c10 == 't') {
                                                if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                    f20 = f28 - f24;
                                                    f21 = f29 - f25;
                                                } else {
                                                    f21 = 0.0f;
                                                    f20 = 0.0f;
                                                }
                                                int i30 = i11 + 1;
                                                path2.rQuadTo(f20, f21, fArr2[i11], fArr2[i30]);
                                                float f43 = f20 + f28;
                                                float f44 = f21 + f29;
                                                f28 += fArr2[i11];
                                                f29 += fArr2[i30];
                                                f25 = f44;
                                                f24 = f43;
                                            }
                                            f31 = f29;
                                        } else {
                                            int i31 = i11 + 1;
                                            path2.lineTo(fArr2[i11], fArr2[i31]);
                                            f16 = fArr2[i11];
                                            f17 = fArr2[i31];
                                        }
                                        f28 = f16;
                                        f29 = f17;
                                    } else {
                                        path2.rLineTo(0.0f, fArr2[i11]);
                                        f15 = fArr2[i11];
                                    }
                                    f29 += f15;
                                } else {
                                    int i32 = i11 + 1;
                                    int i33 = i11 + 2;
                                    int i34 = i11 + 3;
                                    path2.rQuadTo(fArr2[i11], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f12 = fArr2[i11] + f28;
                                    f13 = fArr2[i32] + f29;
                                    f28 += fArr2[i33];
                                    f14 = fArr2[i34];
                                }
                                f29 += f14;
                                f24 = f12;
                                f25 = f13;
                            } else {
                                path2.rLineTo(fArr2[i11], 0.0f);
                                f28 += fArr2[i11];
                            }
                            i10 = i11;
                        } else {
                            int i35 = i11 + 5;
                            int i36 = i11 + 6;
                            float f45 = f29;
                            i10 = i11;
                            float f46 = f28;
                            g(path, f46, f45, fArr2[i35] + f28, fArr2[i36] + f29, fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                            f28 = f46 + fArr2[i35];
                            f29 = f45 + fArr2[i36];
                            f24 = f28;
                            f25 = f29;
                        }
                        f29 = f11;
                    } else {
                        i10 = i11;
                        int i37 = i10 + 1;
                        int i38 = i10 + 2;
                        int i39 = i10 + 3;
                        path2.quadTo(fArr2[i10], fArr2[i37], fArr2[i38], fArr2[i39]);
                        f9 = fArr2[i10];
                        f10 = fArr2[i37];
                        f28 = fArr2[i38];
                        f29 = fArr2[i39];
                    }
                    f24 = f9;
                    f25 = f10;
                } else {
                    i10 = i11;
                    path2.lineTo(fArr2[i10], f29);
                    f28 = fArr2[i10];
                }
                i11 = i10 + i9;
                path2 = path;
                c11 = c10;
            }
            fArr[0] = f28;
            fArr[1] = f29;
            fArr[2] = f24;
            fArr[3] = f25;
            fArr[4] = f30;
            fArr[5] = f31;
        }

        private static void f(android.graphics.Path path, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
            double d18 = d11;
            int ceil = (int) java.lang.Math.ceil(java.lang.Math.abs((d17 * 4.0d) / 3.141592653589793d));
            double cos = java.lang.Math.cos(d15);
            double sin = java.lang.Math.sin(d15);
            double cos2 = java.lang.Math.cos(d16);
            double sin2 = java.lang.Math.sin(d16);
            double d19 = -d18;
            double d20 = d19 * cos;
            double d21 = d12 * sin;
            double d22 = (d20 * sin2) - (d21 * cos2);
            double d23 = d19 * sin;
            double d24 = d12 * cos;
            double d25 = (sin2 * d23) + (cos2 * d24);
            double d26 = d17 / ceil;
            double d27 = d16;
            double d28 = d25;
            double d29 = d22;
            int i9 = 0;
            double d30 = d13;
            double d31 = d14;
            while (i9 < ceil) {
                double d32 = d27 + d26;
                double sin3 = java.lang.Math.sin(d32);
                double cos3 = java.lang.Math.cos(d32);
                double d33 = (d9 + ((d18 * cos) * cos3)) - (d21 * sin3);
                int i10 = i9;
                double d34 = d10 + (d11 * sin * cos3) + (d24 * sin3);
                double d35 = (d20 * sin3) - (d21 * cos3);
                double d36 = (sin3 * d23) + (cos3 * d24);
                double d37 = d32 - d27;
                double tan = java.lang.Math.tan(d37 / 2.0d);
                double sin4 = (java.lang.Math.sin(d37) * (java.lang.Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                double d38 = d30 + (d29 * sin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d38, (float) (d31 + (d28 * sin4)), (float) (d33 - (sin4 * d35)), (float) (d34 - (sin4 * d36)), (float) d33, (float) d34);
                sin = sin;
                d26 = d26;
                d30 = d33;
                d23 = d23;
                d27 = d32;
                d28 = d36;
                cos = cos;
                d18 = d11;
                d31 = d34;
                i9 = i10 + 1;
                ceil = ceil;
                d29 = d35;
            }
        }

        private static void g(android.graphics.Path path, float f9, float f10, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10) {
            double d9;
            double d10;
            double radians = java.lang.Math.toRadians(f15);
            double cos = java.lang.Math.cos(radians);
            double sin = java.lang.Math.sin(radians);
            double d11 = f9;
            double d12 = f10;
            double d13 = f13;
            double d14 = ((d11 * cos) + (d12 * sin)) / d13;
            double d15 = f14;
            double d16 = (((-f9) * sin) + (d12 * cos)) / d15;
            double d17 = f12;
            double d18 = ((f11 * cos) + (d17 * sin)) / d13;
            double d19 = (((-f11) * sin) + (d17 * cos)) / d15;
            double d20 = d14 - d18;
            double d21 = d16 - d19;
            double d22 = (d14 + d18) / 2.0d;
            double d23 = (d16 + d19) / 2.0d;
            double d24 = (d20 * d20) + (d21 * d21);
            if (d24 == 0.0d) {
                android.util.Log.w("PathParser", " Points are coincident");
                return;
            }
            double d25 = (1.0d / d24) - 0.25d;
            if (d25 < 0.0d) {
                android.util.Log.w("PathParser", "Points are too far apart " + d24);
                float sqrt = (float) (java.lang.Math.sqrt(d24) / 1.99999d);
                g(path, f9, f10, f11, f12, f13 * sqrt, sqrt * f14, f15, z9, z10);
                return;
            }
            double sqrt2 = java.lang.Math.sqrt(d25);
            double d26 = d20 * sqrt2;
            double d27 = sqrt2 * d21;
            if (z9 == z10) {
                d9 = d22 - d27;
                d10 = d23 + d26;
            } else {
                d9 = d22 + d27;
                d10 = d23 - d26;
            }
            double atan2 = java.lang.Math.atan2(d16 - d10, d14 - d9);
            double atan22 = java.lang.Math.atan2(d19 - d10, d18 - d9) - atan2;
            if (z10 != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d28 = d9 * d13;
            double d29 = d10 * d15;
            f(path, (d28 * cos) - (d29 * sin), (d28 * sin) + (d29 * cos), d13, d15, d11, d12, radians, atan2, atan22);
        }

        public static void i(M.d.b[] bVarArr, android.graphics.Path path) {
            M.d.j(bVarArr, path);
        }

        public void h(M.d.b bVar, M.d.b bVar2, float f9) {
            this.f2324a = bVar.f2324a;
            int i9 = 0;
            while (true) {
                float[] fArr = bVar.f2325b;
                if (i9 >= fArr.length) {
                    return;
                }
                this.f2325b[i9] = (fArr[i9] * (1.0f - f9)) + (bVar2.f2325b[i9] * f9);
                i9++;
            }
        }

        b(M.d.b bVar) {
            this.f2324a = bVar.f2324a;
            float[] fArr = bVar.f2325b;
            this.f2325b = M.d.c(fArr, 0, fArr.length);
        }
    }
}
