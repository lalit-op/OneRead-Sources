package com.rtfparserkit.parser.standard;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements h {
    @Override // com.rtfparserkit.parser.standard.h
    public final void a(af.a aVar) {
        aVar.o();
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final ParserEventType getType() {
        return ParserEventType.DOCUMENT_END_EVENT;
    }

    public final String toString() {
        return "[DocumentEndEvent]";
    }
}
