package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import k8.c;
import k8.f;
import k8.j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements c {
    @Override // k8.c
    public j create(f fVar) {
        return new h8.c(fVar.a(), fVar.d(), fVar.c());
    }
}
