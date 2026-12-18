package com.google.android.gms.internal.measurement;

import alldocumentreader.office.viewer.filereader.utils.d;

/* JADX INFO: loaded from: classes2.dex */
final class zzny extends IllegalArgumentException {
    public zzny(int i10, int i11) {
        super(d.c("Unpaired surrogate at index ", i10, " of ", i11));
    }
}
