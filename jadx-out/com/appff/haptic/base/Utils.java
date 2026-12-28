package com.appff.haptic.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Utils {
    public static final int ANDROID_VERSIONCODE_O = 26;
    public static final int ANDROID_VERSIONCODE_Q = 29;
    public static final int CONTINUOUS_EVENT = 4096;
    public static final java.lang.String EVENT_KEY_DURATION = "Duration";
    public static final java.lang.String EVENT_KEY_EVENT = "Event";
    public static final java.lang.String EVENT_KEY_HE_CURVE = "Curve";
    public static final java.lang.String EVENT_KEY_HE_CURVE_POINT_TIME = "Time";
    public static final java.lang.String EVENT_KEY_HE_FREQUENCY = "Frequency";
    public static final java.lang.String EVENT_KEY_HE_INTENSITY = "Intensity";
    public static final java.lang.String EVENT_KEY_HE_PARAMETERS = "Parameters";
    public static final java.lang.String EVENT_KEY_HE_TYPE = "Type";
    public static final java.lang.String EVENT_KEY_RELATIVE_TIME = "RelativeTime";
    public static final java.lang.String EVENT_TYPE_HE_CONTINUOUS_NAME = "continuous";
    public static final java.lang.String EVENT_TYPE_HE_TRANSIENT_NAME = "transient";
    public static final int FORMAT_VERSION = 2;
    public static final int HE_CURVE_POINT_0_FREQUENCY = 7;
    public static final int HE_CURVE_POINT_0_INTENSITY = 6;
    public static final int HE_CURVE_POINT_0_TIME = 5;
    public static final int HE_DEFAULT_DURATION = 0;
    public static final int HE_DEFAULT_RELATIVE_TIME = 400;
    public static final int HE_DURATION = 4;
    public static final int HE_EVENT_DATA_LEN = 17;
    public static final int HE_FREQUENCY = 3;
    public static final int HE_INTENSITY = 2;
    public static final java.lang.String HE_META_DATA_KEY = "Metadata";
    public static final int HE_NON_RICH_TAP_DEFAULT_STOP_DURATION = 50;
    public static final int HE_NON_RICH_TAP_TRANSIENT_DEFAULT_DURATION = 65;
    public static final int HE_PRE_BAKED_MAX_AMPLITUDE = 100;
    public static final int HE_PRE_BAKED_MIN_AMPLITUDE = 1;
    public static final int HE_RELATIVE_TIME = 1;
    public static final int HE_TYPE = 0;
    public static final int HE_VALUE_LENGTH = 17;
    public static final java.lang.String HE_VERSION_KEY = "Version";
    public static final int MAX_DURATION = 30000;
    public static final int MAX_EVENT_COUNT = 16;
    public static final int MAX_SCALE = 100;
    public static final int MAX_STRENGTH_VALUE = 255;
    public static final int MIN_STRENGTH_VALUE = 0;
    public static final java.lang.String PATTERN_KEY_EVENT_VIB_ID = "Index";
    public static final java.lang.String PATTERN_KEY_PATTERN = "Pattern";
    public static final java.lang.String PATTERN_KEY_PATTERN_ABS_TIME = "AbsoluteTime";
    public static final java.lang.String PATTERN_KEY_PATTERN_DESC = "PatternDesc";
    public static final java.lang.String PATTERN_KEY_PATTERN_LIST = "PatternList";
    public static final java.lang.String SUFFIX_HE = ".he";
    public static final int TRANSIENT_EVENT = 4097;
    public static final int VIBRATION_EFFECT_SUPPORT_NO = 2;
    public static final int VIBRATION_EFFECT_SUPPORT_YES = 1;
    private static int mFFMajorVersion;
    private static int mFFMinorVersion;
    private static boolean mIsNonFFVersionInFramework;
    private static int mSeq;

    public static long byteArrayToLong(byte[] bArr) {
        int length = bArr.length;
        if (length == 1) {
            return bArr[0] & 255;
        }
        if (length == 2) {
            return (short) ((bArr[0] & 255) | ((bArr[1] & 255) << 8));
        }
        if (length == 4) {
            return (bArr[0] & 255) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
        }
        if (length != 8) {
            return 0L;
        }
        long j9 = bArr[7] & 255;
        long j10 = bArr[6] & 255;
        long j11 = bArr[5] & 255;
        return (bArr[0] & 255) | ((bArr[4] & 255) << 32) | (j9 << 56) | (j10 << 48) | (j11 << 40) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    public static boolean checkIfPatternHeFile(java.io.File file) {
        return validatePath(file.getPath(), SUFFIX_HE);
    }

    public static boolean fileMatchSuffix(java.lang.String str, java.lang.String str2) {
        if (android.text.TextUtils.isEmpty(str) || android.text.TextUtils.isEmpty(str.trim())) {
            return false;
        }
        return str.trim().toLowerCase(java.util.Locale.getDefault()).endsWith(str2);
    }

    public static int getMajorVersion() {
        return mFFMajorVersion;
    }

    public static int getMinorVersion() {
        return mFFMinorVersion;
    }

    public static java.lang.String getTransientJsonString(int i9, int i10) {
        return "{\"Metadata\":{\"Created\": \"2021-01-01\",\"Description\": \"Haptic editor design, for getting transient signal\",        \"Version\": 1},\"Pattern\":[{    \"Event\": {    \"Parameters\": {        \"Frequency\": " + i10 + ",\"Intensity\": " + i9 + "    },    \"Type\": \"transient\",    \"RelativeTime\": 0}}]}";
    }

    public static byte[] intToBytes(int i9) {
        return new byte[]{(byte) (i9 & MAX_STRENGTH_VALUE), (byte) ((i9 >> 8) & MAX_STRENGTH_VALUE), (byte) ((i9 >> 16) & MAX_STRENGTH_VALUE), (byte) ((i9 >> 24) & MAX_STRENGTH_VALUE)};
    }

    public static boolean isNonFFVersionInFramework() {
        return mIsNonFFVersionInFramework;
    }

    public static byte[] longToBytes(long j9) {
        return new byte[]{(byte) (j9 & 255), (byte) ((j9 >> 8) & 255), (byte) ((j9 >> 16) & 255), (byte) ((j9 >> 24) & 255), (byte) ((j9 >> 32) & 255), (byte) ((j9 >> 40) & 255), (byte) ((j9 >> 48) & 255), (byte) ((j9 >> 56) & 255)};
    }

    public static int setMajorVersion(int i9) {
        mFFMajorVersion = i9;
        return i9;
    }

    public static int setMinorVersion(int i9) {
        mFFMinorVersion = i9;
        return i9;
    }

    public static void setNonFFVersionInFramework(boolean z9) {
        mIsNonFFVersionInFramework = z9;
    }

    public static byte[] shortToBytes(short s9) {
        return new byte[]{(byte) (s9 & 255), (byte) ((s9 >> 8) & MAX_STRENGTH_VALUE)};
    }

    public static boolean validatePath(java.lang.String str, java.lang.String str2) {
        if (fileMatchSuffix(str, str2)) {
            return new java.io.File(str).exists();
        }
        return false;
    }

    public int[] bytesToInts(byte[] bArr) {
        int length = bArr.length;
        int[] iArr = new int[length % 4 == 0 ? length / 4 : (length / 4) + 1];
        int i9 = 4;
        while (i9 <= length) {
            iArr[(i9 / 4) - 1] = (bArr[i9 - 4] << 24) | ((bArr[i9 - 3] & MAX_STRENGTH_VALUE) << 16) | ((bArr[i9 - 2] & MAX_STRENGTH_VALUE) << 8) | (bArr[i9 - 1] & MAX_STRENGTH_VALUE);
            i9 += 4;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= (length + 4) - i9) {
                return iArr;
            }
            int i11 = (i9 / 4) - 1;
            if (i10 == 0) {
                iArr[i11] = (bArr[(i9 - 4) + i10] << (((r5 - i10) - 1) * 8)) | iArr[i11];
            } else {
                iArr[i11] = ((bArr[(i9 - 4) + i10] & MAX_STRENGTH_VALUE) << (((r5 - i10) - 1) * 8)) | iArr[i11];
            }
            i10++;
        }
    }
}
