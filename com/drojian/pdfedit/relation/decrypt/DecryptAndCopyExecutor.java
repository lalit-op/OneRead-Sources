package com.drojian.pdfedit.relation.decrypt;

import lib.zj.pdfeditor.PDFListener;

/* JADX INFO: loaded from: classes.dex */
public final class DecryptAndCopyExecutor implements PDFListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5629a;

    public void onPdfEvent(int i10, int i11, Object obj) {
        if (i11 == 0 || this.f5629a) {
            return;
        }
        this.f5629a = true;
        throw null;
    }
}
