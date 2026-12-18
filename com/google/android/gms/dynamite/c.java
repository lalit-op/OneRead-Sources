package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class c implements DynamiteModule.a {
    /* JADX WARN: Code duplicated, block: B:7:0x001c A[DONT_INVERT, PHI: r4
  0x001c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0073a interfaceC0073a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.f7378a = interfaceC0073a.b(context, str);
        int iA = interfaceC0073a.a(context, str, true);
        bVar.f7379b = iA;
        int i10 = bVar.f7378a;
        if (i10 == 0) {
            i10 = 0;
            if (iA == 0) {
                bVar.f7380c = 0;
            } else if (i10 >= iA) {
                bVar.f7380c = -1;
            } else {
                bVar.f7380c = 1;
            }
        } else if (i10 >= iA) {
            bVar.f7380c = -1;
        } else {
            bVar.f7380c = 1;
        }
        return bVar;
    }
}
