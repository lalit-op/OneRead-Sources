package p9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n4.m f15311b = new n4.m(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f15312a;

    public interface a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15315c;

        public b(int i10, boolean z10, int i11) {
            this.f15313a = i10;
            this.f15314b = z10;
            this.f15315c = i11;
        }
    }

    public g(n4.m mVar) {
        this.f15312a = mVar;
    }

    public static p9.a H(q qVar, int i10, int i11) {
        int iY;
        String strConcat;
        int iR = qVar.r();
        String strV = V(iR);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        qVar.b(0, i12, bArr);
        if (i11 == 2) {
            String strValueOf = String.valueOf(a0.a.Q(new String(bArr, 0, 3, CharEncoding.ISO_8859_1)));
            strConcat = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strConcat)) {
                strConcat = ContentTypes.IMAGE_JPEG;
            }
            iY = 2;
        } else {
            iY = Y(0, bArr);
            String strQ = a0.a.Q(new String(bArr, 0, iY, CharEncoding.ISO_8859_1));
            if (strQ.indexOf(47) == -1) {
                strConcat = strQ.length() != 0 ? "image/".concat(strQ) : new String("image/");
            } else {
                strConcat = strQ;
            }
        }
        int i13 = bArr[iY + 1] & 255;
        int i14 = iY + 2;
        int iX = X(i14, iR, bArr);
        String str = new String(bArr, i14, iX - i14, strV);
        int iU = U(iR) + iX;
        return new p9.a(strConcat, str, i13, i12 <= iU ? z.f13460f : Arrays.copyOfRange(bArr, iU, i12));
    }

    public static c I(q qVar, int i10, int i11, boolean z10, int i12, a aVar) {
        int i13 = qVar.f13437b;
        int iY = Y(i13, qVar.f13436a);
        String str = new String(qVar.f13436a, i13, iY - i13, CharEncoding.ISO_8859_1);
        qVar.B(iY + 1);
        int iC = qVar.c();
        int iC2 = qVar.c();
        long jS = qVar.s();
        long j10 = jS == 4294967295L ? -1L : jS;
        long jS2 = qVar.s();
        long j11 = jS2 == 4294967295L ? -1L : jS2;
        ArrayList arrayList = new ArrayList();
        int i14 = i13 + i10;
        while (qVar.f13437b < i14) {
            h hVarL = L(i11, qVar, z10, i12, aVar);
            if (hVarL != null) {
                arrayList.add(hVarL);
            }
        }
        return new c(str, iC, iC2, j10, j11, (h[]) arrayList.toArray(new h[0]));
    }

    public static d J(q qVar, int i10, int i11, boolean z10, int i12, a aVar) {
        int i13 = qVar.f13437b;
        int iY = Y(i13, qVar.f13436a);
        String str = new String(qVar.f13436a, i13, iY - i13, CharEncoding.ISO_8859_1);
        qVar.B(iY + 1);
        int iR = qVar.r();
        boolean z11 = (iR & 2) != 0;
        boolean z12 = (iR & 1) != 0;
        int iR2 = qVar.r();
        String[] strArr = new String[iR2];
        for (int i14 = 0; i14 < iR2; i14++) {
            int i15 = qVar.f13437b;
            int iY2 = Y(i15, qVar.f13436a);
            strArr[i14] = new String(qVar.f13436a, i15, iY2 - i15, CharEncoding.ISO_8859_1);
            qVar.B(iY2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = i13 + i10;
        while (qVar.f13437b < i16) {
            h hVarL = L(i11, qVar, z10, i12, aVar);
            if (hVarL != null) {
                arrayList.add(hVarL);
            }
        }
        return new d(str, z11, z12, strArr, (h[]) arrayList.toArray(new h[0]));
    }

    public static e K(int i10, q qVar) {
        if (i10 < 4) {
            return null;
        }
        int iR = qVar.r();
        String strV = V(iR);
        byte[] bArr = new byte[3];
        qVar.b(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        qVar.b(0, i11, bArr2);
        int iX = X(0, iR, bArr2);
        String str2 = new String(bArr2, 0, iX, strV);
        int iU = U(iR) + iX;
        return new e(str, str2, P(strV, bArr2, iU, X(iU, iR, bArr2)));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0137 A[Catch: all -> 0x0141, UnsupportedEncodingException -> 0x023b, Merged into TryCatch #0 {all -> 0x0141, UnsupportedEncodingException -> 0x023b, blocks: (B:103:0x012d, B:173:0x020d, B:176:0x023b, B:106:0x0137, B:115:0x0150, B:117:0x0158, B:125:0x0172, B:134:0x0188, B:145:0x01a1, B:151:0x01b1, B:157:0x01c0, B:163:0x01da, B:170:0x01f6, B:171:0x01fb), top: B:183:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0144  */
    /* JADX WARN: Code duplicated, block: B:116:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0158 A[Catch: all -> 0x0141, UnsupportedEncodingException -> 0x023b, Merged into TryCatch #0 {all -> 0x0141, UnsupportedEncodingException -> 0x023b, blocks: (B:103:0x012d, B:173:0x020d, B:176:0x023b, B:106:0x0137, B:115:0x0150, B:117:0x0158, B:125:0x0172, B:134:0x0188, B:145:0x01a1, B:151:0x01b1, B:157:0x01c0, B:163:0x01da, B:170:0x01f6, B:171:0x01fb), top: B:183:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0162  */
    /* JADX WARN: Code duplicated, block: B:120:0x0168  */
    /* JADX WARN: Code duplicated, block: B:126:0x0178  */
    /* JADX WARN: Code duplicated, block: B:128:0x017c  */
    /* JADX WARN: Code duplicated, block: B:135:0x018e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0192  */
    /* JADX WARN: Code duplicated, block: B:138:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0199  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fb A[Catch: all -> 0x0141, UnsupportedEncodingException -> 0x023b, Merged into TryCatch #0 {all -> 0x0141, UnsupportedEncodingException -> 0x023b, blocks: (B:103:0x012d, B:173:0x020d, B:176:0x023b, B:106:0x0137, B:115:0x0150, B:117:0x0158, B:125:0x0172, B:134:0x0188, B:145:0x01a1, B:151:0x01b1, B:157:0x01c0, B:163:0x01da, B:170:0x01f6, B:171:0x01fb), top: B:183:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0245  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    public static h L(int i10, q qVar, boolean z10, int i11, a aVar) {
        int iU;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        h bVar;
        boolean z19;
        boolean z20;
        int iR = qVar.r();
        int iR2 = qVar.r();
        int iR3 = qVar.r();
        int iR4 = i10 >= 3 ? qVar.r() : 0;
        if (i10 == 4) {
            iU = qVar.u();
            if (!z10) {
                iU = (((iU >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 21) | (iU & FunctionEval.FunctionID.EXTERNAL_FUNC) | (((iU >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 7) | (((iU >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) << 14);
            }
        } else {
            iU = i10 == 3 ? qVar.u() : qVar.t();
        }
        int iW = i10 >= 3 ? qVar.w() : 0;
        if (iR != 0 || iR2 != 0 || iR3 != 0 || iR4 != 0 || iU != 0 || iW != 0) {
            int i12 = qVar.f13437b + iU;
            if (i12 <= qVar.f13438c) {
                if (aVar != null) {
                    switch (((n4.m) aVar).f14735a) {
                        case 11:
                            if ((iR == 67 && iR2 == 79 && iR3 == 77 && (iR4 == 77 || i10 == 2)) || (iR == 77 && iR2 == 76 && iR3 == 76 && (iR4 == 84 || i10 == 2))) {
                                z20 = true;
                                break;
                            }
                        default:
                            z20 = false;
                            break;
                    }
                    if (z20) {
                        if (i10 == 3) {
                            if ((iW & 128) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if ((iW & 64) != 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if ((iW & 32) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z14 = z19;
                            z15 = false;
                            z13 = z12;
                        } else if (i10 == 4) {
                            if ((iW & 64) != 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if ((iW & 8) != 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if ((iW & 4) != 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if ((iW & 2) != 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if ((iW & 1) != 0) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            boolean z21 = z17;
                            z13 = z18;
                            z11 = z16;
                            z12 = z21;
                        } else {
                            z11 = false;
                            z12 = false;
                            z13 = false;
                            z14 = false;
                            z15 = false;
                        }
                        if (!z12 || z14) {
                            Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
                        } else {
                            if (z11) {
                                iU--;
                                qVar.C(1);
                            }
                            if (z13) {
                                iU -= 4;
                                qVar.C(4);
                            }
                            if (z15) {
                                iU = Z(iU, qVar);
                            }
                            int i13 = iU;
                            int i14 = 84;
                            try {
                                if (iR != 84) {
                                    if (iR == i14) {
                                        bVar = Q(i13, qVar, W(i10, iR, iR2, iR3, iR4));
                                    } else if (iR != 87 && iR2 == 88 && iR3 == 88 && (i10 == 2 || iR4 == 88)) {
                                        bVar = T(i13, qVar);
                                    } else if (iR == 87) {
                                        bVar = S(i13, qVar, W(i10, iR, iR2, iR3, iR4));
                                    } else if (iR != 80 && iR2 == 82 && iR3 == 73 && iR4 == 86) {
                                        bVar = O(i13, qVar);
                                    } else if (iR != 71 && iR2 == 69 && iR3 == 79 && (iR4 == 66 || i10 == 2)) {
                                        bVar = M(i13, qVar);
                                    } else if (i10 == 2) {
                                        if (iR != 80 && iR2 == 73 && iR3 == 67) {
                                            bVar = H(qVar, i13, i10);
                                        } else if (iR != 67 && iR2 == 79 && iR3 == 77 && (iR4 == 77 || i10 == 2)) {
                                            bVar = K(i13, qVar);
                                        } else if (iR != 67 && iR2 == 72 && iR3 == 65 && iR4 == 80) {
                                            bVar = I(qVar, i13, i10, z10, i11, aVar);
                                        } else if (iR != 67 && iR2 == 84 && iR3 == 79 && iR4 == 67) {
                                            bVar = J(qVar, i13, i10, z10, i11, aVar);
                                        } else if (iR != 77 && iR2 == 76 && iR3 == 76 && iR4 == 84) {
                                            bVar = N(i13, qVar);
                                        } else {
                                            String strW = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr = new byte[i13];
                                            qVar.b(0, i13, bArr);
                                            bVar = new p9.b(strW, bArr);
                                        }
                                    } else if (iR != 65 && iR2 == 80 && iR3 == 73 && iR4 == 67) {
                                        bVar = H(qVar, i13, i10);
                                    } else if (iR != 67) {
                                        if (iR != 67) {
                                            if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW2 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr2 = new byte[i13];
                                                    qVar.b(0, i13, bArr2);
                                                    bVar = new p9.b(strW2, bArr2);
                                                } else {
                                                    String strW3 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr3 = new byte[i13];
                                                    qVar.b(0, i13, bArr3);
                                                    bVar = new p9.b(strW3, bArr3);
                                                }
                                            } else if (iR != 77) {
                                                String strW4 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr4 = new byte[i13];
                                                qVar.b(0, i13, bArr4);
                                                bVar = new p9.b(strW4, bArr4);
                                            } else {
                                                String strW5 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr5 = new byte[i13];
                                                qVar.b(0, i13, bArr5);
                                                bVar = new p9.b(strW5, bArr5);
                                            }
                                        } else if (iR != 67) {
                                            if (iR != 77) {
                                                String strW6 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr6 = new byte[i13];
                                                qVar.b(0, i13, bArr6);
                                                bVar = new p9.b(strW6, bArr6);
                                            } else {
                                                String strW7 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr7 = new byte[i13];
                                                qVar.b(0, i13, bArr7);
                                                bVar = new p9.b(strW7, bArr7);
                                            }
                                        } else if (iR != 77) {
                                            String strW8 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr8 = new byte[i13];
                                            qVar.b(0, i13, bArr8);
                                            bVar = new p9.b(strW8, bArr8);
                                        } else {
                                            String strW9 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr9 = new byte[i13];
                                            qVar.b(0, i13, bArr9);
                                            bVar = new p9.b(strW9, bArr9);
                                        }
                                    } else if (iR != 67) {
                                        if (iR != 67) {
                                            if (iR != 77) {
                                                String strW10 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr10 = new byte[i13];
                                                qVar.b(0, i13, bArr10);
                                                bVar = new p9.b(strW10, bArr10);
                                            } else {
                                                String strW11 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11 = new byte[i13];
                                                qVar.b(0, i13, bArr11);
                                                bVar = new p9.b(strW11, bArr11);
                                            }
                                        } else if (iR != 77) {
                                            String strW12 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr12 = new byte[i13];
                                            qVar.b(0, i13, bArr12);
                                            bVar = new p9.b(strW12, bArr12);
                                        } else {
                                            String strW13 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr13 = new byte[i13];
                                            qVar.b(0, i13, bArr13);
                                            bVar = new p9.b(strW13, bArr13);
                                        }
                                    } else if (iR != 67) {
                                        if (iR != 77) {
                                            String strW14 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr14 = new byte[i13];
                                            qVar.b(0, i13, bArr14);
                                            bVar = new p9.b(strW14, bArr14);
                                        } else {
                                            String strW15 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr15 = new byte[i13];
                                            qVar.b(0, i13, bArr15);
                                            bVar = new p9.b(strW15, bArr15);
                                        }
                                    } else if (iR != 77) {
                                        String strW16 = W(i10, iR, iR2, iR3, iR4);
                                        byte[] bArr16 = new byte[i13];
                                        qVar.b(0, i13, bArr16);
                                        bVar = new p9.b(strW16, bArr16);
                                    } else {
                                        String strW17 = W(i10, iR, iR2, iR3, iR4);
                                        byte[] bArr17 = new byte[i13];
                                        qVar.b(0, i13, bArr17);
                                        bVar = new p9.b(strW17, bArr17);
                                    }
                                } else if (iR2 == 88 && iR3 == 88 && (i10 == 2 || iR4 == 88)) {
                                    bVar = R(i13, qVar);
                                } else {
                                    i14 = 84;
                                    if (iR == i14) {
                                        bVar = Q(i13, qVar, W(i10, iR, iR2, iR3, iR4));
                                    } else if (iR != 87) {
                                        if (iR == 87) {
                                            bVar = S(i13, qVar, W(i10, iR, iR2, iR3, iR4));
                                        } else if (iR != 80) {
                                            if (iR != 71) {
                                                if (i10 == 2) {
                                                    if (iR != 80) {
                                                    }
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 67) {
                                                                if (iR != 77) {
                                                                    String strW18 = W(i10, iR, iR2, iR3, iR4);
                                                                    byte[] bArr18 = new byte[i13];
                                                                    qVar.b(0, i13, bArr18);
                                                                    bVar = new p9.b(strW18, bArr18);
                                                                } else {
                                                                    String strW19 = W(i10, iR, iR2, iR3, iR4);
                                                                    byte[] bArr19 = new byte[i13];
                                                                    qVar.b(0, i13, bArr19);
                                                                    bVar = new p9.b(strW19, bArr19);
                                                                }
                                                            } else if (iR != 77) {
                                                                String strW110 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr110 = new byte[i13];
                                                                qVar.b(0, i13, bArr110);
                                                                bVar = new p9.b(strW110, bArr110);
                                                            } else {
                                                                String strW111 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111 = new byte[i13];
                                                                qVar.b(0, i13, bArr111);
                                                                bVar = new p9.b(strW111, bArr111);
                                                            }
                                                        } else if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW112 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr112 = new byte[i13];
                                                                qVar.b(0, i13, bArr112);
                                                                bVar = new p9.b(strW112, bArr112);
                                                            } else {
                                                                String strW113 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr113 = new byte[i13];
                                                                qVar.b(0, i13, bArr113);
                                                                bVar = new p9.b(strW113, bArr113);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr114 = new byte[i13];
                                                            qVar.b(0, i13, bArr114);
                                                            bVar = new p9.b(strW114, bArr114);
                                                        } else {
                                                            String strW115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr115 = new byte[i13];
                                                            qVar.b(0, i13, bArr115);
                                                            bVar = new p9.b(strW115, bArr115);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW116 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr116 = new byte[i13];
                                                                qVar.b(0, i13, bArr116);
                                                                bVar = new p9.b(strW116, bArr116);
                                                            } else {
                                                                String strW117 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr117 = new byte[i13];
                                                                qVar.b(0, i13, bArr117);
                                                                bVar = new p9.b(strW117, bArr117);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW118 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr118 = new byte[i13];
                                                            qVar.b(0, i13, bArr118);
                                                            bVar = new p9.b(strW118, bArr118);
                                                        } else {
                                                            String strW119 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr119 = new byte[i13];
                                                            qVar.b(0, i13, bArr119);
                                                            bVar = new p9.b(strW119, bArr119);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW1110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1110 = new byte[i13];
                                                            qVar.b(0, i13, bArr1110);
                                                            bVar = new p9.b(strW1110, bArr1110);
                                                        } else {
                                                            String strW1111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111);
                                                            bVar = new p9.b(strW1111, bArr1111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1112);
                                                        bVar = new p9.b(strW1112, bArr1112);
                                                    } else {
                                                        String strW1113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1113);
                                                        bVar = new p9.b(strW1113, bArr1113);
                                                    }
                                                } else {
                                                    if (iR != 65) {
                                                    }
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 67) {
                                                                if (iR != 77) {
                                                                    String strW1114 = W(i10, iR, iR2, iR3, iR4);
                                                                    byte[] bArr1114 = new byte[i13];
                                                                    qVar.b(0, i13, bArr1114);
                                                                    bVar = new p9.b(strW1114, bArr1114);
                                                                } else {
                                                                    String strW1115 = W(i10, iR, iR2, iR3, iR4);
                                                                    byte[] bArr1115 = new byte[i13];
                                                                    qVar.b(0, i13, bArr1115);
                                                                    bVar = new p9.b(strW1115, bArr1115);
                                                                }
                                                            } else if (iR != 77) {
                                                                String strW1116 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1116 = new byte[i13];
                                                                qVar.b(0, i13, bArr1116);
                                                                bVar = new p9.b(strW1116, bArr1116);
                                                            } else {
                                                                String strW1117 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1117 = new byte[i13];
                                                                qVar.b(0, i13, bArr1117);
                                                                bVar = new p9.b(strW1117, bArr1117);
                                                            }
                                                        } else if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW1118 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1118 = new byte[i13];
                                                                qVar.b(0, i13, bArr1118);
                                                                bVar = new p9.b(strW1118, bArr1118);
                                                            } else {
                                                                String strW1119 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1119 = new byte[i13];
                                                                qVar.b(0, i13, bArr1119);
                                                                bVar = new p9.b(strW1119, bArr1119);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW11110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11110 = new byte[i13];
                                                            qVar.b(0, i13, bArr11110);
                                                            bVar = new p9.b(strW11110, bArr11110);
                                                        } else {
                                                            String strW11111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111);
                                                            bVar = new p9.b(strW11111, bArr11111);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW11112 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr11112 = new byte[i13];
                                                                qVar.b(0, i13, bArr11112);
                                                                bVar = new p9.b(strW11112, bArr11112);
                                                            } else {
                                                                String strW11113 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr11113 = new byte[i13];
                                                                qVar.b(0, i13, bArr11113);
                                                                bVar = new p9.b(strW11113, bArr11113);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW11114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11114 = new byte[i13];
                                                            qVar.b(0, i13, bArr11114);
                                                            bVar = new p9.b(strW11114, bArr11114);
                                                        } else {
                                                            String strW11115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11115 = new byte[i13];
                                                            qVar.b(0, i13, bArr11115);
                                                            bVar = new p9.b(strW11115, bArr11115);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11116 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11116 = new byte[i13];
                                                            qVar.b(0, i13, bArr11116);
                                                            bVar = new p9.b(strW11116, bArr11116);
                                                        } else {
                                                            String strW11117 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11117 = new byte[i13];
                                                            qVar.b(0, i13, bArr11117);
                                                            bVar = new p9.b(strW11117, bArr11117);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11118);
                                                        bVar = new p9.b(strW11118, bArr11118);
                                                    } else {
                                                        String strW11119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11119);
                                                        bVar = new p9.b(strW11119, bArr11119);
                                                    }
                                                }
                                            } else if (i10 == 2) {
                                                if (iR != 80) {
                                                }
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW111110 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111110 = new byte[i13];
                                                                qVar.b(0, i13, bArr111110);
                                                                bVar = new p9.b(strW111110, bArr111110);
                                                            } else {
                                                                String strW111111 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111111 = new byte[i13];
                                                                qVar.b(0, i13, bArr111111);
                                                                bVar = new p9.b(strW111111, bArr111111);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW111112 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111112 = new byte[i13];
                                                            qVar.b(0, i13, bArr111112);
                                                            bVar = new p9.b(strW111112, bArr111112);
                                                        } else {
                                                            String strW111113 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111113 = new byte[i13];
                                                            qVar.b(0, i13, bArr111113);
                                                            bVar = new p9.b(strW111113, bArr111113);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr111114);
                                                            bVar = new p9.b(strW111114, bArr111114);
                                                        } else {
                                                            String strW111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr111115);
                                                            bVar = new p9.b(strW111115, bArr111115);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW111116 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111116 = new byte[i13];
                                                        qVar.b(0, i13, bArr111116);
                                                        bVar = new p9.b(strW111116, bArr111116);
                                                    } else {
                                                        String strW111117 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111117 = new byte[i13];
                                                        qVar.b(0, i13, bArr111117);
                                                        bVar = new p9.b(strW111117, bArr111117);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW111118 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111118 = new byte[i13];
                                                            qVar.b(0, i13, bArr111118);
                                                            bVar = new p9.b(strW111118, bArr111118);
                                                        } else {
                                                            String strW111119 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111119 = new byte[i13];
                                                            qVar.b(0, i13, bArr111119);
                                                            bVar = new p9.b(strW111119, bArr111119);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1111110 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111110 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111110);
                                                        bVar = new p9.b(strW1111110, bArr1111110);
                                                    } else {
                                                        String strW1111111 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111);
                                                        bVar = new p9.b(strW1111111, bArr1111111);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111112);
                                                        bVar = new p9.b(strW1111112, bArr1111112);
                                                    } else {
                                                        String strW1111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111113);
                                                        bVar = new p9.b(strW1111113, bArr1111113);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111114 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111114 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111114);
                                                    bVar = new p9.b(strW1111114, bArr1111114);
                                                } else {
                                                    String strW1111115 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111115 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111115);
                                                    bVar = new p9.b(strW1111115, bArr1111115);
                                                }
                                            } else {
                                                if (iR != 65) {
                                                }
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW1111116 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1111116 = new byte[i13];
                                                                qVar.b(0, i13, bArr1111116);
                                                                bVar = new p9.b(strW1111116, bArr1111116);
                                                            } else {
                                                                String strW1111117 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1111117 = new byte[i13];
                                                                qVar.b(0, i13, bArr1111117);
                                                                bVar = new p9.b(strW1111117, bArr1111117);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW1111118 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111118 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111118);
                                                            bVar = new p9.b(strW1111118, bArr1111118);
                                                        } else {
                                                            String strW1111119 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111119 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111119);
                                                            bVar = new p9.b(strW1111119, bArr1111119);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111110);
                                                            bVar = new p9.b(strW11111110, bArr11111110);
                                                        } else {
                                                            String strW11111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111);
                                                            bVar = new p9.b(strW11111111, bArr11111111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111112);
                                                        bVar = new p9.b(strW11111112, bArr11111112);
                                                    } else {
                                                        String strW11111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111113);
                                                        bVar = new p9.b(strW11111113, bArr11111113);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111114);
                                                            bVar = new p9.b(strW11111114, bArr11111114);
                                                        } else {
                                                            String strW11111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111115);
                                                            bVar = new p9.b(strW11111115, bArr11111115);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111116 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111116 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111116);
                                                        bVar = new p9.b(strW11111116, bArr11111116);
                                                    } else {
                                                        String strW11111117 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111117 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111117);
                                                        bVar = new p9.b(strW11111117, bArr11111117);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW11111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111118);
                                                        bVar = new p9.b(strW11111118, bArr11111118);
                                                    } else {
                                                        String strW11111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111119);
                                                        bVar = new p9.b(strW11111119, bArr11111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111110);
                                                    bVar = new p9.b(strW111111110, bArr111111110);
                                                } else {
                                                    String strW111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111);
                                                    bVar = new p9.b(strW111111111, bArr111111111);
                                                }
                                            }
                                        } else if (iR != 71) {
                                            if (i10 == 2) {
                                                if (iR != 80) {
                                                }
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW111111112 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111111112 = new byte[i13];
                                                                qVar.b(0, i13, bArr111111112);
                                                                bVar = new p9.b(strW111111112, bArr111111112);
                                                            } else {
                                                                String strW111111113 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111111113 = new byte[i13];
                                                                qVar.b(0, i13, bArr111111113);
                                                                bVar = new p9.b(strW111111113, bArr111111113);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW111111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111114);
                                                            bVar = new p9.b(strW111111114, bArr111111114);
                                                        } else {
                                                            String strW111111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111115);
                                                            bVar = new p9.b(strW111111115, bArr111111115);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW111111116 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111116 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111116);
                                                            bVar = new p9.b(strW111111116, bArr111111116);
                                                        } else {
                                                            String strW111111117 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111117 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111117);
                                                            bVar = new p9.b(strW111111117, bArr111111117);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111118);
                                                        bVar = new p9.b(strW111111118, bArr111111118);
                                                    } else {
                                                        String strW111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111119);
                                                        bVar = new p9.b(strW111111119, bArr111111119);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW1111111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111110);
                                                            bVar = new p9.b(strW1111111110, bArr1111111110);
                                                        } else {
                                                            String strW1111111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111);
                                                            bVar = new p9.b(strW1111111111, bArr1111111111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111112);
                                                        bVar = new p9.b(strW1111111112, bArr1111111112);
                                                    } else {
                                                        String strW1111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111113);
                                                        bVar = new p9.b(strW1111111113, bArr1111111113);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111114 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111114 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111114);
                                                        bVar = new p9.b(strW1111111114, bArr1111111114);
                                                    } else {
                                                        String strW1111111115 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111115 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111115);
                                                        bVar = new p9.b(strW1111111115, bArr1111111115);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111116);
                                                    bVar = new p9.b(strW1111111116, bArr1111111116);
                                                } else {
                                                    String strW1111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111117);
                                                    bVar = new p9.b(strW1111111117, bArr1111111117);
                                                }
                                            } else {
                                                if (iR != 65) {
                                                }
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW1111111118 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1111111118 = new byte[i13];
                                                                qVar.b(0, i13, bArr1111111118);
                                                                bVar = new p9.b(strW1111111118, bArr1111111118);
                                                            } else {
                                                                String strW1111111119 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr1111111119 = new byte[i13];
                                                                qVar.b(0, i13, bArr1111111119);
                                                                bVar = new p9.b(strW1111111119, bArr1111111119);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW11111111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111110);
                                                            bVar = new p9.b(strW11111111110, bArr11111111110);
                                                        } else {
                                                            String strW11111111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111);
                                                            bVar = new p9.b(strW11111111111, bArr11111111111);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111111112 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111112 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111112);
                                                            bVar = new p9.b(strW11111111112, bArr11111111112);
                                                        } else {
                                                            String strW11111111113 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111113 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111113);
                                                            bVar = new p9.b(strW11111111113, bArr11111111113);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111111114 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111114 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111114);
                                                        bVar = new p9.b(strW11111111114, bArr11111111114);
                                                    } else {
                                                        String strW11111111115 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111115 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111115);
                                                        bVar = new p9.b(strW11111111115, bArr11111111115);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111111116 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111116 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111116);
                                                            bVar = new p9.b(strW11111111116, bArr11111111116);
                                                        } else {
                                                            String strW11111111117 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111117 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111117);
                                                            bVar = new p9.b(strW11111111117, bArr11111111117);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111118);
                                                        bVar = new p9.b(strW11111111118, bArr11111111118);
                                                    } else {
                                                        String strW11111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111119);
                                                        bVar = new p9.b(strW11111111119, bArr11111111119);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111110 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111110);
                                                        bVar = new p9.b(strW111111111110, bArr111111111110);
                                                    } else {
                                                        String strW111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111);
                                                        bVar = new p9.b(strW111111111111, bArr111111111111);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111112 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111112);
                                                    bVar = new p9.b(strW111111111112, bArr111111111112);
                                                } else {
                                                    String strW111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111113 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111113);
                                                    bVar = new p9.b(strW111111111113, bArr111111111113);
                                                }
                                            }
                                        } else if (i10 == 2) {
                                            if (iR != 80) {
                                            }
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111114);
                                                            bVar = new p9.b(strW111111111114, bArr111111111114);
                                                        } else {
                                                            String strW111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111115);
                                                            bVar = new p9.b(strW111111111115, bArr111111111115);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111116 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111116);
                                                        bVar = new p9.b(strW111111111116, bArr111111111116);
                                                    } else {
                                                        String strW111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111117 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111117);
                                                        bVar = new p9.b(strW111111111117, bArr111111111117);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111118);
                                                        bVar = new p9.b(strW111111111118, bArr111111111118);
                                                    } else {
                                                        String strW111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111119);
                                                        bVar = new p9.b(strW111111111119, bArr111111111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111110);
                                                    bVar = new p9.b(strW1111111111110, bArr1111111111110);
                                                } else {
                                                    String strW1111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111);
                                                    bVar = new p9.b(strW1111111111111, bArr1111111111111);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111112);
                                                        bVar = new p9.b(strW1111111111112, bArr1111111111112);
                                                    } else {
                                                        String strW1111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111113);
                                                        bVar = new p9.b(strW1111111111113, bArr1111111111113);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111114 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111114);
                                                    bVar = new p9.b(strW1111111111114, bArr1111111111114);
                                                } else {
                                                    String strW1111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111115 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111115);
                                                    bVar = new p9.b(strW1111111111115, bArr1111111111115);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW1111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111116);
                                                    bVar = new p9.b(strW1111111111116, bArr1111111111116);
                                                } else {
                                                    String strW1111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111117);
                                                    bVar = new p9.b(strW1111111111117, bArr1111111111117);
                                                }
                                            } else if (iR != 77) {
                                                String strW1111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111118 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111118);
                                                bVar = new p9.b(strW1111111111118, bArr1111111111118);
                                            } else {
                                                String strW1111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111119 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111119);
                                                bVar = new p9.b(strW1111111111119, bArr1111111111119);
                                            }
                                        } else {
                                            if (iR != 65) {
                                            }
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111110);
                                                            bVar = new p9.b(strW11111111111110, bArr11111111111110);
                                                        } else {
                                                            String strW11111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111);
                                                            bVar = new p9.b(strW11111111111111, bArr11111111111111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111112);
                                                        bVar = new p9.b(strW11111111111112, bArr11111111111112);
                                                    } else {
                                                        String strW11111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111113);
                                                        bVar = new p9.b(strW11111111111113, bArr11111111111113);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW11111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111114 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111114);
                                                        bVar = new p9.b(strW11111111111114, bArr11111111111114);
                                                    } else {
                                                        String strW11111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111115 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111115);
                                                        bVar = new p9.b(strW11111111111115, bArr11111111111115);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW11111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111116);
                                                    bVar = new p9.b(strW11111111111116, bArr11111111111116);
                                                } else {
                                                    String strW11111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111117);
                                                    bVar = new p9.b(strW11111111111117, bArr11111111111117);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW11111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111118);
                                                        bVar = new p9.b(strW11111111111118, bArr11111111111118);
                                                    } else {
                                                        String strW11111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111119);
                                                        bVar = new p9.b(strW11111111111119, bArr11111111111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111110);
                                                    bVar = new p9.b(strW111111111111110, bArr111111111111110);
                                                } else {
                                                    String strW111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111);
                                                    bVar = new p9.b(strW111111111111111, bArr111111111111111);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111112 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111112);
                                                    bVar = new p9.b(strW111111111111112, bArr111111111111112);
                                                } else {
                                                    String strW111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111113 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111113);
                                                    bVar = new p9.b(strW111111111111113, bArr111111111111113);
                                                }
                                            } else if (iR != 77) {
                                                String strW111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111114 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111114);
                                                bVar = new p9.b(strW111111111111114, bArr111111111111114);
                                            } else {
                                                String strW111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111115 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111115);
                                                bVar = new p9.b(strW111111111111115, bArr111111111111115);
                                            }
                                        }
                                    } else if (iR == 87) {
                                        bVar = S(i13, qVar, W(i10, iR, iR2, iR3, iR4));
                                    } else if (iR != 80) {
                                        if (iR != 71) {
                                            if (i10 == 2) {
                                                if (iR != 80) {
                                                }
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111111111111116 = new byte[i13];
                                                                qVar.b(0, i13, bArr111111111111116);
                                                                bVar = new p9.b(strW111111111111116, bArr111111111111116);
                                                            } else {
                                                                String strW111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr111111111111117 = new byte[i13];
                                                                qVar.b(0, i13, bArr111111111111117);
                                                                bVar = new p9.b(strW111111111111117, bArr111111111111117);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111111118 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111111118);
                                                            bVar = new p9.b(strW111111111111118, bArr111111111111118);
                                                        } else {
                                                            String strW111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111111119 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111111119);
                                                            bVar = new p9.b(strW111111111111119, bArr111111111111119);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW1111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111111110);
                                                            bVar = new p9.b(strW1111111111111110, bArr1111111111111110);
                                                        } else {
                                                            String strW1111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111111111);
                                                            bVar = new p9.b(strW1111111111111111, bArr1111111111111111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111112);
                                                        bVar = new p9.b(strW1111111111111112, bArr1111111111111112);
                                                    } else {
                                                        String strW1111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111113);
                                                        bVar = new p9.b(strW1111111111111113, bArr1111111111111113);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW1111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111111114);
                                                            bVar = new p9.b(strW1111111111111114, bArr1111111111111114);
                                                        } else {
                                                            String strW1111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111111115);
                                                            bVar = new p9.b(strW1111111111111115, bArr1111111111111115);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111116 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111116);
                                                        bVar = new p9.b(strW1111111111111116, bArr1111111111111116);
                                                    } else {
                                                        String strW1111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111117 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111117);
                                                        bVar = new p9.b(strW1111111111111117, bArr1111111111111117);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111118);
                                                        bVar = new p9.b(strW1111111111111118, bArr1111111111111118);
                                                    } else {
                                                        String strW1111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111119);
                                                        bVar = new p9.b(strW1111111111111119, bArr1111111111111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW11111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111110);
                                                    bVar = new p9.b(strW11111111111111110, bArr11111111111111110);
                                                } else {
                                                    String strW11111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111);
                                                    bVar = new p9.b(strW11111111111111111, bArr11111111111111111);
                                                }
                                            } else {
                                                if (iR != 65) {
                                                }
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 67) {
                                                            if (iR != 77) {
                                                                String strW11111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr11111111111111112 = new byte[i13];
                                                                qVar.b(0, i13, bArr11111111111111112);
                                                                bVar = new p9.b(strW11111111111111112, bArr11111111111111112);
                                                            } else {
                                                                String strW11111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                                byte[] bArr11111111111111113 = new byte[i13];
                                                                qVar.b(0, i13, bArr11111111111111113);
                                                                bVar = new p9.b(strW11111111111111113, bArr11111111111111113);
                                                            }
                                                        } else if (iR != 77) {
                                                            String strW11111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111114);
                                                            bVar = new p9.b(strW11111111111111114, bArr11111111111111114);
                                                        } else {
                                                            String strW11111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111115);
                                                            bVar = new p9.b(strW11111111111111115, bArr11111111111111115);
                                                        }
                                                    } else if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111116 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111116);
                                                            bVar = new p9.b(strW11111111111111116, bArr11111111111111116);
                                                        } else {
                                                            String strW11111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111117 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111117);
                                                            bVar = new p9.b(strW11111111111111117, bArr11111111111111117);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111118);
                                                        bVar = new p9.b(strW11111111111111118, bArr11111111111111118);
                                                    } else {
                                                        String strW11111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111119);
                                                        bVar = new p9.b(strW11111111111111119, bArr11111111111111119);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111111111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111111111110);
                                                            bVar = new p9.b(strW111111111111111110, bArr111111111111111110);
                                                        } else {
                                                            String strW111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111111111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111111111111);
                                                            bVar = new p9.b(strW111111111111111111, bArr111111111111111111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111112);
                                                        bVar = new p9.b(strW111111111111111112, bArr111111111111111112);
                                                    } else {
                                                        String strW111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111113);
                                                        bVar = new p9.b(strW111111111111111113, bArr111111111111111113);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111114 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111114);
                                                        bVar = new p9.b(strW111111111111111114, bArr111111111111111114);
                                                    } else {
                                                        String strW111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111115 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111115);
                                                        bVar = new p9.b(strW111111111111111115, bArr111111111111111115);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111116);
                                                    bVar = new p9.b(strW111111111111111116, bArr111111111111111116);
                                                } else {
                                                    String strW111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111117);
                                                    bVar = new p9.b(strW111111111111111117, bArr111111111111111117);
                                                }
                                            }
                                        } else if (i10 == 2) {
                                            if (iR != 80) {
                                            }
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111111111118 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111111111118);
                                                            bVar = new p9.b(strW111111111111111118, bArr111111111111111118);
                                                        } else {
                                                            String strW111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr111111111111111119 = new byte[i13];
                                                            qVar.b(0, i13, bArr111111111111111119);
                                                            bVar = new p9.b(strW111111111111111119, bArr111111111111111119);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111110 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111110);
                                                        bVar = new p9.b(strW1111111111111111110, bArr1111111111111111110);
                                                    } else {
                                                        String strW1111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111);
                                                        bVar = new p9.b(strW1111111111111111111, bArr1111111111111111111);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111112);
                                                        bVar = new p9.b(strW1111111111111111112, bArr1111111111111111112);
                                                    } else {
                                                        String strW1111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111113);
                                                        bVar = new p9.b(strW1111111111111111113, bArr1111111111111111113);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111114 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111114);
                                                    bVar = new p9.b(strW1111111111111111114, bArr1111111111111111114);
                                                } else {
                                                    String strW1111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111115 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111115);
                                                    bVar = new p9.b(strW1111111111111111115, bArr1111111111111111115);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111116 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111116);
                                                        bVar = new p9.b(strW1111111111111111116, bArr1111111111111111116);
                                                    } else {
                                                        String strW1111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111117 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111117);
                                                        bVar = new p9.b(strW1111111111111111117, bArr1111111111111111117);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111118 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111118);
                                                    bVar = new p9.b(strW1111111111111111118, bArr1111111111111111118);
                                                } else {
                                                    String strW1111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111119 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111119);
                                                    bVar = new p9.b(strW1111111111111111119, bArr1111111111111111119);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW11111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111110);
                                                    bVar = new p9.b(strW11111111111111111110, bArr11111111111111111110);
                                                } else {
                                                    String strW11111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111);
                                                    bVar = new p9.b(strW11111111111111111111, bArr11111111111111111111);
                                                }
                                            } else if (iR != 77) {
                                                String strW11111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111112 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111112);
                                                bVar = new p9.b(strW11111111111111111112, bArr11111111111111111112);
                                            } else {
                                                String strW11111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111113 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111113);
                                                bVar = new p9.b(strW11111111111111111113, bArr11111111111111111113);
                                            }
                                        } else {
                                            if (iR != 65) {
                                            }
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111111114 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111111114);
                                                            bVar = new p9.b(strW11111111111111111114, bArr11111111111111111114);
                                                        } else {
                                                            String strW11111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111111115 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111111115);
                                                            bVar = new p9.b(strW11111111111111111115, bArr11111111111111111115);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111116 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111116);
                                                        bVar = new p9.b(strW11111111111111111116, bArr11111111111111111116);
                                                    } else {
                                                        String strW11111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111117 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111117);
                                                        bVar = new p9.b(strW11111111111111111117, bArr11111111111111111117);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW11111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111118);
                                                        bVar = new p9.b(strW11111111111111111118, bArr11111111111111111118);
                                                    } else {
                                                        String strW11111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111119);
                                                        bVar = new p9.b(strW11111111111111111119, bArr11111111111111111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111110);
                                                    bVar = new p9.b(strW111111111111111111110, bArr111111111111111111110);
                                                } else {
                                                    String strW111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111);
                                                    bVar = new p9.b(strW111111111111111111111, bArr111111111111111111111);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111111112);
                                                        bVar = new p9.b(strW111111111111111111112, bArr111111111111111111112);
                                                    } else {
                                                        String strW111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111111113);
                                                        bVar = new p9.b(strW111111111111111111113, bArr111111111111111111113);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111114 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111114);
                                                    bVar = new p9.b(strW111111111111111111114, bArr111111111111111111114);
                                                } else {
                                                    String strW111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111115 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111115);
                                                    bVar = new p9.b(strW111111111111111111115, bArr111111111111111111115);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111116);
                                                    bVar = new p9.b(strW111111111111111111116, bArr111111111111111111116);
                                                } else {
                                                    String strW111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111117);
                                                    bVar = new p9.b(strW111111111111111111117, bArr111111111111111111117);
                                                }
                                            } else if (iR != 77) {
                                                String strW111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111111111118 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111111111118);
                                                bVar = new p9.b(strW111111111111111111118, bArr111111111111111111118);
                                            } else {
                                                String strW111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111111111119 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111111111119);
                                                bVar = new p9.b(strW111111111111111111119, bArr111111111111111111119);
                                            }
                                        }
                                    } else if (iR != 71) {
                                        if (i10 == 2) {
                                            if (iR != 80) {
                                            }
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW1111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111111111111110 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111111111111110);
                                                            bVar = new p9.b(strW1111111111111111111110, bArr1111111111111111111110);
                                                        } else {
                                                            String strW1111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr1111111111111111111111 = new byte[i13];
                                                            qVar.b(0, i13, bArr1111111111111111111111);
                                                            bVar = new p9.b(strW1111111111111111111111, bArr1111111111111111111111);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW1111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111112);
                                                        bVar = new p9.b(strW1111111111111111111112, bArr1111111111111111111112);
                                                    } else {
                                                        String strW1111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111113);
                                                        bVar = new p9.b(strW1111111111111111111113, bArr1111111111111111111113);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111114 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111114);
                                                        bVar = new p9.b(strW1111111111111111111114, bArr1111111111111111111114);
                                                    } else {
                                                        String strW1111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111115 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111115);
                                                        bVar = new p9.b(strW1111111111111111111115, bArr1111111111111111111115);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111111116);
                                                    bVar = new p9.b(strW1111111111111111111116, bArr1111111111111111111116);
                                                } else {
                                                    String strW1111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111111117);
                                                    bVar = new p9.b(strW1111111111111111111117, bArr1111111111111111111117);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111118);
                                                        bVar = new p9.b(strW1111111111111111111118, bArr1111111111111111111118);
                                                    } else {
                                                        String strW1111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111119);
                                                        bVar = new p9.b(strW1111111111111111111119, bArr1111111111111111111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW11111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111110);
                                                    bVar = new p9.b(strW11111111111111111111110, bArr11111111111111111111110);
                                                } else {
                                                    String strW11111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111111);
                                                    bVar = new p9.b(strW11111111111111111111111, bArr11111111111111111111111);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW11111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111112 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111112);
                                                    bVar = new p9.b(strW11111111111111111111112, bArr11111111111111111111112);
                                                } else {
                                                    String strW11111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111113 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111113);
                                                    bVar = new p9.b(strW11111111111111111111113, bArr11111111111111111111113);
                                                }
                                            } else if (iR != 77) {
                                                String strW11111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111111114 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111111114);
                                                bVar = new p9.b(strW11111111111111111111114, bArr11111111111111111111114);
                                            } else {
                                                String strW11111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111111115 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111111115);
                                                bVar = new p9.b(strW11111111111111111111115, bArr11111111111111111111115);
                                            }
                                        } else {
                                            if (iR != 65) {
                                            }
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 67) {
                                                        if (iR != 77) {
                                                            String strW11111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111111111116 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111111111116);
                                                            bVar = new p9.b(strW11111111111111111111116, bArr11111111111111111111116);
                                                        } else {
                                                            String strW11111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                            byte[] bArr11111111111111111111117 = new byte[i13];
                                                            qVar.b(0, i13, bArr11111111111111111111117);
                                                            bVar = new p9.b(strW11111111111111111111117, bArr11111111111111111111117);
                                                        }
                                                    } else if (iR != 77) {
                                                        String strW11111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111111118);
                                                        bVar = new p9.b(strW11111111111111111111118, bArr11111111111111111111118);
                                                    } else {
                                                        String strW11111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111111119);
                                                        bVar = new p9.b(strW11111111111111111111119, bArr11111111111111111111119);
                                                    }
                                                } else if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW111111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111111111110 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111111111110);
                                                        bVar = new p9.b(strW111111111111111111111110, bArr111111111111111111111110);
                                                    } else {
                                                        String strW111111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111111111111 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111111111111);
                                                        bVar = new p9.b(strW111111111111111111111111, bArr111111111111111111111111);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111112 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111112);
                                                    bVar = new p9.b(strW111111111111111111111112, bArr111111111111111111111112);
                                                } else {
                                                    String strW111111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111113 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111113);
                                                    bVar = new p9.b(strW111111111111111111111113, bArr111111111111111111111113);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW111111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111111111114 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111111111114);
                                                        bVar = new p9.b(strW111111111111111111111114, bArr111111111111111111111114);
                                                    } else {
                                                        String strW111111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr111111111111111111111115 = new byte[i13];
                                                        qVar.b(0, i13, bArr111111111111111111111115);
                                                        bVar = new p9.b(strW111111111111111111111115, bArr111111111111111111111115);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111116);
                                                    bVar = new p9.b(strW111111111111111111111116, bArr111111111111111111111116);
                                                } else {
                                                    String strW111111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111117);
                                                    bVar = new p9.b(strW111111111111111111111117, bArr111111111111111111111117);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW111111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111118 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111118);
                                                    bVar = new p9.b(strW111111111111111111111118, bArr111111111111111111111118);
                                                } else {
                                                    String strW111111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111119 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111119);
                                                    bVar = new p9.b(strW111111111111111111111119, bArr111111111111111111111119);
                                                }
                                            } else if (iR != 77) {
                                                String strW1111111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111111111111111110 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111111111111111110);
                                                bVar = new p9.b(strW1111111111111111111111110, bArr1111111111111111111111110);
                                            } else {
                                                String strW1111111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111111111111111111 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111111111111111111);
                                                bVar = new p9.b(strW1111111111111111111111111, bArr1111111111111111111111111);
                                            }
                                        }
                                    } else if (i10 == 2) {
                                        if (iR != 80) {
                                        }
                                        if (iR != 67) {
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW1111111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111111112 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111111112);
                                                        bVar = new p9.b(strW1111111111111111111111112, bArr1111111111111111111111112);
                                                    } else {
                                                        String strW1111111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr1111111111111111111111113 = new byte[i13];
                                                        qVar.b(0, i13, bArr1111111111111111111111113);
                                                        bVar = new p9.b(strW1111111111111111111111113, bArr1111111111111111111111113);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW1111111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111111111114 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111111111114);
                                                    bVar = new p9.b(strW1111111111111111111111114, bArr1111111111111111111111114);
                                                } else {
                                                    String strW1111111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111111111115 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111111111115);
                                                    bVar = new p9.b(strW1111111111111111111111115, bArr1111111111111111111111115);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW1111111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111111111116);
                                                    bVar = new p9.b(strW1111111111111111111111116, bArr1111111111111111111111116);
                                                } else {
                                                    String strW1111111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr1111111111111111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr1111111111111111111111117);
                                                    bVar = new p9.b(strW1111111111111111111111117, bArr1111111111111111111111117);
                                                }
                                            } else if (iR != 77) {
                                                String strW1111111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111111111111111118 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111111111111111118);
                                                bVar = new p9.b(strW1111111111111111111111118, bArr1111111111111111111111118);
                                            } else {
                                                String strW1111111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111111111111111119 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111111111111111119);
                                                bVar = new p9.b(strW1111111111111111111111119, bArr1111111111111111111111119);
                                            }
                                        } else if (iR != 67) {
                                            if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW11111111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111111110);
                                                    bVar = new p9.b(strW11111111111111111111111110, bArr11111111111111111111111110);
                                                } else {
                                                    String strW11111111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr11111111111111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr11111111111111111111111111);
                                                    bVar = new p9.b(strW11111111111111111111111111, bArr11111111111111111111111111);
                                                }
                                            } else if (iR != 77) {
                                                String strW11111111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111111111112 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111111111112);
                                                bVar = new p9.b(strW11111111111111111111111112, bArr11111111111111111111111112);
                                            } else {
                                                String strW11111111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111111111113 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111111111113);
                                                bVar = new p9.b(strW11111111111111111111111113, bArr11111111111111111111111113);
                                            }
                                        } else if (iR != 67) {
                                            if (iR != 77) {
                                                String strW11111111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111111111114 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111111111114);
                                                bVar = new p9.b(strW11111111111111111111111114, bArr11111111111111111111111114);
                                            } else {
                                                String strW11111111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr11111111111111111111111115 = new byte[i13];
                                                qVar.b(0, i13, bArr11111111111111111111111115);
                                                bVar = new p9.b(strW11111111111111111111111115, bArr11111111111111111111111115);
                                            }
                                        } else if (iR != 77) {
                                            String strW11111111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr11111111111111111111111116 = new byte[i13];
                                            qVar.b(0, i13, bArr11111111111111111111111116);
                                            bVar = new p9.b(strW11111111111111111111111116, bArr11111111111111111111111116);
                                        } else {
                                            String strW11111111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr11111111111111111111111117 = new byte[i13];
                                            qVar.b(0, i13, bArr11111111111111111111111117);
                                            bVar = new p9.b(strW11111111111111111111111117, bArr11111111111111111111111117);
                                        }
                                    } else {
                                        if (iR != 65) {
                                        }
                                        if (iR != 67) {
                                            if (iR != 67) {
                                                if (iR != 67) {
                                                    if (iR != 77) {
                                                        String strW11111111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111111111118 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111111111118);
                                                        bVar = new p9.b(strW11111111111111111111111118, bArr11111111111111111111111118);
                                                    } else {
                                                        String strW11111111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                        byte[] bArr11111111111111111111111119 = new byte[i13];
                                                        qVar.b(0, i13, bArr11111111111111111111111119);
                                                        bVar = new p9.b(strW11111111111111111111111119, bArr11111111111111111111111119);
                                                    }
                                                } else if (iR != 77) {
                                                    String strW111111111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111111110 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111111110);
                                                    bVar = new p9.b(strW111111111111111111111111110, bArr111111111111111111111111110);
                                                } else {
                                                    String strW111111111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111111111 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111111111);
                                                    bVar = new p9.b(strW111111111111111111111111111, bArr111111111111111111111111111);
                                                }
                                            } else if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW111111111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111111112 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111111112);
                                                    bVar = new p9.b(strW111111111111111111111111112, bArr111111111111111111111111112);
                                                } else {
                                                    String strW111111111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111111113 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111111113);
                                                    bVar = new p9.b(strW111111111111111111111111113, bArr111111111111111111111111113);
                                                }
                                            } else if (iR != 77) {
                                                String strW111111111111111111111111114 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111111111111111114 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111111111111111114);
                                                bVar = new p9.b(strW111111111111111111111111114, bArr111111111111111111111111114);
                                            } else {
                                                String strW111111111111111111111111115 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111111111111111115 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111111111111111115);
                                                bVar = new p9.b(strW111111111111111111111111115, bArr111111111111111111111111115);
                                            }
                                        } else if (iR != 67) {
                                            if (iR != 67) {
                                                if (iR != 77) {
                                                    String strW111111111111111111111111116 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111111116 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111111116);
                                                    bVar = new p9.b(strW111111111111111111111111116, bArr111111111111111111111111116);
                                                } else {
                                                    String strW111111111111111111111111117 = W(i10, iR, iR2, iR3, iR4);
                                                    byte[] bArr111111111111111111111111117 = new byte[i13];
                                                    qVar.b(0, i13, bArr111111111111111111111111117);
                                                    bVar = new p9.b(strW111111111111111111111111117, bArr111111111111111111111111117);
                                                }
                                            } else if (iR != 77) {
                                                String strW111111111111111111111111118 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111111111111111118 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111111111111111118);
                                                bVar = new p9.b(strW111111111111111111111111118, bArr111111111111111111111111118);
                                            } else {
                                                String strW111111111111111111111111119 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr111111111111111111111111119 = new byte[i13];
                                                qVar.b(0, i13, bArr111111111111111111111111119);
                                                bVar = new p9.b(strW111111111111111111111111119, bArr111111111111111111111111119);
                                            }
                                        } else if (iR != 67) {
                                            if (iR != 77) {
                                                String strW1111111111111111111111111110 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111111111111111111110 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111111111111111111110);
                                                bVar = new p9.b(strW1111111111111111111111111110, bArr1111111111111111111111111110);
                                            } else {
                                                String strW1111111111111111111111111111 = W(i10, iR, iR2, iR3, iR4);
                                                byte[] bArr1111111111111111111111111111 = new byte[i13];
                                                qVar.b(0, i13, bArr1111111111111111111111111111);
                                                bVar = new p9.b(strW1111111111111111111111111111, bArr1111111111111111111111111111);
                                            }
                                        } else if (iR != 77) {
                                            String strW1111111111111111111111111112 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr1111111111111111111111111112 = new byte[i13];
                                            qVar.b(0, i13, bArr1111111111111111111111111112);
                                            bVar = new p9.b(strW1111111111111111111111111112, bArr1111111111111111111111111112);
                                        } else {
                                            String strW1111111111111111111111111113 = W(i10, iR, iR2, iR3, iR4);
                                            byte[] bArr1111111111111111111111111113 = new byte[i13];
                                            qVar.b(0, i13, bArr1111111111111111111111111113);
                                            bVar = new p9.b(strW1111111111111111111111111113, bArr1111111111111111111111111113);
                                        }
                                    }
                                }
                                if (bVar == null) {
                                    String strW20 = W(i10, iR, iR2, iR3, iR4);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(strW20).length() + 50);
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strW20);
                                    sb2.append(", frameSize=");
                                    sb2.append(i13);
                                    Log.w("Id3Decoder", sb2.toString());
                                }
                                qVar.B(i12);
                                return bVar;
                            } catch (UnsupportedEncodingException unused) {
                                Log.w("Id3Decoder", "Unsupported character encoding");
                            } finally {
                                qVar.B(i12);
                            }
                        }
                    }
                } else {
                    if (i10 == 3) {
                        if ((iW & 128) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if ((iW & 64) != 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if ((iW & 32) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z14 = z19;
                        z15 = false;
                        z13 = z12;
                    } else if (i10 == 4) {
                        if ((iW & 64) != 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if ((iW & 8) != 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if ((iW & 4) != 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if ((iW & 2) != 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if ((iW & 1) != 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        boolean z22 = z17;
                        z13 = z18;
                        z11 = z16;
                        z12 = z22;
                    } else {
                        z11 = false;
                        z12 = false;
                        z13 = false;
                        z14 = false;
                        z15 = false;
                    }
                    if (z12) {
                        Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
                    } else {
                        Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
                    }
                }
                return null;
            }
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
        }
        qVar.B(qVar.f13438c);
        return null;
    }

    public static f M(int i10, q qVar) {
        int iR = qVar.r();
        String strV = V(iR);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.b(0, i11, bArr);
        int iY = Y(0, bArr);
        String str = new String(bArr, 0, iY, CharEncoding.ISO_8859_1);
        int i12 = iY + 1;
        int iX = X(i12, iR, bArr);
        String strP = P(strV, bArr, i12, iX);
        int iU = U(iR) + iX;
        int iX2 = X(iU, iR, bArr);
        String strP2 = P(strV, bArr, iU, iX2);
        int iU2 = U(iR) + iX2;
        return new f(str, strP, strP2, i11 <= iU2 ? z.f13460f : Arrays.copyOfRange(bArr, iU2, i11));
    }

    public static j N(int i10, q qVar) {
        int iW = qVar.w();
        int iT = qVar.t();
        int iT2 = qVar.t();
        int iR = qVar.r();
        int iR2 = qVar.r();
        i9.b bVar = new i9.b();
        bVar.j(qVar.f13438c, qVar.f13436a);
        bVar.k(qVar.f13437b * 8);
        int i11 = ((i10 - 10) * 8) / (iR + iR2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iG = bVar.g(iR);
            int iG2 = bVar.g(iR2);
            iArr[i12] = iG;
            iArr2[i12] = iG2;
        }
        return new j(iW, iT, iT2, iArr, iArr2);
    }

    public static k O(int i10, q qVar) {
        byte[] bArr = new byte[i10];
        qVar.b(0, i10, bArr);
        int iY = Y(0, bArr);
        String str = new String(bArr, 0, iY, CharEncoding.ISO_8859_1);
        int i11 = iY + 1;
        return new k(str, i10 <= i11 ? z.f13460f : Arrays.copyOfRange(bArr, i11, i10));
    }

    public static String P(String str, byte[] bArr, int i10, int i11) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, str);
    }

    public static l Q(int i10, q qVar, String str) {
        if (i10 < 1) {
            return null;
        }
        int iR = qVar.r();
        String strV = V(iR);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.b(0, i11, bArr);
        return new l(str, null, new String(bArr, 0, X(0, iR, bArr), strV));
    }

    public static l R(int i10, q qVar) {
        if (i10 < 1) {
            return null;
        }
        int iR = qVar.r();
        String strV = V(iR);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.b(0, i11, bArr);
        int iX = X(0, iR, bArr);
        String str = new String(bArr, 0, iX, strV);
        int iU = U(iR) + iX;
        return new l("TXXX", str, P(strV, bArr, iU, X(iU, iR, bArr)));
    }

    public static m S(int i10, q qVar, String str) {
        byte[] bArr = new byte[i10];
        qVar.b(0, i10, bArr);
        return new m(str, null, new String(bArr, 0, Y(0, bArr), CharEncoding.ISO_8859_1));
    }

    public static m T(int i10, q qVar) {
        if (i10 < 1) {
            return null;
        }
        int iR = qVar.r();
        String strV = V(iR);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.b(0, i11, bArr);
        int iX = X(0, iR, bArr);
        String str = new String(bArr, 0, iX, strV);
        int iU = U(iR) + iX;
        return new m("WXXX", str, P(CharEncoding.ISO_8859_1, bArr, iU, Y(iU, bArr)));
    }

    public static int U(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    public static String V(int i10) {
        if (i10 == 1) {
            return CharEncoding.UTF_16;
        }
        if (i10 != 2) {
            return i10 != 3 ? CharEncoding.ISO_8859_1 : "UTF-8";
        }
        return CharEncoding.UTF_16BE;
    }

    public static String W(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    public static int X(int i10, int i11, byte[] bArr) {
        int iY = Y(i10, bArr);
        if (i11 == 0 || i11 == 3) {
            return iY;
        }
        while (iY < bArr.length - 1) {
            if ((iY - i10) % 2 == 0 && bArr[iY + 1] == 0) {
                return iY;
            }
            iY = Y(iY + 1, bArr);
        }
        return bArr.length;
    }

    public static int Y(int i10, byte[] bArr) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    public static int Z(int i10, q qVar) {
        byte[] bArr = qVar.f13436a;
        int i11 = qVar.f13437b;
        int i12 = i11;
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= i11 + i10) {
                return i10;
            }
            if ((bArr[i12] & 255) == 255 && bArr[i13] == 0) {
                System.arraycopy(bArr, i12 + 2, bArr, i13, (i10 - (i12 - i11)) - 2);
                i10--;
            }
            i12 = i13;
        }
    }

    public static boolean a0(q qVar, int i10, int i11, boolean z10) {
        int iT;
        long jT;
        int iW;
        int i12;
        int i13 = qVar.f13437b;
        while (true) {
            try {
                boolean z11 = true;
                if (qVar.f13438c - qVar.f13437b < i11) {
                    qVar.B(i13);
                    return true;
                }
                if (i10 >= 3) {
                    iT = qVar.c();
                    jT = qVar.s();
                    iW = qVar.w();
                } else {
                    iT = qVar.t();
                    jT = qVar.t();
                    iW = 0;
                }
                if (iT == 0 && jT == 0 && iW == 0) {
                    qVar.B(i13);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jT) != 0) {
                        qVar.B(i13);
                        return false;
                    }
                    jT = (((jT >> 24) & 255) << 21) | (jT & 255) | (((jT >> 8) & 255) << 7) | (((jT >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iW & 64) != 0 ? 1 : 0;
                    if ((iW & 1) == 0) {
                        z11 = false;
                    }
                } else {
                    if (i10 == 3) {
                        i12 = (iW & 32) != 0 ? 1 : 0;
                        if ((iW & 128) == 0) {
                        }
                    } else {
                        i12 = 0;
                    }
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jT < i12) {
                    qVar.B(i13);
                    return false;
                }
                if (qVar.f13438c - qVar.f13437b < jT) {
                    qVar.B(i13);
                    return false;
                }
                qVar.C((int) jT);
            } catch (Throwable th2) {
                qVar.B(i13);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ec A[SYNTHETIC] */
    public final k9.a G(int i10, byte[] bArr) {
        String strA;
        boolean z10;
        b bVar;
        int i11;
        int i12;
        int iZ;
        h hVarL;
        ArrayList arrayList = new ArrayList();
        q qVar = new q(bArr, i10);
        boolean z11 = false;
        if (qVar.f13438c - qVar.f13437b < 10) {
            strA = "Data too short to be an ID3 tag";
        } else {
            int iT = qVar.t();
            if (iT == 4801587) {
                int iR = qVar.r();
                qVar.C(1);
                int iR2 = qVar.r();
                int iQ = qVar.q();
                if (iR == 2) {
                    if ((iR2 & 64) != 0) {
                        strA = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                    } else {
                        if (iR < 4 || (iR2 & 128) == 0) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        bVar = new b(iR, z10, iQ);
                    }
                } else {
                    if (iR == 3) {
                        if ((iR2 & 64) != 0) {
                            int iC = qVar.c();
                            qVar.C(iC);
                            iQ -= iC + 4;
                        }
                    } else if (iR == 4) {
                        if ((iR2 & 64) != 0) {
                            int iQ2 = qVar.q();
                            qVar.C(iQ2 - 4);
                            iQ -= iQ2;
                        }
                        if ((iR2 & 16) != 0) {
                            iQ -= 10;
                        }
                    } else {
                        strA = alldocumentreader.office.viewer.filereader.utils.d.a(57, "Skipped ID3 tag with unsupported majorVersion=", iR);
                    }
                    if (iR < 4) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    bVar = new b(iR, z10, iQ);
                }
                if (bVar == null) {
                    return null;
                }
                int i13 = qVar.f13437b;
                i11 = bVar.f15313a;
                i12 = i11 == 2 ? 6 : 10;
                iZ = bVar.f15315c;
                if (bVar.f15314b) {
                    iZ = Z(iZ, qVar);
                }
                qVar.A(i13 + iZ);
                if (!a0(qVar, i11, i12, false)) {
                    if (i11 == 4 || !a0(qVar, 4, i12, true)) {
                        a.a.m(56, "Failed to validate ID3 tag with majorVersion=", i11, "Id3Decoder");
                        return null;
                    }
                    z11 = true;
                }
                while (qVar.f13438c - qVar.f13437b >= i12) {
                    hVarL = L(i11, qVar, z11, i12, this.f15312a);
                    if (hVarL != null) {
                        arrayList.add(hVarL);
                    }
                }
                return new k9.a(arrayList);
            }
            String strValueOf = String.valueOf(String.format("%06X", Integer.valueOf(iT)));
            strA = strValueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(strValueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x");
        }
        Log.w("Id3Decoder", strA);
        bVar = null;
        if (bVar == null) {
            return null;
        }
        int i14 = qVar.f13437b;
        i11 = bVar.f15313a;
        if (i11 == 2) {
        }
        iZ = bVar.f15315c;
        if (bVar.f15314b) {
            iZ = Z(iZ, qVar);
        }
        qVar.A(i14 + iZ);
        if (!a0(qVar, i11, i12, false)) {
            if (i11 == 4) {
            }
            a.a.m(56, "Failed to validate ID3 tag with majorVersion=", i11, "Id3Decoder");
            return null;
        }
        while (qVar.f13438c - qVar.f13437b >= i12) {
            hVarL = L(i11, qVar, z11, i12, this.f15312a);
            if (hVarL != null) {
                arrayList.add(hVarL);
            }
        }
        return new k9.a(arrayList);
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final k9.a t(k9.d dVar, ByteBuffer byteBuffer) {
        return G(byteBuffer.limit(), byteBuffer.array());
    }
}
