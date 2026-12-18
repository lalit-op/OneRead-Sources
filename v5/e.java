package v5;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c<u5.b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f17005e = p5.h.e("NetworkMeteredCtrlr");

    public e(Context context, a6.a aVar) {
        super((w5.e) w5.g.a(context, aVar).f17523c);
    }

    @Override // v5.c
    public final boolean b(p pVar) {
        return pVar.f18902j.f15191a == NetworkType.METERED;
    }

    @Override // v5.c
    public final boolean c(u5.b bVar) {
        u5.b bVar2 = bVar;
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar2.f16474a && bVar2.f16476c) ? false : true;
        }
        p5.h.c().a(f17005e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar2.f16474a;
    }
}
