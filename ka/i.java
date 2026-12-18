package ka;

import android.opengl.GLES20;
import android.opengl.GLU;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    public static final class a {
        public a(String str) {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a[] f13390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c[] f13391c;
        public final HashMap d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final HashMap f13392e;

        public b(String str, String str2) {
            byte[] bArr;
            byte[] bArr2;
            int iGlCreateProgram = GLES20.glCreateProgram();
            this.f13389a = iGlCreateProgram;
            i.b();
            i.a(iGlCreateProgram, 35633, str);
            i.a(iGlCreateProgram, 35632, str2);
            GLES20.glLinkProgram(iGlCreateProgram);
            int i10 = 1;
            int[] iArr = {0};
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                String strValueOf = String.valueOf(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                Log.e("GlUtil", strValueOf.length() != 0 ? "Unable to link shader program: \n".concat(strValueOf) : new String("Unable to link shader program: \n"));
            }
            GLES20.glUseProgram(iGlCreateProgram);
            this.d = new HashMap();
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
            this.f13390b = new a[iArr2[0]];
            int i11 = 0;
            while (i11 < iArr2[0]) {
                int i12 = this.f13389a;
                int[] iArr3 = new int[i10];
                GLES20.glGetProgramiv(i12, 35722, iArr3, 0);
                int i13 = iArr3[0];
                byte[] bArr3 = new byte[i13];
                GLES20.glGetActiveAttrib(i12, i11, i13, new int[i10], 0, new int[i10], 0, new int[i10], 0, bArr3, 0);
                int i14 = 0;
                while (true) {
                    bArr2 = bArr3;
                    if (i14 >= i13) {
                        i14 = i13;
                        break;
                    } else {
                        if (bArr2[i14] == 0) {
                            break;
                        }
                        i14++;
                        bArr3 = bArr2;
                    }
                }
                String str3 = new String(bArr2, 0, i14);
                GLES20.glGetAttribLocation(i12, str3);
                a aVar = new a(str3);
                this.f13390b[i11] = aVar;
                this.d.put(str3, aVar);
                i11++;
                i10 = 1;
            }
            this.f13392e = new HashMap();
            int i15 = 1;
            int[] iArr4 = new int[1];
            GLES20.glGetProgramiv(this.f13389a, 35718, iArr4, 0);
            this.f13391c = new c[iArr4[0]];
            int i16 = 0;
            while (i16 < iArr4[0]) {
                int i17 = this.f13389a;
                int[] iArr5 = new int[i15];
                GLES20.glGetProgramiv(i17, 35719, iArr5, 0);
                int i18 = iArr5[0];
                byte[] bArr4 = new byte[i18];
                GLES20.glGetActiveUniform(i17, i16, i18, new int[i15], 0, new int[i15], 0, new int[i15], 0, bArr4, 0);
                int i19 = 0;
                while (true) {
                    bArr = bArr4;
                    if (i19 >= i18) {
                        i19 = i18;
                        break;
                    } else {
                        if (bArr[i19] == 0) {
                            break;
                        }
                        i19++;
                        bArr4 = bArr;
                    }
                }
                String str4 = new String(bArr, 0, i19);
                GLES20.glGetUniformLocation(i17, str4);
                c cVar = new c(str4);
                this.f13391c[i16] = cVar;
                this.f13392e.put(str4, cVar);
                i16++;
                i15 = 1;
            }
            i.b();
        }

        public final int a(String str) {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f13389a, str);
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
            i.b();
            return iGlGetAttribLocation;
        }
    }

    public static final class c {
        public c(String str) {
        }
    }

    public static void a(int i10, int i11, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            StringBuilder sb2 = new StringBuilder(str.length() + a.j.f(strGlGetShaderInfoLog, 10));
            sb2.append(strGlGetShaderInfoLog);
            sb2.append(", source: ");
            sb2.append(str);
            Log.e("GlUtil", sb2.toString());
        }
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        b();
    }

    public static void b() {
        int i10 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            Log.e("GlUtil", strValueOf.length() != 0 ? "glError: ".concat(strValueOf) : new String("glError: "));
            i10 = iGlGetError;
        }
        if (i10 != 0) {
            String strValueOf2 = String.valueOf(GLU.gluErrorString(i10));
            Log.e("GlUtil", strValueOf2.length() != 0 ? "glError: ".concat(strValueOf2) : new String("glError: "));
        }
    }

    public static FloatBuffer c(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }
}
