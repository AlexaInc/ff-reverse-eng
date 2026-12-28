package M;

import android.graphics.Path;
import android.util.Log;
import com.FF.voiceengine.FFVoiceConst;
import com.gamesafe.ano.AnoSdk;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        int f1274a;

        /* renamed from: b, reason: collision with root package name */
        boolean f1275b;

        a() {
        }
    }

    private static void a(ArrayList arrayList, char c5, float[] fArr) {
        arrayList.add(new b(c5, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i5 = 0; i5 < bVarArr.length; i5++) {
            if (bVarArr[i5].f1276a != bVarArr2[i5].f1276a || bVarArr[i5].f1277b.length != bVarArr2[i5].f1277b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i5, int i6) {
        if (i5 > i6) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i5 < 0 || i5 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i7 = i6 - i5;
        int min = Math.min(i7, length - i5);
        float[] fArr2 = new float[i7];
        System.arraycopy(fArr, i5, fArr2, 0, min);
        return fArr2;
    }

    public static b[] d(String str) {
        ArrayList arrayList = new ArrayList();
        int i5 = 1;
        int i6 = 0;
        while (i5 < str.length()) {
            int i7 = i(str, i5);
            String trim = str.substring(i6, i7).trim();
            if (!trim.isEmpty()) {
                a(arrayList, trim.charAt(0), h(trim));
            }
            i6 = i7;
            i5 = i7 + 1;
        }
        if (i5 - i6 == 1 && i6 < str.length()) {
            a(arrayList, str.charAt(i6), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    public static Path e(String str) {
        Path path = new Path();
        try {
            b.i(d(str), path);
            return path;
        } catch (RuntimeException e5) {
            throw new RuntimeException("Error in parsing " + str, e5);
        }
    }

    public static b[] f(b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i5 = 0; i5 < bVarArr.length; i5++) {
            bVarArr2[i5] = new b(bVarArr[i5]);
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
            r10.f1275b = r0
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
            r10.f1275b = r7
        L29:
            r2 = 0
            r4 = 1
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.f1275b = r7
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
            r10.f1274a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M.d.g(java.lang.String, int, M.d$a):void");
    }

    private static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i5 = 1;
            int i6 = 0;
            while (i5 < length) {
                g(str, i5, aVar);
                int i7 = aVar.f1274a;
                if (i5 < i7) {
                    fArr[i6] = Float.parseFloat(str.substring(i5, i7));
                    i6++;
                }
                i5 = aVar.f1275b ? i7 : i7 + 1;
            }
            return c(fArr, 0, i6);
        } catch (NumberFormatException e5) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e5);
        }
    }

    private static int i(String str, int i5) {
        while (i5 < str.length()) {
            char charAt = str.charAt(i5);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                break;
            }
            i5++;
        }
        return i5;
    }

    public static void j(b[] bVarArr, Path path) {
        float[] fArr = new float[6];
        char c5 = 'm';
        for (b bVar : bVarArr) {
            b.e(path, fArr, c5, bVar.f1276a, bVar.f1277b);
            c5 = bVar.f1276a;
        }
    }

    public static void k(b[] bVarArr, b[] bVarArr2) {
        for (int i5 = 0; i5 < bVarArr2.length; i5++) {
            bVarArr[i5].f1276a = bVarArr2[i5].f1276a;
            for (int i6 = 0; i6 < bVarArr2[i5].f1277b.length; i6++) {
                bVarArr[i5].f1277b[i6] = bVarArr2[i5].f1277b[i6];
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private char f1276a;

        /* renamed from: b, reason: collision with root package name */
        private final float[] f1277b;

        b(char c5, float[] fArr) {
            this.f1276a = c5;
            this.f1277b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void e(Path path, float[] fArr, char c5, char c6, float[] fArr2) {
            int i5;
            int i6;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            Path path2 = path;
            float f18 = fArr[0];
            float f19 = fArr[1];
            float f20 = fArr[2];
            float f21 = fArr[3];
            float f22 = fArr[4];
            float f23 = fArr[5];
            switch (c6) {
                case 'A':
                case 'a':
                    i5 = 7;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                case AnoSdk.ENTRY_ID_OTHERS /* 99 */:
                    i5 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i5 = 1;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_CHECK_DEVICE_MUTE_RESULT /* 76 */:
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i5 = 2;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO_MASK_NOTIFY /* 81 */:
                case 'S':
                case 'q':
                case 's':
                    i5 = 4;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SEND_INTERRUPT_AIAGENT_REQ /* 90 */:
                case 'z':
                    path2.close();
                    path2.moveTo(f22, f23);
                    f18 = f22;
                    f20 = f18;
                    f19 = f23;
                    f21 = f19;
                    i5 = 2;
                    break;
            }
            float f24 = f18;
            float f25 = f19;
            float f26 = f22;
            float f27 = f23;
            int i7 = 0;
            char c7 = c5;
            while (i7 < fArr2.length) {
                if (c6 == 'A') {
                    i6 = i7;
                    int i8 = i6 + 5;
                    int i9 = i6 + 6;
                    g(path, f24, f25, fArr2[i8], fArr2[i9], fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f, fArr2[i6 + 4] != 0.0f);
                    f20 = fArr2[i8];
                    f24 = f20;
                    f21 = fArr2[i9];
                    f25 = f21;
                } else if (c6 == 'C') {
                    i6 = i7;
                    int i10 = i6 + 2;
                    int i11 = i6 + 3;
                    int i12 = i6 + 4;
                    int i13 = i6 + 5;
                    path2.cubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i10], fArr2[i11], fArr2[i12], fArr2[i13]);
                    float f28 = fArr2[i12];
                    float f29 = fArr2[i13];
                    float f30 = fArr2[i10];
                    float f31 = fArr2[i11];
                    f24 = f28;
                    f25 = f29;
                    f21 = f31;
                    f20 = f30;
                } else if (c6 != 'H') {
                    if (c6 != 'Q') {
                        if (c6 == 'V') {
                            i6 = i7;
                            path2.lineTo(f24, fArr2[i6]);
                            f7 = fArr2[i6];
                        } else if (c6 != 'a') {
                            if (c6 == 'c') {
                                int i14 = i7 + 2;
                                int i15 = i7 + 3;
                                int i16 = i7 + 4;
                                int i17 = i7 + 5;
                                path2.rCubicTo(fArr2[i7], fArr2[i7 + 1], fArr2[i14], fArr2[i15], fArr2[i16], fArr2[i17]);
                                float f32 = fArr2[i14] + f24;
                                float f33 = fArr2[i15] + f25;
                                f24 += fArr2[i16];
                                f25 += fArr2[i17];
                                f20 = f32;
                                f21 = f33;
                            } else if (c6 != 'h') {
                                if (c6 != 'q') {
                                    if (c6 != 'v') {
                                        if (c6 != 'L') {
                                            if (c6 == 'M') {
                                                f12 = fArr2[i7];
                                                f13 = fArr2[i7 + 1];
                                                if (i7 > 0) {
                                                    path2.lineTo(f12, f13);
                                                } else {
                                                    path2.moveTo(f12, f13);
                                                    f24 = f12;
                                                    f26 = f24;
                                                    f25 = f13;
                                                }
                                            } else if (c6 == 'S') {
                                                if (c7 == 'c' || c7 == 's' || c7 == 'C' || c7 == 'S') {
                                                    f24 = (f24 * 2.0f) - f20;
                                                    f25 = (f25 * 2.0f) - f21;
                                                }
                                                float f34 = f24;
                                                float f35 = f25;
                                                int i18 = i7 + 1;
                                                int i19 = i7 + 2;
                                                int i20 = i7 + 3;
                                                path2.cubicTo(f34, f35, fArr2[i7], fArr2[i18], fArr2[i19], fArr2[i20]);
                                                f5 = fArr2[i7];
                                                f6 = fArr2[i18];
                                                f24 = fArr2[i19];
                                                f25 = fArr2[i20];
                                                i6 = i7;
                                            } else if (c6 == 'T') {
                                                if (c7 == 'q' || c7 == 't' || c7 == 'Q' || c7 == 'T') {
                                                    f24 = (f24 * 2.0f) - f20;
                                                    f25 = (f25 * 2.0f) - f21;
                                                }
                                                int i21 = i7 + 1;
                                                path2.quadTo(f24, f25, fArr2[i7], fArr2[i21]);
                                                float f36 = fArr2[i7];
                                                f7 = fArr2[i21];
                                                f20 = f24;
                                                f21 = f25;
                                                i6 = i7;
                                                f24 = f36;
                                            } else if (c6 == 'l') {
                                                int i22 = i7 + 1;
                                                path2.rLineTo(fArr2[i7], fArr2[i22]);
                                                f24 += fArr2[i7];
                                                f11 = fArr2[i22];
                                            } else if (c6 == 'm') {
                                                float f37 = fArr2[i7];
                                                f24 += f37;
                                                float f38 = fArr2[i7 + 1];
                                                f25 += f38;
                                                if (i7 > 0) {
                                                    path2.rLineTo(f37, f38);
                                                } else {
                                                    path2.rMoveTo(f37, f38);
                                                    f26 = f24;
                                                }
                                            } else if (c6 == 's') {
                                                if (c7 == 'c' || c7 == 's' || c7 == 'C' || c7 == 'S') {
                                                    f14 = f25 - f21;
                                                    f15 = f24 - f20;
                                                } else {
                                                    f15 = 0.0f;
                                                    f14 = 0.0f;
                                                }
                                                int i23 = i7 + 1;
                                                int i24 = i7 + 2;
                                                int i25 = i7 + 3;
                                                path2.rCubicTo(f15, f14, fArr2[i7], fArr2[i23], fArr2[i24], fArr2[i25]);
                                                f8 = fArr2[i7] + f24;
                                                f9 = fArr2[i23] + f25;
                                                f24 += fArr2[i24];
                                                f10 = fArr2[i25];
                                            } else if (c6 == 't') {
                                                if (c7 == 'q' || c7 == 't' || c7 == 'Q' || c7 == 'T') {
                                                    f16 = f24 - f20;
                                                    f17 = f25 - f21;
                                                } else {
                                                    f17 = 0.0f;
                                                    f16 = 0.0f;
                                                }
                                                int i26 = i7 + 1;
                                                path2.rQuadTo(f16, f17, fArr2[i7], fArr2[i26]);
                                                float f39 = f16 + f24;
                                                float f40 = f17 + f25;
                                                f24 += fArr2[i7];
                                                f25 += fArr2[i26];
                                                f21 = f40;
                                                f20 = f39;
                                            }
                                            f27 = f25;
                                        } else {
                                            int i27 = i7 + 1;
                                            path2.lineTo(fArr2[i7], fArr2[i27]);
                                            f12 = fArr2[i7];
                                            f13 = fArr2[i27];
                                        }
                                        f24 = f12;
                                        f25 = f13;
                                    } else {
                                        path2.rLineTo(0.0f, fArr2[i7]);
                                        f11 = fArr2[i7];
                                    }
                                    f25 += f11;
                                } else {
                                    int i28 = i7 + 1;
                                    int i29 = i7 + 2;
                                    int i30 = i7 + 3;
                                    path2.rQuadTo(fArr2[i7], fArr2[i28], fArr2[i29], fArr2[i30]);
                                    f8 = fArr2[i7] + f24;
                                    f9 = fArr2[i28] + f25;
                                    f24 += fArr2[i29];
                                    f10 = fArr2[i30];
                                }
                                f25 += f10;
                                f20 = f8;
                                f21 = f9;
                            } else {
                                path2.rLineTo(fArr2[i7], 0.0f);
                                f24 += fArr2[i7];
                            }
                            i6 = i7;
                        } else {
                            int i31 = i7 + 5;
                            int i32 = i7 + 6;
                            float f41 = f25;
                            i6 = i7;
                            float f42 = f24;
                            g(path, f42, f41, fArr2[i31] + f24, fArr2[i32] + f25, fArr2[i7], fArr2[i7 + 1], fArr2[i7 + 2], fArr2[i7 + 3] != 0.0f, fArr2[i7 + 4] != 0.0f);
                            f24 = f42 + fArr2[i31];
                            f25 = f41 + fArr2[i32];
                            f20 = f24;
                            f21 = f25;
                        }
                        f25 = f7;
                    } else {
                        i6 = i7;
                        int i33 = i6 + 1;
                        int i34 = i6 + 2;
                        int i35 = i6 + 3;
                        path2.quadTo(fArr2[i6], fArr2[i33], fArr2[i34], fArr2[i35]);
                        f5 = fArr2[i6];
                        f6 = fArr2[i33];
                        f24 = fArr2[i34];
                        f25 = fArr2[i35];
                    }
                    f20 = f5;
                    f21 = f6;
                } else {
                    i6 = i7;
                    path2.lineTo(fArr2[i6], f25);
                    f24 = fArr2[i6];
                }
                i7 = i6 + i5;
                path2 = path;
                c7 = c6;
            }
            fArr[0] = f24;
            fArr[1] = f25;
            fArr[2] = f20;
            fArr[3] = f21;
            fArr[4] = f26;
            fArr[5] = f27;
        }

        private static void f(Path path, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13) {
            double d14 = d7;
            int ceil = (int) Math.ceil(Math.abs((d13 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d11);
            double sin = Math.sin(d11);
            double cos2 = Math.cos(d12);
            double sin2 = Math.sin(d12);
            double d15 = -d14;
            double d16 = d15 * cos;
            double d17 = d8 * sin;
            double d18 = (d16 * sin2) - (d17 * cos2);
            double d19 = d15 * sin;
            double d20 = d8 * cos;
            double d21 = (sin2 * d19) + (cos2 * d20);
            double d22 = d13 / ceil;
            double d23 = d12;
            double d24 = d21;
            double d25 = d18;
            int i5 = 0;
            double d26 = d9;
            double d27 = d10;
            while (i5 < ceil) {
                double d28 = d23 + d22;
                double sin3 = Math.sin(d28);
                double cos3 = Math.cos(d28);
                double d29 = (d5 + ((d14 * cos) * cos3)) - (d17 * sin3);
                int i6 = i5;
                double d30 = d6 + (d7 * sin * cos3) + (d20 * sin3);
                double d31 = (d16 * sin3) - (d17 * cos3);
                double d32 = (sin3 * d19) + (cos3 * d20);
                double d33 = d28 - d23;
                double tan = Math.tan(d33 / 2.0d);
                double sin4 = (Math.sin(d33) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                double d34 = d26 + (d25 * sin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d34, (float) (d27 + (d24 * sin4)), (float) (d29 - (sin4 * d31)), (float) (d30 - (sin4 * d32)), (float) d29, (float) d30);
                sin = sin;
                d22 = d22;
                d26 = d29;
                d19 = d19;
                d23 = d28;
                d24 = d32;
                cos = cos;
                d14 = d7;
                d27 = d30;
                i5 = i6 + 1;
                ceil = ceil;
                d25 = d31;
            }
        }

        private static void g(Path path, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z5, boolean z6) {
            double d5;
            double d6;
            double radians = Math.toRadians(f11);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d7 = f5;
            double d8 = f6;
            double d9 = f9;
            double d10 = ((d7 * cos) + (d8 * sin)) / d9;
            double d11 = f10;
            double d12 = (((-f5) * sin) + (d8 * cos)) / d11;
            double d13 = f8;
            double d14 = ((f7 * cos) + (d13 * sin)) / d9;
            double d15 = (((-f7) * sin) + (d13 * cos)) / d11;
            double d16 = d10 - d14;
            double d17 = d12 - d15;
            double d18 = (d10 + d14) / 2.0d;
            double d19 = (d12 + d15) / 2.0d;
            double d20 = (d16 * d16) + (d17 * d17);
            if (d20 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d20);
                float sqrt = (float) (Math.sqrt(d20) / 1.99999d);
                g(path, f5, f6, f7, f8, f9 * sqrt, sqrt * f10, f11, z5, z6);
                return;
            }
            double sqrt2 = Math.sqrt(d21);
            double d22 = d16 * sqrt2;
            double d23 = sqrt2 * d17;
            if (z5 == z6) {
                d5 = d18 - d23;
                d6 = d19 + d22;
            } else {
                d5 = d18 + d23;
                d6 = d19 - d22;
            }
            double atan2 = Math.atan2(d12 - d6, d10 - d5);
            double atan22 = Math.atan2(d15 - d6, d14 - d5) - atan2;
            if (z6 != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d24 = d5 * d9;
            double d25 = d6 * d11;
            f(path, (d24 * cos) - (d25 * sin), (d24 * sin) + (d25 * cos), d9, d11, d7, d8, radians, atan2, atan22);
        }

        public static void i(b[] bVarArr, Path path) {
            d.j(bVarArr, path);
        }

        public void h(b bVar, b bVar2, float f5) {
            this.f1276a = bVar.f1276a;
            int i5 = 0;
            while (true) {
                float[] fArr = bVar.f1277b;
                if (i5 >= fArr.length) {
                    return;
                }
                this.f1277b[i5] = (fArr[i5] * (1.0f - f5)) + (bVar2.f1277b[i5] * f5);
                i5++;
            }
        }

        b(b bVar) {
            this.f1276a = bVar.f1276a;
            float[] fArr = bVar.f1277b;
            this.f1277b = d.c(fArr, 0, fArr.length);
        }
    }
}
