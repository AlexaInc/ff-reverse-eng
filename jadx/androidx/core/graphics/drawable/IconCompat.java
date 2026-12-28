package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f6251k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f6252a;

    /* renamed from: b, reason: collision with root package name */
    Object f6253b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f6254c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f6255d;

    /* renamed from: e, reason: collision with root package name */
    public int f6256e;

    /* renamed from: f, reason: collision with root package name */
    public int f6257f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f6258g;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f6259h;

    /* renamed from: i, reason: collision with root package name */
    public String f6260i;

    /* renamed from: j, reason: collision with root package name */
    public String f6261j;

    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e5) {
                Log.e("IconCompat", "Unable to get icon resource", e5);
                return 0;
            } catch (NoSuchMethodException e6) {
                Log.e("IconCompat", "Unable to get icon resource", e6);
                return 0;
            } catch (InvocationTargetException e7) {
                Log.e("IconCompat", "Unable to get icon resource", e7);
                return 0;
            }
        }

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e5) {
                Log.e("IconCompat", "Unable to get icon package", e5);
                return null;
            } catch (NoSuchMethodException e6) {
                Log.e("IconCompat", "Unable to get icon package", e6);
                return null;
            } catch (InvocationTargetException e7) {
                Log.e("IconCompat", "Unable to get icon package", e7);
                return null;
            }
        }

        static int c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e5) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e5);
                return -1;
            } catch (NoSuchMethodException e6) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e6);
                return -1;
            } catch (InvocationTargetException e7) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e7);
                return -1;
            }
        }

        static Uri d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e5) {
                Log.e("IconCompat", "Unable to get icon uri", e5);
                return null;
            } catch (NoSuchMethodException e6) {
                Log.e("IconCompat", "Unable to get icon uri", e6);
                return null;
            } catch (InvocationTargetException e7) {
                Log.e("IconCompat", "Unable to get icon uri", e7);
                return null;
            }
        }

        static Icon e(IconCompat iconCompat, Context context) {
            Icon createWithBitmap;
            switch (iconCompat.f6252a) {
                case -1:
                    return (Icon) iconCompat.f6253b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f6253b);
                    break;
                case 2:
                    createWithBitmap = Icon.createWithResource(iconCompat.f(), iconCompat.f6256e);
                    break;
                case 3:
                    createWithBitmap = Icon.createWithData((byte[]) iconCompat.f6253b, iconCompat.f6256e, iconCompat.f6257f);
                    break;
                case 4:
                    createWithBitmap = Icon.createWithContentUri((String) iconCompat.f6253b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT < 26) {
                        createWithBitmap = Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f6253b, false));
                        break;
                    } else {
                        createWithBitmap = b.a((Bitmap) iconCompat.f6253b);
                        break;
                    }
                case 6:
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 30) {
                        createWithBitmap = d.a(iconCompat.h());
                        break;
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                        }
                        InputStream i6 = iconCompat.i(context);
                        if (i6 == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                        }
                        if (i5 < 26) {
                            createWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(i6), false));
                            break;
                        } else {
                            createWithBitmap = b.a(BitmapFactory.decodeStream(i6));
                            break;
                        }
                    }
            }
            ColorStateList colorStateList = iconCompat.f6258g;
            if (colorStateList != null) {
                createWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f6259h;
            if (mode != IconCompat.f6251k) {
                createWithBitmap.setTintMode(mode);
            }
            return createWithBitmap;
        }
    }

    static class b {
        static Icon a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f6252a = -1;
        this.f6254c = null;
        this.f6255d = null;
        this.f6256e = 0;
        this.f6257f = 0;
        this.f6258g = null;
        this.f6259h = f6251k;
        this.f6260i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z5) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f5 = min;
        float f6 = 0.5f * f5;
        float f7 = 0.9166667f * f6;
        if (z5) {
            float f8 = 0.010416667f * f5;
            paint.setColor(0);
            paint.setShadowLayer(f8, 0.0f, f5 * 0.020833334f, 1023410176);
            canvas.drawCircle(f6, f6, f7, paint);
            paint.setShadowLayer(f8, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f6, f6, f7, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f6, f6, f7, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        V.b.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f6253b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i5) {
        V.b.c(str);
        if (i5 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f6256e = i5;
        if (resources != null) {
            try {
                iconCompat.f6253b = resources.getResourceName(i5);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f6253b = str;
        }
        iconCompat.f6261j = str;
        return iconCompat;
    }

    private static String n(int i5) {
        switch (i5) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap d() {
        int i5 = this.f6252a;
        if (i5 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f6253b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i5 == 1) {
            return (Bitmap) this.f6253b;
        }
        if (i5 == 5) {
            return a((Bitmap) this.f6253b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i5 = this.f6252a;
        if (i5 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.a(this.f6253b);
        }
        if (i5 == 2) {
            return this.f6256e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String f() {
        int i5 = this.f6252a;
        if (i5 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.b(this.f6253b);
        }
        if (i5 == 2) {
            String str = this.f6261j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f6253b).split(":", -1)[0] : this.f6261j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i5 = this.f6252a;
        return (i5 != -1 || Build.VERSION.SDK_INT < 23) ? i5 : a.c(this.f6253b);
    }

    public Uri h() {
        int i5 = this.f6252a;
        if (i5 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.d(this.f6253b);
        }
        if (i5 == 4 || i5 == 6) {
            return Uri.parse((String) this.f6253b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream i(Context context) {
        Uri h5 = h();
        String scheme = h5.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(h5);
            } catch (Exception e5) {
                Log.w("IconCompat", "Unable to load image from URI: " + h5, e5);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f6253b));
        } catch (FileNotFoundException e6) {
            Log.w("IconCompat", "Unable to load image from path: " + h5, e6);
            return null;
        }
    }

    public void j() {
        this.f6259h = PorterDuff.Mode.valueOf(this.f6260i);
        switch (this.f6252a) {
            case -1:
                Parcelable parcelable = this.f6255d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f6253b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f6255d;
                if (parcelable2 != null) {
                    this.f6253b = parcelable2;
                    return;
                }
                byte[] bArr = this.f6254c;
                this.f6253b = bArr;
                this.f6252a = 3;
                this.f6256e = 0;
                this.f6257f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f6254c, Charset.forName("UTF-16"));
                this.f6253b = str;
                if (this.f6252a == 2 && this.f6261j == null) {
                    this.f6261j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f6253b = this.f6254c;
                return;
        }
    }

    public void k(boolean z5) {
        this.f6260i = this.f6259h.name();
        switch (this.f6252a) {
            case -1:
                if (z5) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f6255d = (Parcelable) this.f6253b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z5) {
                    this.f6255d = (Parcelable) this.f6253b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f6253b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f6254c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f6254c = ((String) this.f6253b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f6254c = (byte[]) this.f6253b;
                return;
            case 4:
            case 6:
                this.f6254c = this.f6253b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Icon l() {
        return m(null);
    }

    public Icon m(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.e(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public String toString() {
        if (this.f6252a == -1) {
            return String.valueOf(this.f6253b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(n(this.f6252a));
        switch (this.f6252a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f6253b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f6253b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f6261j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f6256e);
                if (this.f6257f != 0) {
                    sb.append(" off=");
                    sb.append(this.f6257f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f6253b);
                break;
        }
        if (this.f6258g != null) {
            sb.append(" tint=");
            sb.append(this.f6258g);
        }
        if (this.f6259h != f6251k) {
            sb.append(" mode=");
            sb.append(this.f6259h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i5) {
        this.f6254c = null;
        this.f6255d = null;
        this.f6256e = 0;
        this.f6257f = 0;
        this.f6258g = null;
        this.f6259h = f6251k;
        this.f6260i = null;
        this.f6252a = i5;
    }
}
