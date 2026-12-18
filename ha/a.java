package ha;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a extends y9.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f12177m = new q();

    @Override // y9.e
    public final y9.f h(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        y9.a aVarA;
        q qVar = this.f12177m;
        qVar.z(i10, bArr);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i11 = qVar.f13438c;
            int i12 = qVar.f13437b;
            if (i11 - i12 <= 0) {
                return new z9.e(arrayList, 1);
            }
            if (i11 - i12 < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iC = qVar.c() - 8;
            if (qVar.c() == 1987343459) {
                CharSequence charSequenceF = null;
                y9.a.C0223a c0223aA = null;
                while (iC > 0) {
                    if (iC < 8) {
                        throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
                    }
                    int iC2 = qVar.c();
                    int iC3 = qVar.c();
                    int i13 = iC2 - 8;
                    String strM = z.m(qVar.f13437b, i13, qVar.f13436a);
                    qVar.C(i13);
                    iC = (iC - 8) - i13;
                    if (iC3 == 1937011815) {
                        f.d dVar = new f.d();
                        f.e(strM, dVar);
                        c0223aA = dVar.a();
                    } else if (iC3 == 1885436268) {
                        charSequenceF = f.f(null, strM.trim(), Collections.emptyList());
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (c0223aA != null) {
                    c0223aA.f19065a = charSequenceF;
                    aVarA = c0223aA.a();
                } else {
                    Pattern pattern = f.f12201a;
                    f.d dVar2 = new f.d();
                    dVar2.f12214c = charSequenceF;
                    aVarA = dVar2.a().a();
                }
                arrayList.add(aVarA);
            } else {
                qVar.C(iC);
            }
        }
    }
}
