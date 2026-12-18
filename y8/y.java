package y8;

import android.util.Base64;
import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f19039a;

        public a(String[] strArr) {
            this.f19039a = strArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f19040a;

        public b(boolean z10) {
            this.f19040a = z10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19043c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f19044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f19045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f19046g;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, byte[] bArr) {
            this.f19041a = i10;
            this.f19042b = i11;
            this.f19043c = i12;
            this.d = i13;
            this.f19044e = i14;
            this.f19045f = i15;
            this.f19046g = bArr;
        }
    }

    public static k9.a a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            int i11 = z.f13456a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                Log.w("VorbisUtil", str.length() != 0 ? "Failed to parse Vorbis comment: ".concat(str) : new String("Failed to parse Vorbis comment: "));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(n9.a.l(new ka.q(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e4) {
                    ka.a.i("VorbisUtil", "Failed to parse vorbis picture", e4);
                }
            } else {
                arrayList.add(new s9.a(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new k9.a(arrayList);
    }

    public static a b(ka.q qVar, boolean z10, boolean z11) throws ParserException {
        if (z10) {
            c(3, qVar, false);
        }
        qVar.o((int) qVar.h());
        long jH = qVar.h();
        String[] strArr = new String[(int) jH];
        for (int i10 = 0; i10 < jH; i10++) {
            strArr[i10] = qVar.o((int) qVar.h());
        }
        if (z11 && (qVar.r() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new a(strArr);
    }

    public static boolean c(int i10, ka.q qVar, boolean z10) throws ParserException {
        int i11 = qVar.f13438c;
        int i12 = qVar.f13437b;
        if (i11 - i12 < 7) {
            if (z10) {
                return false;
            }
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("too short header: ");
            sb2.append(i11 - i12);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        if (qVar.r() != i10) {
            if (z10) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i10));
            throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (qVar.r() == 118 && qVar.r() == 111 && qVar.r() == 114 && qVar.r() == 98 && qVar.r() == 105 && qVar.r() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }
}
