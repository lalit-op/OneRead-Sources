package la;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f13831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13833c;
    public final String d;

    public f(List list, int i10, float f10, String str) {
        this.f13831a = list;
        this.f13832b = i10;
        this.f13833c = f10;
        this.d = str;
    }

    public static f a(q qVar) throws ParserException {
        try {
            qVar.C(21);
            int iR = qVar.r() & 3;
            int iR2 = qVar.r();
            int i10 = qVar.f13437b;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < iR2; i13++) {
                qVar.C(1);
                int iW = qVar.w();
                for (int i14 = 0; i14 < iW; i14++) {
                    int iW2 = qVar.w();
                    i12 += iW2 + 4;
                    qVar.C(iW2);
                }
            }
            qVar.B(i10);
            byte[] bArr = new byte[i12];
            String strG = null;
            float f10 = 1.0f;
            int i15 = 0;
            int i16 = 0;
            while (i15 < iR2) {
                int iR3 = qVar.r() & ShapeTypes.VERTICAL_SCROLL;
                int iW3 = qVar.w();
                int i17 = 0;
                while (i17 < iW3) {
                    int iW4 = qVar.w();
                    System.arraycopy(ka.o.f13407a, i11, bArr, i16, 4);
                    int i18 = i16 + 4;
                    System.arraycopy(qVar.f13436a, qVar.f13437b, bArr, i18, iW4);
                    if (iR3 == 33 && i17 == 0) {
                        ka.o.a aVarC = ka.o.c(i18, i18 + iW4, bArr);
                        float f11 = aVarC.f13415g;
                        strG = a0.a.g(aVarC.f13410a, aVarC.f13411b, aVarC.f13412c, aVarC.d, aVarC.f13413e, aVarC.f13414f);
                        f10 = f11;
                    }
                    i16 = i18 + iW4;
                    qVar.C(iW4);
                    i17++;
                    iR2 = iR2;
                    i11 = 0;
                }
                i15++;
                i11 = 0;
            }
            return new f(i12 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iR + 1, f10, strG);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e4);
        }
    }
}
