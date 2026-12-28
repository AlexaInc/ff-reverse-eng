package k6;

/* renamed from: k6.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2678d {

    /* renamed from: a, reason: collision with root package name */
    private static final k6.C2678d f27284a = new k6.C2678d();

    private C2678d() {
    }

    public static java.nio.ByteBuffer a(java.nio.ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return java.nio.ByteBuffer.wrap(bArr);
    }

    public static k6.C2678d d() {
        return f27284a;
    }

    public static java.nio.ByteBuffer f(java.nio.ByteBuffer byteBuffer, boolean z9) {
        int i9;
        byteBuffer.rewind();
        int limit = byteBuffer.limit();
        int i10 = limit / 6;
        java.nio.ByteBuffer allocate = z9 ? java.nio.ByteBuffer.allocate(limit) : java.nio.ByteBuffer.allocateDirect(limit);
        int i11 = 0;
        while (true) {
            i9 = i10 * 4;
            if (i11 >= i9) {
                break;
            }
            allocate.put(i11, byteBuffer.get(i11));
            i11++;
        }
        for (int i12 = 0; i12 < i10 + i10; i12++) {
            allocate.put(i9 + i12, byteBuffer.get(((i12 % 2) * i10) + i9 + (i12 / 2)));
        }
        return allocate;
    }

    public static android.graphics.Bitmap g(android.graphics.Bitmap bitmap, int i9, int i10, int i11) {
        if (i9 == 0) {
            return android.graphics.Bitmap.createBitmap(bitmap, 0, 0, i10, i11);
        }
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postRotate(i9);
        return android.graphics.Bitmap.createBitmap(bitmap, 0, 0, i10, i11, matrix, true);
    }

    private static final void h(android.media.Image.Plane plane, int i9, int i10, byte[] bArr, int i11, int i12) {
        java.nio.ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int limit = ((buffer.limit() + plane.getRowStride()) - 1) / plane.getRowStride();
        if (limit == 0) {
            return;
        }
        int i13 = i9 / (i10 / limit);
        int i14 = 0;
        for (int i15 = 0; i15 < limit; i15++) {
            int i16 = i14;
            for (int i17 = 0; i17 < i13; i17++) {
                bArr[i11] = buffer.get(i16);
                i11 += i12;
                i16 += plane.getPixelStride();
            }
            i14 += plane.getRowStride();
        }
    }

    public android.graphics.Bitmap b(android.media.Image image, int i9) {
        z3.AbstractC3519k.b(image.getFormat() == 256, "Only JPEG is supported now");
        android.media.Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length != 1) {
            throw new java.lang.IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
        }
        java.nio.ByteBuffer buffer = planes[0].getBuffer();
        buffer.rewind();
        int remaining = buffer.remaining();
        byte[] bArr = new byte[remaining];
        buffer.get(bArr);
        android.graphics.Bitmap decodeByteArray = android.graphics.BitmapFactory.decodeByteArray(bArr, 0, remaining);
        return g(decodeByteArray, i9, decodeByteArray.getWidth(), decodeByteArray.getHeight());
    }

    public java.nio.ByteBuffer c(j6.C2366a c2366a, boolean z9) {
        android.graphics.Bitmap.Config config;
        int f9 = c2366a.f();
        if (f9 != -1) {
            if (f9 == 17) {
                return z9 ? a((java.nio.ByteBuffer) z3.AbstractC3519k.l(c2366a.d())) : (java.nio.ByteBuffer) z3.AbstractC3519k.l(c2366a.d());
            }
            if (f9 == 35) {
                return e((android.media.Image.Plane[]) z3.AbstractC3519k.l(c2366a.i()), c2366a.k(), c2366a.g());
            }
            if (f9 == 842094169) {
                return f((java.nio.ByteBuffer) z3.AbstractC3519k.l(c2366a.d()), z9);
            }
            throw new Z5.a("Unsupported image format", 13);
        }
        android.graphics.Bitmap bitmap = (android.graphics.Bitmap) z3.AbstractC3519k.l(c2366a.c());
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            android.graphics.Bitmap.Config config2 = bitmap.getConfig();
            config = android.graphics.Bitmap.Config.HARDWARE;
            if (config2 == config) {
                bitmap = bitmap.copy(android.graphics.Bitmap.Config.ARGB_8888, bitmap.isMutable());
            }
        }
        android.graphics.Bitmap bitmap2 = bitmap;
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int i9 = width * height;
        int[] iArr = new int[i9];
        bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
        int ceil = (int) java.lang.Math.ceil(height / 2.0d);
        int ceil2 = ((ceil + ceil) * ((int) java.lang.Math.ceil(width / 2.0d))) + i9;
        java.nio.ByteBuffer allocate = z9 ? java.nio.ByteBuffer.allocate(ceil2) : java.nio.ByteBuffer.allocateDirect(ceil2);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < height; i12++) {
            int i13 = 0;
            while (i13 < width) {
                int i14 = iArr[i11];
                int i15 = i14 >> 16;
                int i16 = i14 >> 8;
                int i17 = i14 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
                int i18 = i10 + 1;
                int i19 = i15 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
                int i20 = i16 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
                allocate.put(i10, (byte) java.lang.Math.min(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE, (((((i19 * 66) + (i20 * 129)) + (i17 * 25)) + 128) >> 8) + 16));
                if (i12 % 2 == 0 && i11 % 2 == 0) {
                    int i21 = ((((i19 * 112) - (i20 * 94)) - (i17 * 18)) + 128) >> 8;
                    int i22 = (((((i19 * (-38)) - (i20 * 74)) + (i17 * 112)) + 128) >> 8) + 128;
                    int i23 = i9 + 1;
                    allocate.put(i9, (byte) java.lang.Math.min(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE, i21 + 128));
                    i9 += 2;
                    allocate.put(i23, (byte) java.lang.Math.min(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE, i22));
                }
                i11++;
                i13++;
                i10 = i18;
            }
        }
        return allocate;
    }

    public java.nio.ByteBuffer e(android.media.Image.Plane[] planeArr, int i9, int i10) {
        int i11 = i9 * i10;
        int i12 = i11 / 4;
        byte[] bArr = new byte[i12 + i12 + i11];
        java.nio.ByteBuffer buffer = planeArr[1].getBuffer();
        java.nio.ByteBuffer buffer2 = planeArr[2].getBuffer();
        int position = buffer2.position();
        int limit = buffer.limit();
        buffer2.position(position + 1);
        buffer.limit(limit - 1);
        int i13 = (i11 + i11) / 4;
        boolean z9 = buffer2.remaining() == i13 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(position);
        buffer.limit(limit);
        if (z9) {
            planeArr[0].getBuffer().get(bArr, 0, i11);
            java.nio.ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i11, 1);
            buffer3.get(bArr, i11 + 1, i13 - 1);
        } else {
            h(planeArr[0], i9, i10, bArr, 0, 1);
            h(planeArr[1], i9, i10, bArr, i11 + 1, 2);
            h(planeArr[2], i9, i10, bArr, i11, 2);
        }
        return java.nio.ByteBuffer.wrap(bArr);
    }
}
