package l9;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import k9.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.appcompat.widget.wps.system.b {
    @Override // androidx.appcompat.widget.wps.system.b
    public final k9.a t(d dVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 116) {
            return null;
        }
        i9.b bVar = new i9.b(byteBuffer.array(), byteBuffer.limit());
        bVar.m(12);
        int iD = (bVar.d() + bVar.g(12)) - 4;
        bVar.m(44);
        bVar.n(bVar.g(12));
        bVar.m(16);
        ArrayList arrayList = new ArrayList();
        while (bVar.d() < iD) {
            bVar.m(48);
            int iG = bVar.g(8);
            bVar.m(4);
            int iD2 = bVar.d() + bVar.g(12);
            String str = null;
            String str2 = null;
            while (bVar.d() < iD2) {
                int iG2 = bVar.g(8);
                int iG3 = bVar.g(8);
                int iD3 = bVar.d() + iG3;
                if (iG2 == 2) {
                    int iG4 = bVar.g(16);
                    bVar.m(8);
                    if (iG4 == 3) {
                        while (bVar.d() < iD3) {
                            int iG5 = bVar.g(8);
                            Charset charset = com.google.common.base.b.f8158a;
                            byte[] bArr = new byte[iG5];
                            bVar.i(iG5, bArr);
                            str = new String(bArr, charset);
                            int iG6 = bVar.g(8);
                            for (int i10 = 0; i10 < iG6; i10++) {
                                bVar.n(bVar.g(8));
                            }
                        }
                    }
                } else if (iG2 == 21) {
                    Charset charset2 = com.google.common.base.b.f8158a;
                    byte[] bArr2 = new byte[iG3];
                    bVar.i(iG3, bArr2);
                    str2 = new String(bArr2, charset2);
                }
                bVar.k(iD3 * 8);
            }
            bVar.k(iD2 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new a(iG, str2.length() != 0 ? str.concat(str2) : new String(str)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new k9.a(arrayList);
    }
}
