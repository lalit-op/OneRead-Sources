package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class r8 extends n<s8> {
    public static r8 a() {
        return new r8();
    }

    @Override // com.my.target.n
    public s8 a(s8 s8Var, j jVar, Context context) {
        l8 l8VarC = s8Var.c();
        if (l8VarC == null) {
            o4 o4VarB = s8Var.b();
            if (o4VarB == null || !o4VarB.b()) {
                return null;
            }
            return s8Var;
        }
        c adChoices = l8VarC.getAdChoices();
        if (adChoices == null) {
            return s8Var;
        }
        d2.a(adChoices.c()).a(jVar.getSlotId(), l8VarC.getId()).c(context);
        return s8Var;
    }
}
