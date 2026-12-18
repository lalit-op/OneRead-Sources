package ma;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.j0;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import ka.q;
import ka.v;
import la.i;

/* JADX INFO: loaded from: classes.dex */
public final class h implements i, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SurfaceTexture f14448j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f14451m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f14440a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f14441b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f14442c = new f();
    public final c d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v<Long> f14443e = new v<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v<d> f14444f = new v<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f14445g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f14446h = new float[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile int f14449k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14450l = -1;

    public final void a(float[] fArr) {
        float[] fArr2;
        Long lD;
        GLES20.glClear(16384);
        ka.i.b();
        if (this.f14440a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = this.f14448j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            ka.i.b();
            if (this.f14441b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f14445g, 0);
            }
            long timestamp = this.f14448j.getTimestamp();
            v<Long> vVar = this.f14443e;
            synchronized (vVar) {
                lD = vVar.d(timestamp, false);
            }
            Long l10 = lD;
            if (l10 != null) {
                c cVar = this.d;
                float[] fArr3 = this.f14445g;
                float[] fArrE = cVar.f14418c.e(l10.longValue());
                if (fArrE != null) {
                    float[] fArr4 = cVar.f14417b;
                    float f10 = fArrE[0];
                    float f11 = -fArrE[1];
                    float f12 = -fArrE[2];
                    float length = Matrix.length(f10, f11, f12);
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
                    } else {
                        Matrix.setIdentityM(fArr4, 0);
                    }
                    if (!cVar.d) {
                        c.a(cVar.f14416a, cVar.f14417b);
                        cVar.d = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, cVar.f14416a, 0, cVar.f14417b, 0);
                }
            }
            d dVarE = this.f14444f.e(timestamp);
            if (dVarE != null) {
                f fVar = this.f14442c;
                fVar.getClass();
                if (f.a(dVarE)) {
                    fVar.f14429a = dVarE.f14421c;
                    fVar.f14430b = new f.a(dVarE.f14419a.f14422a[0]);
                    if (!dVarE.d) {
                        new f.a(dVarE.f14420b.f14422a[0]);
                    }
                    fVar.getClass();
                }
            }
        }
        Matrix.multiplyMM(this.f14446h, 0, fArr, 0, this.f14445g, 0);
        f fVar2 = this.f14442c;
        int i10 = this.f14447i;
        float[] fArr5 = this.f14446h;
        f.a aVar = fVar2.f14430b;
        if (aVar == null) {
            return;
        }
        int i11 = fVar2.f14429a;
        if (i11 == 1) {
            fArr2 = f.f14427j;
        } else {
            fArr2 = i11 == 2 ? f.f14428k : f.f14426i;
        }
        GLES20.glUniformMatrix3fv(fVar2.f14432e, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(fVar2.d, 1, false, fArr5, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(fVar2.f14435h, 0);
        ka.i.b();
        GLES20.glVertexAttribPointer(fVar2.f14433f, 3, 5126, false, 12, (Buffer) aVar.f14437b);
        ka.i.b();
        GLES20.glVertexAttribPointer(fVar2.f14434g, 2, 5126, false, 8, (Buffer) aVar.f14438c);
        ka.i.b();
        GLES20.glDrawArrays(aVar.d, 0, aVar.f14436a);
        ka.i.b();
    }

    @Override // ma.a
    public final void b(long j10, float[] fArr) {
        this.d.f14418c.a(j10, fArr);
    }

    public final SurfaceTexture c() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        ka.i.b();
        f fVar = this.f14442c;
        fVar.getClass();
        ka.i.b bVar = new ka.i.b("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        fVar.f14431c = bVar;
        fVar.d = GLES20.glGetUniformLocation(bVar.f13389a, "uMvpMatrix");
        fVar.f14432e = GLES20.glGetUniformLocation(fVar.f14431c.f13389a, "uTexMatrix");
        fVar.f14433f = fVar.f14431c.a("aPosition");
        fVar.f14434g = fVar.f14431c.a("aTexCoords");
        fVar.f14435h = GLES20.glGetUniformLocation(fVar.f14431c.f13389a, "uTexture");
        ka.i.b();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        ka.i.b();
        this.f14447i = iArr[0];
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f14447i);
        this.f14448j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: ma.g
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f14439a.f14440a.set(true);
            }
        });
        return this.f14448j;
    }

    @Override // ma.a
    public final void f() {
        this.f14443e.b();
        c cVar = this.d;
        cVar.f14418c.b();
        cVar.d = false;
        this.f14441b.set(true);
    }

    @Override // la.i
    public final void g(long j10, long j11, j0 j0Var, MediaFormat mediaFormat) {
        float f10;
        float f11;
        int i10;
        int i11;
        ArrayList<d.a> arrayListA;
        this.f14443e.a(j11, Long.valueOf(j10));
        byte[] bArr = j0Var.f6192v;
        int i12 = j0Var.f6193w;
        byte[] bArr2 = this.f14451m;
        int i13 = this.f14450l;
        this.f14451m = bArr;
        if (i12 == -1) {
            i12 = this.f14449k;
        }
        this.f14450l = i12;
        if (i13 == i12 && Arrays.equals(bArr2, this.f14451m)) {
            return;
        }
        byte[] bArr3 = this.f14451m;
        d dVar = null;
        if (bArr3 != null) {
            int i14 = this.f14450l;
            q qVar = new q(bArr3);
            try {
                qVar.C(4);
                int iC = qVar.c();
                qVar.B(0);
                if (iC == 1886547818) {
                    qVar.C(8);
                    int i15 = qVar.f13437b;
                    int i16 = qVar.f13438c;
                    while (true) {
                        if (i15 < i16) {
                            int iC2 = qVar.c() + i15;
                            if (iC2 > i15 && iC2 <= i16) {
                                int iC3 = qVar.c();
                                if (iC3 != 2037673328 && iC3 != 1836279920) {
                                    qVar.B(iC2);
                                    i15 = iC2;
                                }
                                qVar.A(iC2);
                                arrayListA = e.a(qVar);
                            }
                        }
                        arrayListA = null;
                    }
                } else {
                    arrayListA = e.a(qVar);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListA != null) {
                int size = arrayListA.size();
                if (size == 1) {
                    d.a aVar = arrayListA.get(0);
                    dVar = new d(aVar, aVar, i14);
                } else if (size == 2) {
                    dVar = new d(arrayListA.get(0), arrayListA.get(1), i14);
                }
            }
        }
        if (dVar == null || !f.a(dVar)) {
            int i17 = this.f14450l;
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f12 = radians / 36;
            float f13 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            for (int i21 = 36; i18 < i21; i21 = 36) {
                float f14 = radians / 2.0f;
                float f15 = (i18 * f12) - f14;
                int i22 = i18 + 1;
                float f16 = (i22 * f12) - f14;
                int i23 = 0;
                while (i23 < 73) {
                    int i24 = i22;
                    int i25 = 0;
                    for (int i26 = 2; i25 < i26; i26 = 2) {
                        if (i25 == 0) {
                            f11 = f16;
                            f10 = f15;
                        } else {
                            f10 = f16;
                            f11 = f10;
                        }
                        float f17 = i23 * f13;
                        float f18 = f15;
                        int i27 = i19 + 1;
                        float f19 = f13;
                        double d = 50.0f;
                        int i28 = i23;
                        double d10 = (f17 + 3.1415927f) - (radians2 / 2.0f);
                        float f20 = f12;
                        double d11 = f10;
                        int i29 = i17;
                        int i30 = i25;
                        fArr[i19] = -((float) (Math.cos(d11) * Math.sin(d10) * d));
                        int i31 = i27 + 1;
                        fArr[i27] = (float) (Math.sin(d11) * d);
                        int i32 = i31 + 1;
                        fArr[i31] = (float) (Math.cos(d11) * Math.cos(d10) * d);
                        int i33 = i20 + 1;
                        fArr2[i20] = f17 / radians2;
                        int i34 = i33 + 1;
                        fArr2[i33] = ((i18 + i30) * f20) / radians;
                        if (i28 == 0 && i30 == 0) {
                            i10 = i28;
                            i11 = i30;
                        } else {
                            i10 = i28;
                            i11 = i30;
                            if (i10 != 72 || i11 != 1) {
                            }
                            i20 = i34;
                            i19 = i32;
                            i25 = i11 + 1;
                            i23 = i10;
                            f16 = f11;
                            f13 = f19;
                            f15 = f18;
                            f12 = f20;
                            i17 = i29;
                        }
                        System.arraycopy(fArr, i32 - 3, fArr, i32, 3);
                        i32 += 3;
                        System.arraycopy(fArr2, i34 - 2, fArr2, i34, 2);
                        i34 += 2;
                        i20 = i34;
                        i19 = i32;
                        i25 = i11 + 1;
                        i23 = i10;
                        f16 = f11;
                        f13 = f19;
                        f15 = f18;
                        f12 = f20;
                        i17 = i29;
                    }
                    i23++;
                    i22 = i24;
                    f15 = f15;
                    i17 = i17;
                }
                i18 = i22;
            }
            d.a aVar2 = new d.a(new d.b(0, fArr, fArr2, 1));
            dVar = new d(aVar2, aVar2, i17);
        }
        this.f14444f.a(j11, dVar);
    }
}
