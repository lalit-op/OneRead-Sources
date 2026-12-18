package com.rtfparserkit.parser.standard;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10094a;

    public j(String str) {
        this.f10094a = str;
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final void a(af.a aVar) {
        aVar.k(this.f10094a);
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final ParserEventType getType() {
        return ParserEventType.STRING_EVENT;
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("[StringEvent data="), this.f10094a, "]");
    }
}
