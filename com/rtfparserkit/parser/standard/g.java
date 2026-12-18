package com.rtfparserkit.parser.standard;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements h {
    @Override // com.rtfparserkit.parser.standard.h
    public final void a(af.a aVar) {
        aVar.h();
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final ParserEventType getType() {
        return ParserEventType.GROUP_START_EVENT;
    }

    public final String toString() {
        return "[GroupStartEvent]";
    }
}
