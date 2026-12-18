package com.rtfparserkit.parser.standard;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements h {
    @Override // com.rtfparserkit.parser.standard.h
    public final void a(af.a aVar) {
        aVar.e();
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final ParserEventType getType() {
        return ParserEventType.DOCUMENT_START_EVENT;
    }

    public final String toString() {
        return "[DocumentStartEvent]";
    }
}
