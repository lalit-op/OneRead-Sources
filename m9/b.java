package m9;

import java.nio.ByteBuffer;
import java.util.Arrays;
import k9.d;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.appcompat.widget.wps.system.b {
    public static a G(q qVar) {
        String strL = qVar.l();
        strL.getClass();
        String strL2 = qVar.l();
        strL2.getClass();
        return new a(strL, strL2, qVar.k(), qVar.k(), Arrays.copyOfRange(qVar.f13436a, qVar.f13437b, qVar.f13438c));
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final k9.a t(d dVar, ByteBuffer byteBuffer) {
        return new k9.a(G(new q(byteBuffer.array(), byteBuffer.limit())));
    }
}
