package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {
    public static final android.os.Bundle a(kotlin.Pair... pairArr) {
        android.os.Bundle bundle = new android.os.Bundle(pairArr.length);
        for (kotlin.Pair pair : pairArr) {
            java.lang.String str = (java.lang.String) pair.a();
            java.lang.Object b9 = pair.b();
            if (b9 == null) {
                bundle.putString(str, null);
            } else if (b9 instanceof java.lang.Boolean) {
                bundle.putBoolean(str, ((java.lang.Boolean) b9).booleanValue());
            } else if (b9 instanceof java.lang.Byte) {
                bundle.putByte(str, ((java.lang.Number) b9).byteValue());
            } else if (b9 instanceof java.lang.Character) {
                bundle.putChar(str, ((java.lang.Character) b9).charValue());
            } else if (b9 instanceof java.lang.Double) {
                bundle.putDouble(str, ((java.lang.Number) b9).doubleValue());
            } else if (b9 instanceof java.lang.Float) {
                bundle.putFloat(str, ((java.lang.Number) b9).floatValue());
            } else if (b9 instanceof java.lang.Integer) {
                bundle.putInt(str, ((java.lang.Number) b9).intValue());
            } else if (b9 instanceof java.lang.Long) {
                bundle.putLong(str, ((java.lang.Number) b9).longValue());
            } else if (b9 instanceof java.lang.Short) {
                bundle.putShort(str, ((java.lang.Number) b9).shortValue());
            } else if (b9 instanceof android.os.Bundle) {
                bundle.putBundle(str, (android.os.Bundle) b9);
            } else if (b9 instanceof java.lang.CharSequence) {
                bundle.putCharSequence(str, (java.lang.CharSequence) b9);
            } else if (b9 instanceof android.os.Parcelable) {
                bundle.putParcelable(str, (android.os.Parcelable) b9);
            } else if (b9 instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) b9);
            } else if (b9 instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) b9);
            } else if (b9 instanceof char[]) {
                bundle.putCharArray(str, (char[]) b9);
            } else if (b9 instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) b9);
            } else if (b9 instanceof float[]) {
                bundle.putFloatArray(str, (float[]) b9);
            } else if (b9 instanceof int[]) {
                bundle.putIntArray(str, (int[]) b9);
            } else if (b9 instanceof long[]) {
                bundle.putLongArray(str, (long[]) b9);
            } else if (b9 instanceof short[]) {
                bundle.putShortArray(str, (short[]) b9);
            } else if (b9 instanceof java.lang.Object[]) {
                java.lang.Class<?> componentType = b9.getClass().getComponentType();
                kotlin.jvm.internal.Intrinsics.c(componentType);
                if (android.os.Parcelable.class.isAssignableFrom(componentType)) {
                    kotlin.jvm.internal.Intrinsics.d(b9, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(str, (android.os.Parcelable[]) b9);
                } else if (java.lang.String.class.isAssignableFrom(componentType)) {
                    kotlin.jvm.internal.Intrinsics.d(b9, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(str, (java.lang.String[]) b9);
                } else if (java.lang.CharSequence.class.isAssignableFrom(componentType)) {
                    kotlin.jvm.internal.Intrinsics.d(b9, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(str, (java.lang.CharSequence[]) b9);
                } else {
                    if (!java.io.Serializable.class.isAssignableFrom(componentType)) {
                        throw new java.lang.IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (java.io.Serializable) b9);
                }
            } else if (b9 instanceof java.io.Serializable) {
                bundle.putSerializable(str, (java.io.Serializable) b9);
            } else if (b9 instanceof android.os.IBinder) {
                bundle.putBinder(str, (android.os.IBinder) b9);
            } else if (b9 instanceof android.util.Size) {
                R.a.a(bundle, str, (android.util.Size) b9);
            } else {
                if (!(b9 instanceof android.util.SizeF)) {
                    throw new java.lang.IllegalArgumentException("Illegal value type " + b9.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                R.a.b(bundle, str, (android.util.SizeF) b9);
            }
        }
        return bundle;
    }
}
