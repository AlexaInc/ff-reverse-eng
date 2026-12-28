package com.appff.haptic.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import com.appff.haptic.base.Utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends com.appff.haptic.base.d {

    /* renamed from: a, reason: collision with root package name */
    public static AtomicInteger f9823a = new AtomicInteger();

    /* renamed from: b, reason: collision with root package name */
    private static final String f9824b = "PatternHeImpl";

    /* renamed from: c, reason: collision with root package name */
    private final Vibrator f9825c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f9826d = false;

    /* renamed from: e, reason: collision with root package name */
    private Class<?> f9827e;

    @SuppressLint({"PrivateApi"})
    public a(Context context) {
        this.f9825c = (Vibrator) context.getSystemService("vibrator");
        try {
            this.f9827e = Class.forName("android.os.RichTapVibrationEffect");
        } catch (ClassNotFoundException unused) {
            Log.i(f9824b, "failed to reflect class: ...VibrationEffect!");
        }
        if (this.f9827e == null) {
            try {
                this.f9827e = Class.forName("android.os.VibrationEffect");
            } catch (ClassNotFoundException unused2) {
                Log.i(f9824b, "failed to reflect class: \"android.os.VibrationEffect\"!");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f9824b, "haven't get type value");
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
    public void b(int i5) {
        a(i5, -1, -1);
    }

    @Override // com.appff.haptic.base.d
    public void c(int i5) {
        a(-1, i5, -1);
    }

    private boolean c(int i5, int i6, int i7) {
        return i5 >= i6 && i5 <= i7;
    }

    @Override // com.appff.haptic.base.d
    public void a() {
        a(0, 0, 0);
    }

    @Override // com.appff.haptic.base.d
    public void b(int i5, int i6) {
        int[] a5 = new g(Utils.TRANSIENT_EVENT, 0, 0, i5, i6).a();
        try {
            if (Build.VERSION.SDK_INT < 26) {
                Log.e(f9824b, "The system is low than 26,does not support rt!!");
                return;
            }
            Class<?> cls = this.f9827e;
            Class<?> cls2 = Integer.TYPE;
            this.f9825c.vibrate(j.a(cls.getMethod("createPatternHeWithParam", int[].class, cls2, cls2, cls2, cls2).invoke(null, a5, 1, 0, Integer.valueOf(Utils.MAX_STRENGTH_VALUE), 0)));
        } catch (Exception e5) {
            e5.printStackTrace();
            Log.w(f9824b, "The system doesn't integrate rt software");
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
    
        android.util.Log.e(com.appff.haptic.a.a.f9824b, "intensity or frequency must between 0 and 100");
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
    public void a(int i5) {
        a(-1, -1, i5);
    }

    @Override // com.appff.haptic.base.d
    public void b(File file, int i5, int i6, int i7, int i8) {
        if (Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            Log.d(f9824b, "looper:" + i5 + " interval:" + i6 + " amplitude:" + i7 + " freq:" + i8);
            StringBuilder sb = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else {
                        sb.append(readLine);
                    }
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            b(sb.toString(), i5, i6, i7, i8);
        }
    }

    @Override // com.appff.haptic.base.d
    public void a(int i5, int i6, int i7) {
        try {
            if (Build.VERSION.SDK_INT < 26) {
                Log.e(f9824b, "The system apk is low than 26,does not support rt!!");
                return;
            }
            Class<?> cls = this.f9827e;
            Class<?> cls2 = Integer.TYPE;
            this.f9825c.vibrate(j.a(cls.getMethod("createPatternHeParameter", cls2, cls2, cls2).invoke(null, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7))));
        } catch (Exception e5) {
            e5.printStackTrace();
            Log.w(f9824b, "The system doesn't integrate rt software");
        }
    }

    @Override // com.appff.haptic.base.d
    public void b(String str, int i5, int i6, int i7, int i8) {
        VibrationEffect createWaveform;
        int i9;
        String str2;
        if (this.f9825c == null) {
            str2 = "Please call the init method";
        } else {
            Log.d(f9824b, "play new he api, applyPatternHeWithStringOn No FF");
            if (i5 >= 1) {
                try {
                    JSONArray jSONArray = new JSONObject(str).getJSONArray(Utils.PATTERN_KEY_PATTERN);
                    int min = Math.min(jSONArray.length(), 16);
                    int i10 = min * 2;
                    long[] jArr = new long[i10];
                    int[] iArr = new int[i10];
                    Arrays.fill(iArr, 0);
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        if (i11 >= min) {
                            break;
                        }
                        JSONObject jSONObject = jSONArray.getJSONObject(i11).getJSONObject(Utils.EVENT_KEY_EVENT);
                        String string = jSONObject.getString(Utils.EVENT_KEY_HE_TYPE);
                        JSONArray jSONArray2 = jSONArray;
                        int i14 = min;
                        if (!TextUtils.equals(Utils.EVENT_TYPE_HE_CONTINUOUS_NAME, string)) {
                            i9 = i11;
                            if (!TextUtils.equals(Utils.EVENT_TYPE_HE_TRANSIENT_NAME, string)) {
                                Log.e(f9824b, "haven't get type value");
                                break;
                            }
                            int i15 = i9 * 2;
                            long j5 = (jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME) - i12) - i13;
                            jArr[i15] = j5;
                            if (j5 < 0) {
                                jArr[i15] = 50;
                            }
                            iArr[i15] = 0;
                            JSONObject jSONObject2 = jSONObject.getJSONObject(Utils.EVENT_KEY_HE_PARAMETERS);
                            int i16 = jSONObject2.getInt(Utils.EVENT_KEY_HE_INTENSITY);
                            int a5 = com.appff.haptic.base.d.a(i16, jSONObject2.getInt(Utils.EVENT_KEY_HE_FREQUENCY));
                            int i17 = i15 + 1;
                            jArr[i17] = a5;
                            iArr[i17] = Math.max(1, Math.min((int) (((i7 * 1.0d) * i16) / 100.0d), Utils.MAX_STRENGTH_VALUE));
                            i13 = a5;
                            i12 = jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME);
                        } else {
                            int i18 = i11 * 2;
                            long j6 = (jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME) - i12) - i13;
                            jArr[i18] = j6;
                            if (j6 < 0) {
                                jArr[i18] = 50;
                            }
                            iArr[i18] = 0;
                            int i19 = jSONObject.getInt(Utils.EVENT_KEY_DURATION);
                            if (i19 > 50 && i19 < 100) {
                                i19 = 50;
                            } else if (i19 > 100) {
                                i19 -= 50;
                            }
                            int i20 = i18 + 1;
                            jArr[i20] = i19;
                            JSONObject jSONObject3 = jSONObject.getJSONObject(Utils.EVENT_KEY_HE_PARAMETERS);
                            JSONArray jSONArray3 = jSONObject3.getJSONArray(Utils.EVENT_KEY_HE_CURVE);
                            i9 = i11;
                            int i21 = i19;
                            int max = Math.max(Math.min((int) (jSONArray3.getJSONObject(1).getDouble(Utils.EVENT_KEY_HE_INTENSITY) * 255.0d), Utils.MAX_STRENGTH_VALUE), Math.min((int) (jSONArray3.getJSONObject(2).getDouble(Utils.EVENT_KEY_HE_INTENSITY) * 255.0d), Utils.MAX_STRENGTH_VALUE));
                            int i22 = jSONObject3.getInt(Utils.EVENT_KEY_HE_INTENSITY);
                            int i23 = jSONObject3.getInt(Utils.EVENT_KEY_HE_FREQUENCY);
                            int max2 = Math.max(1, (int) (((max * (i22 / 100.0d)) * i7) / 255.0d));
                            if (i23 < 30) {
                                max2 = 0;
                            }
                            iArr[i20] = max2;
                            i12 = jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME);
                            i13 = i21;
                        }
                        i11 = i9 + 1;
                        jSONArray = jSONArray2;
                        min = i14;
                    }
                    Log.d(f9824b, "times:" + Arrays.toString(jArr));
                    int i24 = 0;
                    for (int i25 = 0; i25 < i10; i25++) {
                        i24 = (int) (i24 + jArr[i25]);
                    }
                    if (i24 > 30000) {
                        Log.e(f9824b, "Pattern's duration is less than 30000");
                        return;
                    } else {
                        if (Build.VERSION.SDK_INT >= 26) {
                            Vibrator vibrator = this.f9825c;
                            createWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
                            vibrator.vibrate(createWaveform);
                            return;
                        }
                        this.f9825c.vibrate(jArr, -1);
                        return;
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                    return;
                }
            }
            str2 = "The minimum count of loop pattern is 1";
        }
        Log.e(f9824b, str2);
    }

    private boolean b(int i5, int i6, int i7) {
        String str;
        if (i5 >= 22) {
            if (i5 == 22) {
                if (i7 != 1) {
                    str = "rt version is " + String.format("%x", Integer.valueOf(i5)) + " can not support he version: " + i7;
                }
            } else if (i5 == 23 && i7 != 1 && i7 != 2) {
                return false;
            }
            return true;
        }
        str = "can not support he in rt version:" + String.format("%x02", Integer.valueOf(i5));
        Log.e(f9824b, str);
        return false;
    }

    @Override // com.appff.haptic.base.d
    public void a(File file, int i5, int i6, int i7, int i8) {
        if (Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            Log.d(f9824b, "looper:" + i5 + " interval:" + i6 + " amplitude:" + i7 + " freq:" + i8);
            StringBuilder sb = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else {
                        sb.append(readLine);
                    }
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            a(sb.toString(), i5, i6, i7, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01da, code lost:
    
        r0 = "intensity or frequency must between 0 and 100";
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0093, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f9824b, "relativeTime must between 0 and 50000");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0098, code lost:
    
        r20 = r7;
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0110, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.f9824b, r0);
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
    public void a(String str, int i5, int i6, int i7, int i8) {
        int i9;
        String str2;
        String str3;
        if (this.f9825c == null) {
            str3 = "Please call the init method";
        } else {
            Log.d(f9824b, "play new he api applyPatternHeWithString(String patternString, int loop,int interval,int amplitude,int freq)");
            if (i5 >= 1) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    boolean isNonFFVersionInFramework = Utils.isNonFFVersionInFramework();
                    if (isNonFFVersionInFramework) {
                        i9 = 0;
                    } else {
                        i9 = jSONObject.getJSONObject(Utils.HE_META_DATA_KEY).getInt(Utils.HE_VERSION_KEY);
                        int majorVersion = Utils.getMajorVersion();
                        if (!b(majorVersion, Utils.getMinorVersion(), i9)) {
                            str2 = "rt version check failed, MajorVersion:" + String.format("%x02", Integer.valueOf(majorVersion)) + " heVersion:" + i9;
                            Log.e(f9824b, str2);
                            return;
                        }
                    }
                    Class<?> cls = Integer.TYPE;
                    if (i9 == 1) {
                        int[] b5 = b(str);
                        if (b5 == null) {
                            str2 = "serialize he failed!! ,heVersion:" + i9;
                            Log.e(f9824b, str2);
                            return;
                        }
                        int length = b5.length;
                        try {
                            if (Build.VERSION.SDK_INT < 26) {
                                Log.e(f9824b, "The system is low than 26,does not support rt!!");
                                return;
                            }
                            Method method = this.f9827e.getMethod("createPatternHeWithParam", int[].class, cls, cls, cls, cls);
                            if (!isNonFFVersionInFramework) {
                                int[] iArr = new int[length + 1];
                                iArr[0] = i9;
                                System.arraycopy(b5, 0, iArr, 1, b5.length);
                                b5 = iArr;
                            }
                            this.f9825c.vibrate(j.a(method.invoke(null, b5, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8))));
                            return;
                        } catch (Exception e5) {
                            e5.printStackTrace();
                            Log.w(f9824b, "for createPatternHe, The system doesn't integrate rt software");
                            return;
                        }
                    }
                    if (i9 != 2) {
                        Log.e(f9824b, "unsupport he version heVersion:" + i9);
                        return;
                    }
                    e[] c5 = c(str);
                    if (c5 == null || c5.length == 0) {
                        str2 = "serialize he failed!!, heVersion:" + i9;
                        Log.e(f9824b, str2);
                        return;
                    }
                    int[] a5 = a(2, i9, c5.length, Process.myPid(), f9823a.getAndIncrement(), 0, c5);
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.f9825c.vibrate(j.a(this.f9827e.getMethod("createPatternHeWithParam", int[].class, cls, cls, cls, cls).invoke(null, a5, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8))));
                        } else {
                            Log.e(f9824b, "The system is low than 26,does not support rt!!");
                        }
                        return;
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        Log.w(f9824b, "for createPatternHe, The system doesn't integrate rt software");
                        return;
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return;
                }
            }
            str3 = "The minimum count of loop pattern is 1";
        }
        Log.e(f9824b, str3);
    }

    int[] a(int i5, int i6, int i7, int i8, int i9, int i10, e[] eVarArr) {
        int i11 = 0;
        for (e eVar : eVarArr) {
            i11 += eVar.b();
        }
        int i12 = 5;
        int[] iArr = new int[i11 + 5];
        Arrays.fill(iArr, 0);
        iArr[0] = i5;
        iArr[1] = i6;
        iArr[2] = i8;
        iArr[3] = i9;
        int i13 = (i7 & 65535) | iArr[4];
        iArr[4] = i13;
        iArr[4] = i13 | ((eVarArr.length << 16) & (-65536));
        for (e eVar2 : eVarArr) {
            int[] a5 = eVar2.a(i10);
            System.arraycopy(a5, 0, iArr, i12, a5.length);
            i12 += a5.length;
            i10++;
        }
        return iArr;
    }
}
