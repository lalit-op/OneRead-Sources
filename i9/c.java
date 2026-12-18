package i9;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import ka.q;
import y8.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12459b;

        public a(int i10, long j10) {
            this.f12458a = i10;
            this.f12459b = j10;
        }

        public static a a(i iVar, q qVar) {
            iVar.a(0, 8, qVar.f13436a);
            qVar.B(0);
            return new a(qVar.c(), qVar.h());
        }
    }

    public static boolean a(i iVar) {
        q qVar = new q(8);
        int i10 = a.a(iVar, qVar).f12458a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        iVar.a(0, 4, qVar.f13436a);
        qVar.B(0);
        int iC = qVar.c();
        if (iC == 1463899717) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(34);
        sb2.append("Unsupported form type: ");
        sb2.append(iC);
        Log.e("WavHeaderReader", sb2.toString());
        return false;
    }

    public static a b(int i10, i iVar, q qVar) throws ParserException {
        while (true) {
            a aVarA = a.a(iVar, qVar);
            int i11 = aVarA.f12458a;
            if (i11 == i10) {
                return aVarA;
            }
            a.a.m(39, "Ignoring unknown WAV chunk: ", i11, "WavHeaderReader");
            long j10 = aVarA.f12459b + 8;
            if (j10 > 2147483647L) {
                StringBuilder sb2 = new StringBuilder(51);
                sb2.append("Chunk is too large (~2GB+) to skip; id: ");
                sb2.append(i11);
                throw ParserException.createForUnsupportedContainerFeature(sb2.toString());
            }
            iVar.j((int) j10);
        }
    }
}
