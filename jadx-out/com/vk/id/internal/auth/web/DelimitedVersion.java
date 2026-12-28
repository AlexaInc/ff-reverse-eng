package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class DelimitedVersion implements java.lang.Comparable<com.vk.id.internal.auth.web.DelimitedVersion> {

    @org.jetbrains.annotations.NotNull
    private final long[] mNumericParts;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.DelimitedVersion.Companion Companion = new com.vk.id.internal.auth.web.DelimitedVersion.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int compareLongs(long j9, long j10) {
            if (j9 < j10) {
                return -1;
            }
            return j9 > j10 ? 1 : 0;
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.internal.auth.web.DelimitedVersion parse(java.lang.String str) {
            java.util.List k9;
            if (str == null) {
                return new com.vk.id.internal.auth.web.DelimitedVersion(new long[0]);
            }
            java.util.List j9 = new kotlin.text.Regex("[^0-9]+").j(str, 0);
            if (!j9.isEmpty()) {
                java.util.ListIterator listIterator = j9.listIterator(j9.size());
                while (listIterator.hasPrevious()) {
                    if (((java.lang.String) listIterator.previous()).length() != 0) {
                        k9 = kotlin.collections.CollectionsKt.j0(j9, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            k9 = kotlin.collections.CollectionsKt.k();
            java.lang.String[] strArr = (java.lang.String[]) k9.toArray(new java.lang.String[0]);
            long[] jArr = new long[strArr.length];
            int i9 = 0;
            for (java.lang.String str2 : strArr) {
                if (str2.length() != 0) {
                    jArr[i9] = java.lang.Long.parseLong(str2);
                    i9++;
                }
            }
            do {
                i9--;
                if (i9 < 0) {
                    break;
                }
            } while (jArr[i9] <= 0);
            int i10 = i9 + 1;
            long[] jArr2 = new long[i10];
            java.lang.System.arraycopy(jArr, 0, jArr2, 0, i10);
            return new com.vk.id.internal.auth.web.DelimitedVersion(jArr2);
        }

        private Companion() {
        }
    }

    public DelimitedVersion(@org.jetbrains.annotations.NotNull long[] mNumericParts) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mNumericParts, "mNumericParts");
        this.mNumericParts = mNumericParts;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof com.vk.id.internal.auth.web.DelimitedVersion) && compareTo((com.vk.id.internal.auth.web.DelimitedVersion) obj) == 0;
    }

    public int hashCode() {
        int i9 = 0;
        for (long j9 : this.mNumericParts) {
            i9 = (i9 * 92821) + ((int) j9);
        }
        return i9;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        if (this.mNumericParts.length == 0) {
            return "0";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.mNumericParts[0]);
        for (int i9 = 1; i9 < this.mNumericParts.length; i9++) {
            sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
            sb.append(this.mNumericParts[i9]);
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.lang.Comparable
    public int compareTo(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.web.DelimitedVersion other) {
        long[] jArr;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        int i9 = 0;
        while (true) {
            jArr = this.mNumericParts;
            if (i9 >= jArr.length) {
                break;
            }
            long[] jArr2 = other.mNumericParts;
            if (i9 >= jArr2.length) {
                break;
            }
            int compareLongs = Companion.compareLongs(jArr[i9], jArr2[i9]);
            if (compareLongs != 0) {
                return compareLongs;
            }
            i9++;
        }
        return Companion.compareLongs(jArr.length, other.mNumericParts.length);
    }
}
