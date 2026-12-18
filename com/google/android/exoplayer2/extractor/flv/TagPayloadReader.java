package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import ka.q;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f6082a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    public TagPayloadReader(w wVar) {
        this.f6082a = wVar;
    }

    public abstract boolean a(q qVar);

    public abstract boolean b(long j10, q qVar);
}
