package v5;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c<u5.b> {
    public d(Context context, a6.a aVar) {
        super((w5.e) w5.g.a(context, aVar).f17523c);
    }

    @Override // v5.c
    public final boolean b(p pVar) {
        return pVar.f18902j.f15191a == NetworkType.CONNECTED;
    }

    @Override // v5.c
    public final boolean c(u5.b bVar) {
        u5.b bVar2 = bVar;
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar2.f16474a && bVar2.f16475b) ? false : true;
        }
        return true ^ bVar2.f16474a;
    }
}
