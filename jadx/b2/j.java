package b2;

import android.text.TextUtils;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f8967a = new j();

    private j() {
    }

    public static final File a() {
        File file = new File(com.facebook.e.l().getFilesDir(), "facebook_ml/");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final Map c(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int available = fileInputStream.available();
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            byte[] bArr = new byte[available];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (available < 4) {
                return null;
            }
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, 4);
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            int i5 = wrap.getInt();
            int i6 = i5 + 4;
            if (available < i6) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(new String(bArr, 4, i5, Charsets.UTF_8));
            JSONArray names = jSONObject.names();
            int length = names.length();
            String[] strArr = new String[length];
            for (int i7 = 0; i7 < length; i7++) {
                strArr[i7] = names.getString(i7);
            }
            kotlin.collections.j.r(strArr);
            HashMap hashMap = new HashMap();
            for (int i8 = 0; i8 < length; i8++) {
                String str = strArr[i8];
                if (str != null) {
                    JSONArray jSONArray = jSONObject.getJSONArray(str);
                    int length2 = jSONArray.length();
                    int[] iArr = new int[length2];
                    int i9 = 1;
                    for (int i10 = 0; i10 < length2; i10++) {
                        int i11 = jSONArray.getInt(i10);
                        iArr[i10] = i11;
                        i9 *= i11;
                    }
                    int i12 = i9 * 4;
                    int i13 = i6 + i12;
                    if (i13 > available) {
                        return null;
                    }
                    ByteBuffer wrap2 = ByteBuffer.wrap(bArr, i6, i12);
                    wrap2.order(ByteOrder.LITTLE_ENDIAN);
                    C0553a c0553a = new C0553a(iArr);
                    wrap2.asFloatBuffer().get(c0553a.a(), 0, i9);
                    hashMap.put(str, c0553a);
                    i6 = i13;
                }
            }
            return hashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        int length = str.length() - 1;
        int i5 = 0;
        boolean z5 = false;
        while (i5 <= length) {
            boolean z6 = Intrinsics.f(str.charAt(!z5 ? i5 : length), 32) <= 0;
            if (z5) {
                if (!z6) {
                    break;
                }
                length--;
            } else if (z6) {
                i5++;
            } else {
                z5 = true;
            }
        }
        String join = TextUtils.join(" ", (String[]) new Regex("\\s+").j(str.subSequence(i5, length + 1).toString(), 0).toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(join, "join(...)");
        return join;
    }

    public final int[] d(String str, int i5) {
        Intrinsics.checkNotNullParameter(str, "texts");
        int[] iArr = new int[i5];
        String b5 = b(str);
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        byte[] bytes = b5.getBytes(forName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 < bytes.length) {
                iArr[i6] = bytes[i6] & 255;
            } else {
                iArr[i6] = 0;
            }
        }
        return iArr;
    }
}
