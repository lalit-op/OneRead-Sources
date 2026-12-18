package com.rtfparserkit.parser.standard;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f10078a;

    public a(byte[] bArr) {
        this.f10078a = bArr;
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final void a(af.a aVar) {
        aVar.p(this.f10078a);
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final ParserEventType getType() {
        return ParserEventType.BINARY_BYTES_EVENT;
    }

    public final String toString() {
        return a.j.j(new StringBuilder("[BinaryBytesEvent "), this.f10078a.length, " bytes]");
    }
}
