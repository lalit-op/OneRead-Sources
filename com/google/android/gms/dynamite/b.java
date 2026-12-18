package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0073a interfaceC0073a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0073a.a(context, str, true);
        bVar.f7379b = iA;
        if (iA != 0) {
            bVar.f7380c = 1;
        } else {
            int iB = interfaceC0073a.b(context, str);
            bVar.f7378a = iB;
            if (iB != 0) {
                bVar.f7380c = -1;
            }
        }
        return bVar;
    }
}
