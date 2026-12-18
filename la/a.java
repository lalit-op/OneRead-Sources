package la;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f13801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13803c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f13804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f13805f;

    public a(ArrayList arrayList, int i10, int i11, int i12, float f10, String str) {
        this.f13801a = arrayList;
        this.f13802b = i10;
        this.f13803c = i11;
        this.d = i12;
        this.f13804e = f10;
        this.f13805f = str;
    }

    public static a a(q qVar) throws ParserException {
        byte[] bArr;
        String strF;
        int i10;
        int i11;
        float f10;
        try {
            qVar.C(4);
            int iR = (qVar.r() & 3) + 1;
            if (iR == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iR2 = qVar.r() & 31;
            int i12 = 0;
            while (true) {
                bArr = a0.a.f75s0;
                if (i12 >= iR2) {
                    break;
                }
                int iW = qVar.w();
                int i13 = qVar.f13437b;
                qVar.C(iW);
                byte[] bArr2 = qVar.f13436a;
                byte[] bArr3 = new byte[iW + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i13, bArr3, 4, iW);
                arrayList.add(bArr3);
                i12++;
            }
            int iR3 = qVar.r();
            for (int i14 = 0; i14 < iR3; i14++) {
                int iW2 = qVar.w();
                int i15 = qVar.f13437b;
                qVar.C(iW2);
                byte[] bArr4 = qVar.f13436a;
                byte[] bArr5 = new byte[iW2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i15, bArr5, 4, iW2);
                arrayList.add(bArr5);
            }
            if (iR2 > 0) {
                ka.o.c cVarD = ka.o.d(iR, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i16 = cVarD.f13421e;
                int i17 = cVarD.f13422f;
                float f11 = cVarD.f13423g;
                strF = a0.a.f(cVarD.f13418a, cVarD.f13419b, cVarD.f13420c);
                i10 = i16;
                i11 = i17;
                f10 = f11;
            } else {
                strF = null;
                i10 = -1;
                i11 = -1;
                f10 = 1.0f;
            }
            return new a(arrayList, iR, i10, i11, f10, strF);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e4);
        }
    }
}
