package ba;

import android.graphics.Bitmap;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import ka.q;
import ka.z;
import y9.e;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f4746m = new q();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q f4747n = new q();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0040a f4748o = new C0040a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Inflater f4749p;

    /* JADX INFO: renamed from: ba.a$a, reason: collision with other inner class name */
    public static final class C0040a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f4750a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f4751b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4752c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4757i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    @Override // y9.e
    public final f h(byte[] bArr, int i10, boolean z10) {
        y9.a aVarA;
        int i11;
        int iR;
        int i12;
        int i13;
        int iT;
        q qVar = this.f4746m;
        qVar.z(i10, bArr);
        int i14 = qVar.f13438c;
        int i15 = qVar.f13437b;
        if (i14 - i15 > 0 && (qVar.f13436a[i15] & 255) == 120) {
            if (this.f4749p == null) {
                this.f4749p = new Inflater();
            }
            Inflater inflater = this.f4749p;
            q qVar2 = this.f4747n;
            if (z.x(qVar, qVar2, inflater)) {
                qVar.z(qVar2.f13438c, qVar2.f13436a);
            }
        }
        C0040a c0040a = this.f4748o;
        int i16 = 0;
        c0040a.d = 0;
        c0040a.f4753e = 0;
        c0040a.f4754f = 0;
        c0040a.f4755g = 0;
        c0040a.f4756h = 0;
        c0040a.f4757i = 0;
        c0040a.f4750a.y(0);
        c0040a.f4752c = false;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i17 = qVar.f13438c;
            if (i17 - qVar.f13437b < 3) {
                return new b(Collections.unmodifiableList(arrayList));
            }
            int iR2 = qVar.r();
            int iW = qVar.w();
            int i18 = qVar.f13437b + iW;
            if (i18 > i17) {
                qVar.B(i17);
                aVarA = null;
            } else {
                int[] iArr = c0040a.f4751b;
                q qVar3 = c0040a.f4750a;
                if (iR2 != 128) {
                    switch (iR2) {
                        case 20:
                            if (iW % 5 == 2) {
                                qVar.C(2);
                                Arrays.fill(iArr, i16);
                                int i19 = 0;
                                for (int i20 = iW / 5; i19 < i20; i20 = i20) {
                                    int iR3 = qVar.r();
                                    int[] iArr2 = iArr;
                                    double dR = qVar.r();
                                    double dR2 = qVar.r() - 128;
                                    double dR3 = qVar.r() - 128;
                                    iArr2[iR3] = (z.h((int) ((dR - (0.34414d * dR3)) - (dR2 * 0.71414d)), 0, FunctionEval.FunctionID.EXTERNAL_FUNC) << 8) | (z.h((int) ((1.402d * dR2) + dR), 0, FunctionEval.FunctionID.EXTERNAL_FUNC) << 16) | (qVar.r() << 24) | z.h((int) ((dR3 * 1.772d) + dR), 0, FunctionEval.FunctionID.EXTERNAL_FUNC);
                                    i19++;
                                    iArr = iArr2;
                                }
                                c0040a.f4752c = true;
                            }
                            break;
                        case 21:
                            if (iW >= 4) {
                                qVar.C(3);
                                int i21 = iW - 4;
                                if (!((128 & qVar.r()) != 0)) {
                                    i12 = qVar3.f13437b;
                                    i13 = qVar3.f13438c;
                                    if (i12 < i13 && i21 > 0) {
                                        int iMin = Math.min(i21, i13 - i12);
                                        qVar.b(i12, iMin, qVar3.f13436a);
                                        qVar3.B(i12 + iMin);
                                    }
                                } else if (i21 >= 7 && (iT = qVar.t()) >= 4) {
                                    c0040a.f4756h = qVar.w();
                                    c0040a.f4757i = qVar.w();
                                    qVar3.y(iT - 4);
                                    i21 -= 7;
                                    i12 = qVar3.f13437b;
                                    i13 = qVar3.f13438c;
                                    if (i12 < i13) {
                                        int iMin2 = Math.min(i21, i13 - i12);
                                        qVar.b(i12, iMin2, qVar3.f13436a);
                                        qVar3.B(i12 + iMin2);
                                    }
                                }
                            }
                            break;
                        case 22:
                            if (iW >= 19) {
                                c0040a.d = qVar.w();
                                c0040a.f4753e = qVar.w();
                                qVar.C(11);
                                c0040a.f4754f = qVar.w();
                                c0040a.f4755g = qVar.w();
                            }
                            break;
                        default:
                            break;
                    }
                    i16 = 0;
                    aVarA = null;
                } else {
                    if (c0040a.d == 0 || c0040a.f4753e == 0 || c0040a.f4756h == 0 || c0040a.f4757i == 0 || (i11 = qVar3.f13438c) == 0 || qVar3.f13437b != i11 || !c0040a.f4752c) {
                        aVarA = null;
                    } else {
                        qVar3.B(0);
                        int i22 = c0040a.f4756h * c0040a.f4757i;
                        int[] iArr3 = new int[i22];
                        int i23 = 0;
                        while (i23 < i22) {
                            int iR4 = qVar3.r();
                            if (iR4 != 0) {
                                iR = i23 + 1;
                                iArr3[i23] = iArr[iR4];
                            } else {
                                int iR5 = qVar3.r();
                                if (iR5 != 0) {
                                    iR = ((iR5 & 64) == 0 ? iR5 & 63 : ((iR5 & 63) << 8) | qVar3.r()) + i23;
                                    Arrays.fill(iArr3, i23, iR, (iR5 & 128) == 0 ? 0 : iArr[qVar3.r()]);
                                }
                            }
                            i23 = iR;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr3, c0040a.f4756h, c0040a.f4757i, Bitmap.Config.ARGB_8888);
                        y9.a.C0223a c0223a = new y9.a.C0223a();
                        c0223a.f19066b = bitmapCreateBitmap;
                        float f10 = c0040a.f4754f;
                        float f11 = c0040a.d;
                        c0223a.f19071h = f10 / f11;
                        c0223a.f19072i = 0;
                        float f12 = c0040a.f4755g;
                        float f13 = c0040a.f4753e;
                        c0223a.f19068e = f12 / f13;
                        c0223a.f19069f = 0;
                        c0223a.f19070g = 0;
                        c0223a.f19075l = c0040a.f4756h / f11;
                        c0223a.f19076m = c0040a.f4757i / f13;
                        aVarA = c0223a.a();
                    }
                    i16 = 0;
                    c0040a.d = 0;
                    c0040a.f4753e = 0;
                    c0040a.f4754f = 0;
                    c0040a.f4755g = 0;
                    c0040a.f4756h = 0;
                    c0040a.f4757i = 0;
                    qVar3.y(0);
                    c0040a.f4752c = false;
                }
                qVar.B(i18);
            }
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
    }
}
