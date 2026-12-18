package f9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.nio.ByteBuffer;
import java.util.UUID;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f11199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f11201c;

        public a(UUID uuid, int i10, byte[] bArr) {
            this.f11199a = uuid;
            this.f11200b = i10;
            this.f11201c = bArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static a b(byte[] bArr) {
        q qVar = new q(bArr);
        if (qVar.f13438c < 32) {
            return null;
        }
        qVar.B(0);
        if (qVar.c() != (qVar.f13438c - qVar.f13437b) + 4 || qVar.c() != 1886614376) {
            return null;
        }
        int iC = (qVar.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (iC > 1) {
            a.a.m(37, "Unsupported pssh version: ", iC, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(qVar.k(), qVar.k());
        if (iC == 1) {
            qVar.C(qVar.u() * 16);
        }
        int iU = qVar.u();
        if (iU != qVar.f13438c - qVar.f13437b) {
            return null;
        }
        byte[] bArr2 = new byte[iU];
        qVar.b(0, iU, bArr2);
        return new a(uuid, iC, bArr2);
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        a aVarB = b(bArr);
        if (aVarB == null) {
            return null;
        }
        UUID uuid2 = aVarB.f11199a;
        if (uuid.equals(uuid2)) {
            return aVarB.f11201c;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(uuid2);
        StringBuilder sbF = a.a.f(strValueOf2.length() + strValueOf.length() + 33, "UUID mismatch. Expected: ", strValueOf, ", got: ", strValueOf2);
        sbF.append(".");
        Log.w("PsshAtomUtil", sbF.toString());
        return null;
    }
}
