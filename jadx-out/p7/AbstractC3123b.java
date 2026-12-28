package p7;

/* renamed from: p7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3123b {
    public static int a(java.lang.String str, java.lang.String str2) {
        int e9 = e(b(35633, str), b(35632, str2));
        f(e9);
        return e9;
    }

    public static int b(int i9, java.lang.String str) {
        int glCreateShader = android.opengl.GLES20.glCreateShader(i9);
        if (glCreateShader == 0) {
            return 0;
        }
        android.opengl.GLES20.glShaderSource(glCreateShader, str);
        android.opengl.GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        android.opengl.GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        android.opengl.GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    public static int c() {
        android.util.Log.d("FBOUtils", "start createFBO");
        int[] iArr = new int[1];
        android.opengl.GLES20.glGenFramebuffers(1, iArr, 0);
        android.util.Log.d("FBOUtils", "end createFBO");
        return iArr[0];
    }

    public static int d() {
        android.util.Log.d("FBOUtils", "start createVideoTextureID");
        int[] iArr = new int[1];
        android.opengl.GLES20.glGenTextures(1, iArr, 0);
        android.opengl.GLES20.glBindTexture(36197, iArr[0]);
        android.opengl.GLES20.glTexParameteri(36197, 10241, 9729);
        android.opengl.GLES20.glTexParameteri(36197, protocommon.Common.EProtocol.ProtoSize.MAXMTPPACKETSIZE_VALUE, 9729);
        android.opengl.GLES20.glTexParameteri(36197, 10242, 33071);
        android.opengl.GLES20.glTexParameteri(36197, 10243, 33071);
        android.util.Log.d("FBOUtils", "end create2DTextureId");
        return iArr[0];
    }

    public static int e(int i9, int i10) {
        int glCreateProgram = android.opengl.GLES20.glCreateProgram();
        if (glCreateProgram == 0) {
            return 0;
        }
        android.opengl.GLES20.glAttachShader(glCreateProgram, i9);
        android.opengl.GLES20.glAttachShader(glCreateProgram, i10);
        android.opengl.GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        android.opengl.GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateProgram;
        }
        android.opengl.GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    public static boolean f(int i9) {
        android.opengl.GLES20.glValidateProgram(i9);
        int[] iArr = new int[1];
        android.opengl.GLES20.glGetProgramiv(i9, 35715, iArr, 0);
        return iArr[0] != 0;
    }
}
