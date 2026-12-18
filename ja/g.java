package ja;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import java.net.URLDecoder;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f13040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f13041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13043h;

    public g() {
        super(false);
    }

    @Override // ja.h
    public final void close() {
        if (this.f13041f != null) {
            this.f13041f = null;
            p();
        }
        this.f13040e = null;
    }

    @Override // ja.h
    public final Uri l() {
        j jVar = this.f13040e;
        if (jVar != null) {
            return jVar.f13049a;
        }
        return null;
    }

    @Override // ja.h
    public final long m(j jVar) throws DataSourceException, ParserException {
        q(jVar);
        this.f13040e = jVar;
        Uri uri = jVar.f13049a;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        ka.a.b(strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "), zEquals);
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i10 = z.f13456a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 23);
            sb2.append("Unexpected URI format: ");
            sb2.append(strValueOf2);
            throw ParserException.createForMalformedDataOfUnknownType(sb2.toString(), null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f13041f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e4) {
                String strValueOf3 = String.valueOf(str);
                throw ParserException.createForMalformedDataOfUnknownType(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e4);
            }
        } else {
            this.f13041f = z.w(URLDecoder.decode(str, com.google.common.base.b.f8158a.name()));
        }
        byte[] bArr = this.f13041f;
        long length = bArr.length;
        long j10 = jVar.f13053f;
        if (j10 > length) {
            this.f13041f = null;
            throw new DataSourceException(2008);
        }
        int i11 = (int) j10;
        this.f13042g = i11;
        int length2 = bArr.length - i11;
        this.f13043h = length2;
        long j11 = jVar.f13054g;
        if (j11 != -1) {
            this.f13043h = (int) Math.min(length2, j11);
        }
        r(jVar);
        return j11 != -1 ? j11 : this.f13043h;
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f13043h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f13041f;
        int i13 = z.f13456a;
        System.arraycopy(bArr2, this.f13042g, bArr, i10, iMin);
        this.f13042g += iMin;
        this.f13043h -= iMin;
        o(iMin);
        return iMin;
    }
}
