package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j2.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14304p;

    public g() {
    }

    public g(i2.g gVar) {
        this.f12659a = gVar;
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarC = c(i12, i13, z10);
        if (eVarC == null) {
            eVarC = i12 > this.d ? F() : this.f12670m;
        }
        if (eVarC != null) {
            return eVarC.C(i12, i13, z10);
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb A[PHI: r7
  0x00cb: PHI (r7v7 float) = (r7v4 float), (r7v10 float) binds: [B:59:0x00ba, B:50:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
    public final void G(j2.f fVar, j2.g gVar, a aVar, int i10, int i11, boolean z10) {
        f fVar2;
        float f10;
        float fCeil;
        float f11;
        float f12;
        float f13;
        float f14;
        int i12;
        int i13;
        boolean z11 = true;
        if (!(((i11 >>> 3) & 1) == 1)) {
            byte b10 = gVar.f12704h;
            if (b10 == 1) {
                i12 = this.f12660b;
                i13 = (i10 - this.d) / 2;
            } else if (b10 == 2) {
                i12 = this.f12660b;
                i13 = i10 - this.d;
            }
            this.f12660b = i13 + i12;
        }
        if (!z10 || (fVar2 = (f) this.f12670m) == null) {
            return;
        }
        int iMax = aVar == null ? 0 : (int) (-aVar.f14286q.ascent());
        for (fVar2 = (f) this.f12670m; fVar2 != null; fVar2 = (f) fVar2.f12672o) {
            iMax = Math.max(iMax, fVar2.H());
        }
        j2.e eVar = this.f12670m;
        while (true) {
            f fVar3 = (f) eVar;
            if (fVar3 == null) {
                break;
            }
            if (fVar3.getType() == 13) {
                if (((n) fVar3).f14332y) {
                    int iH = iMax - fVar3.H();
                    fVar3.f12663f = iH;
                    fVar3.f12661c += iH;
                }
            } else if (fVar3.getType() != 8 || ((i) fVar3).f14319y) {
                int iH2 = iMax - fVar3.H();
                fVar3.f12663f = iH2;
                fVar3.f12661c += iH2;
            }
            eVar = fVar3.f12672o;
        }
        byte b11 = gVar.d;
        float f15 = 0.0f;
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            f10 = fVar.f12697l;
            if (f10 > 0.0f) {
                f11 = this.f14304p;
                f12 = gVar.f12701e * f10;
                if (f11 > f12) {
                    f13 = f10;
                    f14 = f11;
                    fCeil = (float) (Math.ceil(f14 / f13) * ((double) fVar.f12697l));
                } else {
                    f15 = f12;
                }
            } else {
                fCeil = gVar.f12701e * this.f14304p;
            }
            f15 = fCeil;
        } else if (b11 == 3) {
            f12 = gVar.f12701e;
            f14 = this.f14304p;
            if (f12 > f14) {
                float f16 = fVar.f12697l;
                if (f16 > 0.0f) {
                    fCeil = Math.max(f12, f16);
                    f15 = fCeil;
                } else {
                    f15 = f12;
                }
            } else {
                f13 = fVar.f12697l;
                if (f13 > 0.0f) {
                    fCeil = (float) (Math.ceil(f14 / f13) * ((double) fVar.f12697l));
                    f15 = fCeil;
                } else {
                    f15 = f14;
                }
            }
        } else if (b11 != 5) {
            z11 = false;
        } else {
            f10 = fVar.f12697l;
            if (f10 > 0.0f) {
                f11 = this.f14304p;
                f12 = gVar.f12701e * f10;
                if (f11 > f12) {
                    f13 = f10;
                    f14 = f11;
                    fCeil = (float) (Math.ceil(f14 / f13) * ((double) fVar.f12697l));
                } else {
                    f15 = f12;
                }
            } else {
                fCeil = gVar.f12701e * this.f14304p;
            }
            f15 = fCeil;
        }
        if (z11) {
            int i14 = (int) ((f15 - this.f14304p) / 2.0f);
            this.f12663f = i14;
            this.f12664g = i14;
            this.f12661c += i14;
            if (aVar != null) {
                aVar.f12663f = i14;
                aVar.f12664g = i14;
                aVar.f12661c = i14;
            }
        }
    }

    @Override // j2.a, j2.e
    public final void dispose() {
        super.dispose();
    }

    @Override // j2.e
    public final short getType() {
        return (short) 6;
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        canvas.save();
        g2.d dVarK = k();
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        Rect clipBounds = canvas.getClipBounds();
        if (this.f12663f < 0 && dVarK != null && dVarK.getEditType() == 0) {
            float f11 = i12;
            float f12 = i13;
            canvas.clipRect(f11, f12 - (this.f12663f * f10), (a((byte) 0) * f10) + f11, (a((byte) 1) * f10) + (f12 - (this.f12663f * f10)));
        }
        for (j2.e eVarL = this.f12670m; eVarL != null; eVarL = eVarL.l()) {
            if (eVarL.f(clipBounds, i12, i13, f10)) {
                eVarL.s(i12, i13, f10, canvas);
            }
        }
        canvas.restore();
        Paint paint = new Paint();
        b1.c.b(paint);
        int i14 = ((int) (this.f12660b * f10)) + i10;
        int i15 = (int) ((this.f12663f * f10) + (this.f12661c * f10) + i11);
        int i16 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        int iMax = 0;
        int i17 = 0;
        for (f fVar = (f) this.f12670m; fVar != null; fVar = (f) fVar.f12672o) {
            j2.b bVar = fVar.f14300p;
            if (bVar != null) {
                if (bVar.f12678g > 0) {
                    if (i16 != Integer.MAX_VALUE && i16 != bVar.f12679h) {
                        paint.setColor(i16);
                        int i18 = iMax + i15;
                        int i19 = i17 + i14;
                        canvas.drawRect(i14, i18 + 1, i19, i18 + 2, paint);
                        i16 = bVar.f12679h;
                        i14 = i19;
                        iMax = 0;
                        i17 = 0;
                    } else if (i16 == Integer.MAX_VALUE) {
                        i16 = bVar.f12679h;
                    }
                    i17 += (int) (fVar.d * f10);
                    int i20 = fVar.f12661c;
                    int i21 = fVar.f12662e;
                    iMax = Math.max(iMax, (int) (((int) ((i20 + i21) - (i21 - fVar.f14301q.getTextSize()))) * f10));
                } else {
                    if (i16 != Integer.MAX_VALUE) {
                        paint.setColor(i16);
                        int i22 = iMax + i15;
                        int i23 = i14 + i17;
                        canvas.drawRect(i14, i22 + 1, i23, i22 + 2, paint);
                        i14 = i23;
                        iMax = 0;
                        i17 = 0;
                    }
                    i14 += (int) (fVar.d * f10);
                    i16 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                }
            }
        }
        if (i16 != Integer.MAX_VALUE) {
            paint.setColor(i16);
            int i24 = i15 + iMax;
            canvas.drawRect(i14, i24 + 1, i14 + i17, i24 + 2, paint);
        }
        if (dVarK == null || dVarK.getHighlight() == null) {
            return;
        }
        dVarK.getHighlight().d(canvas, this, i13, this.f12667j, this.f12668k, f10);
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarV = v(j10, 7, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
