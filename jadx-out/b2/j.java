package b2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final b2.j f11933a = new b2.j();

    private j() {
    }

    public static final java.io.File a() {
        java.io.File file = new java.io.File(com.facebook.e.l().getFilesDir(), "facebook_ml/");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final java.util.Map c(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            int available = fileInputStream.available();
            java.io.DataInputStream dataInputStream = new java.io.DataInputStream(fileInputStream);
            byte[] bArr = new byte[available];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (available < 4) {
                return null;
            }
            java.nio.ByteBuffer wrap = java.nio.ByteBuffer.wrap(bArr, 0, 4);
            wrap.order(java.nio.ByteOrder.LITTLE_ENDIAN);
            int i9 = wrap.getInt();
            int i10 = i9 + 4;
            if (available < i10) {
                return null;
            }
            org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(bArr, 4, i9, kotlin.text.Charsets.UTF_8));
            org.json.JSONArray names = jSONObject.names();
            int length = names.length();
            java.lang.String[] strArr = new java.lang.String[length];
            for (int i11 = 0; i11 < length; i11++) {
                strArr[i11] = names.getString(i11);
            }
            kotlin.collections.AbstractC2701j.r(strArr);
            java.util.HashMap hashMap = new java.util.HashMap();
            for (int i12 = 0; i12 < length; i12++) {
                java.lang.String str = strArr[i12];
                if (str != null) {
                    org.json.JSONArray jSONArray = jSONObject.getJSONArray(str);
                    int length2 = jSONArray.length();
                    int[] iArr = new int[length2];
                    int i13 = 1;
                    for (int i14 = 0; i14 < length2; i14++) {
                        int i15 = jSONArray.getInt(i14);
                        iArr[i14] = i15;
                        i13 *= i15;
                    }
                    int i16 = i13 * 4;
                    int i17 = i10 + i16;
                    if (i17 > available) {
                        return null;
                    }
                    java.nio.ByteBuffer wrap2 = java.nio.ByteBuffer.wrap(bArr, i10, i16);
                    wrap2.order(java.nio.ByteOrder.LITTLE_ENDIAN);
                    b2.C0891a c0891a = new b2.C0891a(iArr);
                    wrap2.asFloatBuffer().get(c0891a.a(), 0, i13);
                    hashMap.put(str, c0891a);
                    i10 = i17;
                }
            }
            return hashMap;
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public final java.lang.String b(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "str");
        int length = str.length() - 1;
        int i9 = 0;
        boolean z9 = false;
        while (i9 <= length) {
            boolean z10 = kotlin.jvm.internal.Intrinsics.f(str.charAt(!z9 ? i9 : length), 32) <= 0;
            if (z9) {
                if (!z10) {
                    break;
                }
                length--;
            } else if (z10) {
                i9++;
            } else {
                z9 = true;
            }
        }
        java.lang.String join = android.text.TextUtils.join(" ", (java.lang.String[]) new kotlin.text.Regex("\\s+").j(str.subSequence(i9, length + 1).toString(), 0).toArray(new java.lang.String[0]));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(join, "join(...)");
        return join;
    }

    public final int[] d(java.lang.String texts, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(texts, "texts");
        int[] iArr = new int[i9];
        java.lang.String b9 = b(texts);
        java.nio.charset.Charset forName = java.nio.charset.Charset.forName("UTF-8");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        byte[] bytes = b9.getBytes(forName);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 < bytes.length) {
                iArr[i10] = bytes[i10] & 255;
            } else {
                iArr[i10] = 0;
            }
        }
        return iArr;
    }
}
