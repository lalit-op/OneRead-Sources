package lb;

import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import com.google.android.gms.common.internal.j1;
import com.google.android.gms.common.internal.k1;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends j1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13940b;

    public s(byte[] bArr) {
        com.google.android.gms.common.internal.l.b(bArr.length == 25);
        this.f13940b = Arrays.hashCode(bArr);
    }

    public static byte[] r(String str) {
        try {
            return str.getBytes(CharEncoding.ISO_8859_1);
        } catch (UnsupportedEncodingException e4) {
            throw new AssertionError(e4);
        }
    }

    public abstract byte[] I();

    public final boolean equals(Object obj) {
        sb.a aVarZzd;
        if (obj != null && (obj instanceof k1)) {
            try {
                k1 k1Var = (k1) obj;
                if (k1Var.zzc() == this.f13940b && (aVarZzd = k1Var.zzd()) != null) {
                    return Arrays.equals(I(), (byte[]) sb.b.I(aVarZzd));
                }
                return false;
            } catch (RemoteException e4) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13940b;
    }

    @Override // com.google.android.gms.common.internal.k1
    public final int zzc() {
        return this.f13940b;
    }

    @Override // com.google.android.gms.common.internal.k1
    public final sb.a zzd() {
        return new sb.b(I());
    }
}
