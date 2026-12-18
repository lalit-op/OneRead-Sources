package v8;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f17013a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f17014b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: v8.a$a, reason: collision with other inner class name */
    public static final class C0210a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f17017c;

        public C0210a(int i10, int i11, String str) {
            this.f17015a = i10;
            this.f17016b = i11;
            this.f17017c = str;
        }
    }

    public static int a(i9.b bVar) throws ParserException {
        int iG = bVar.g(4);
        if (iG == 15) {
            return bVar.g(24);
        }
        if (iG < 13) {
            return f17013a[iG];
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static C0210a b(i9.b bVar, boolean z10) throws ParserException {
        int iG = bVar.g(5);
        if (iG == 31) {
            iG = bVar.g(6) + 32;
        }
        int iA = a(bVar);
        int iG2 = bVar.g(4);
        String strA = alldocumentreader.office.viewer.filereader.utils.d.a(19, "mp4a.40.", iG);
        if (iG == 5 || iG == 29) {
            iA = a(bVar);
            int iG3 = bVar.g(5);
            if (iG3 == 31) {
                iG3 = bVar.g(6) + 32;
            }
            iG = iG3;
            if (iG == 22) {
                iG2 = bVar.g(4);
            }
        }
        if (z10) {
            if (iG != 1 && iG != 2 && iG != 3 && iG != 4 && iG != 6 && iG != 7 && iG != 17) {
                switch (iG) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(42);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iG);
                        throw ParserException.createForUnsupportedContainerFeature(sb2.toString());
                }
            }
            if (bVar.f()) {
                Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (bVar.f()) {
                bVar.m(14);
            }
            boolean zF = bVar.f();
            if (iG2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iG == 6 || iG == 20) {
                bVar.m(3);
            }
            if (zF) {
                if (iG == 22) {
                    bVar.m(16);
                }
                if (iG == 17 || iG == 19 || iG == 20 || iG == 23) {
                    bVar.m(3);
                }
                bVar.m(1);
            }
            switch (iG) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iG4 = bVar.g(2);
                    if (iG4 == 2 || iG4 == 3) {
                        StringBuilder sb3 = new StringBuilder(33);
                        sb3.append("Unsupported epConfig: ");
                        sb3.append(iG4);
                        throw ParserException.createForUnsupportedContainerFeature(sb3.toString());
                    }
                    break;
            }
        }
        int i10 = f17014b[iG2];
        if (i10 != -1) {
            return new C0210a(iA, i10, strA);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static C0210a c(byte[] bArr) {
        return b(new i9.b(bArr, 1, 0), false);
    }
}
