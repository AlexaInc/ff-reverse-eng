package m7;

/* renamed from: m7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2956b {

    /* renamed from: f, reason: collision with root package name */
    private static java.lang.String f28900f = "RecorderProfile";

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f28901g = {6, 5, 4};

    /* renamed from: h, reason: collision with root package name */
    private static final java.util.Map f28902h;

    /* renamed from: i, reason: collision with root package name */
    private static final java.util.EnumMap f28903i;

    /* renamed from: a, reason: collision with root package name */
    public int f28904a;

    /* renamed from: b, reason: collision with root package name */
    public int f28905b;

    /* renamed from: c, reason: collision with root package name */
    public int f28906c;

    /* renamed from: d, reason: collision with root package name */
    public int f28907d;

    /* renamed from: e, reason: collision with root package name */
    public int f28908e;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        f28902h = hashMap;
        java.util.EnumMap enumMap = new java.util.EnumMap(o7.EnumC3059j.class);
        f28903i = enumMap;
        enumMap.put((java.util.EnumMap) o7.EnumC3059j.QUALITY_MATCH_SCREEN_SIZE, (o7.EnumC3059j) 6);
        enumMap.put((java.util.EnumMap) o7.EnumC3059j.QUALITY_1080P, (o7.EnumC3059j) 6);
        enumMap.put((java.util.EnumMap) o7.EnumC3059j.QUALITY_720P, (o7.EnumC3059j) 5);
        enumMap.put((java.util.EnumMap) o7.EnumC3059j.QUALITY_480P, (o7.EnumC3059j) 4);
        hashMap.put(1, 4000000);
        hashMap.put(6, 4000000);
        hashMap.put(5, 1500000);
        hashMap.put(4, 1200000);
        hashMap.put(0, 400000);
    }

    private static android.media.CamcorderProfile a(o7.EnumC3059j enumC3059j) {
        android.util.Log.d(f28900f, "getCamCorderProfile Preferred Type : " + enumC3059j);
        o7.EnumC3059j[] values = o7.EnumC3059j.values();
        for (int ordinal = enumC3059j.ordinal(); ordinal < values.length; ordinal++) {
            java.lang.Integer num = (java.lang.Integer) f28903i.get(values[ordinal]);
            if (num != null && android.media.CamcorderProfile.hasProfile(num.intValue())) {
                return android.media.CamcorderProfile.get(num.intValue());
            }
        }
        return android.media.CamcorderProfile.get(0);
    }

    private static int b(int i9, int i10) {
        java.util.Map map = f28902h;
        return map.containsKey(java.lang.Integer.valueOf(i9)) ? ((java.lang.Integer) map.get(java.lang.Integer.valueOf(i9))).intValue() : i10;
    }

    public static m7.C2956b c(android.content.Context context, o7.EnumC3059j enumC3059j, boolean z9) {
        int i9;
        new m7.C2956b();
        android.util.Log.d(f28900f, "getRecorderProfile : " + enumC3059j);
        android.media.CamcorderProfile a9 = a(enumC3059j);
        android.util.Log.d(f28900f, "Camcorder profile : " + a9.quality);
        m7.C2956b c2956b = new m7.C2956b();
        android.graphics.Point l9 = p7.AbstractC3124c.l(context);
        boolean q9 = p7.AbstractC3124c.q(context);
        int i10 = q9 ? a9.videoFrameWidth : a9.videoFrameHeight;
        int i11 = q9 ? a9.videoFrameHeight : a9.videoFrameWidth;
        int i12 = l9.x;
        if (i10 >= i12 && i11 >= (i9 = l9.y)) {
            c2956b.f28905b = i12;
            c2956b.f28906c = i9;
            android.util.Log.d(f28900f, "Setting the screen size : " + l9.x + "   " + l9.y);
        } else if (q9) {
            i10 = (i12 * i11) / l9.y;
        } else {
            i11 = (l9.y * i10) / i12;
        }
        if (i10 % 2 != 0) {
            i10++;
        }
        if (i11 % 2 != 0) {
            i11++;
        }
        c2956b.f28905b = i10;
        c2956b.f28906c = i11;
        if (z9) {
            c2956b.f28908e = a9.videoBitRate;
        } else {
            c2956b.f28908e = b(a9.quality, 4000000);
        }
        c2956b.f28907d = a9.videoFrameRate;
        c2956b.f28904a = a9.quality;
        android.util.Log.d(f28900f, "Bit rate : " + c2956b.f28908e + " Frame Rate : " + c2956b.f28907d + " Profile Quality : " + c2956b.f28904a + " Width : " + c2956b.f28905b + " Height : " + c2956b.f28906c + "  screen size : " + l9.x + "   " + l9.y);
        return c2956b;
    }

    public java.lang.String toString() {
        return "Width : " + this.f28905b + " Height : " + this.f28906c + " Bitrate : " + this.f28908e + " FrameRate : " + this.f28907d;
    }
}
