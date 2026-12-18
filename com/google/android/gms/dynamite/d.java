package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class d implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0073a interfaceC0073a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0073a.b(context, str);
        bVar.f7378a = iB;
        int i10 = 0;
        int iA = iB != 0 ? interfaceC0073a.a(context, str, false) : interfaceC0073a.a(context, str, true);
        bVar.f7379b = iA;
        int i11 = bVar.f7378a;
        if (i11 == 0) {
            if (iA == 0) {
                bVar.f7380c = 0;
            }
            return bVar;
        }
        i10 = i11;
        if (i10 >= iA) {
            bVar.f7380c = -1;
        } else {
            bVar.f7380c = 1;
        }
        return bVar;
    }
}
