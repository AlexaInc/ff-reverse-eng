package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f25108a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f25109b;

    /* renamed from: c, reason: collision with root package name */
    public final char f25110c;

    /* renamed from: d, reason: collision with root package name */
    public j$.time.format.m f25111d;

    /* renamed from: e, reason: collision with root package name */
    public j$.time.format.m f25112e;

    public boolean b(char c9, char c10) {
        return c9 == c10;
    }

    public m(java.lang.String str, java.lang.String str2, j$.time.format.m mVar) {
        this.f25108a = str;
        this.f25109b = str2;
        this.f25111d = mVar;
        if (str.isEmpty()) {
            this.f25110c = (char) 65535;
        } else {
            this.f25110c = this.f25108a.charAt(0);
        }
    }

    public final java.lang.String c(java.lang.CharSequence charSequence, java.text.ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f25108a.length() + index;
        j$.time.format.m mVar = this.f25111d;
        if (mVar != null && length2 != length) {
            while (true) {
                if (b(mVar.f25110c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    java.lang.String c9 = mVar.c(charSequence, parsePosition);
                    if (c9 != null) {
                        return c9;
                    }
                } else {
                    mVar = mVar.f25112e;
                    if (mVar == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.f25109b;
    }

    public j$.time.format.m d(java.lang.String str, java.lang.String str2, j$.time.format.m mVar) {
        return new j$.time.format.m(str, str2, mVar);
    }

    public boolean e(java.lang.CharSequence charSequence, int i9, int i10) {
        if (charSequence instanceof java.lang.String) {
            return ((java.lang.String) charSequence).startsWith(this.f25108a, i9);
        }
        int length = this.f25108a.length();
        if (length > i10 - i9) {
            return false;
        }
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i13 = i11 + 1;
            int i14 = i9 + 1;
            if (!b(this.f25108a.charAt(i11), charSequence.charAt(i9))) {
                return false;
            }
            i9 = i14;
            length = i12;
            i11 = i13;
        }
    }

    public final boolean a(java.lang.String str, java.lang.String str2) {
        int i9 = 0;
        while (i9 < str.length() && i9 < this.f25108a.length() && b(str.charAt(i9), this.f25108a.charAt(i9))) {
            i9++;
        }
        if (i9 == this.f25108a.length()) {
            if (i9 < str.length()) {
                java.lang.String substring = str.substring(i9);
                for (j$.time.format.m mVar = this.f25111d; mVar != null; mVar = mVar.f25112e) {
                    if (b(mVar.f25110c, substring.charAt(0))) {
                        return mVar.a(substring, str2);
                    }
                }
                j$.time.format.m d9 = d(substring, str2, null);
                d9.f25112e = this.f25111d;
                this.f25111d = d9;
                return true;
            }
            this.f25109b = str2;
            return true;
        }
        j$.time.format.m d10 = d(this.f25108a.substring(i9), this.f25109b, this.f25111d);
        this.f25108a = str.substring(0, i9);
        this.f25111d = d10;
        if (i9 < str.length()) {
            this.f25111d.f25112e = d(str.substring(i9), str2, null);
            this.f25109b = null;
            return true;
        }
        this.f25109b = str2;
        return true;
    }
}
