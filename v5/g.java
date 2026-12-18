package v5;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c<u5.b> {
    public g(Context context, a6.a aVar) {
        super((w5.e) w5.g.a(context, aVar).f17523c);
    }

    @Override // v5.c
    public final boolean b(p pVar) {
        NetworkType networkType = pVar.f18902j.f15191a;
        return networkType == NetworkType.UNMETERED || (Build.VERSION.SDK_INT >= 30 && networkType == NetworkType.TEMPORARILY_UNMETERED);
    }

    @Override // v5.c
    public final boolean c(u5.b bVar) {
        u5.b bVar2 = bVar;
        return !bVar2.f16474a || bVar2.f16476c;
    }
}
