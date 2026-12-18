package com.rtfparserkit.parser.standard;

import com.rtfparserkit.rtf.Command;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Command f10079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10081c;
    public final boolean d;

    public b(Command command, int i10, boolean z10, boolean z11) {
        this.f10079a = command;
        this.f10080b = i10;
        this.f10081c = z10;
        this.d = z11;
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final void a(af.a aVar) {
        aVar.l(this.f10079a, this.f10080b, this.f10081c);
    }

    @Override // com.rtfparserkit.parser.standard.h
    public final ParserEventType getType() {
        return ParserEventType.COMMAND_EVENT;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("[CommandEvent command=");
        sb2.append(this.f10079a);
        if (this.f10081c) {
            str = " parameter=" + this.f10080b;
        } else {
            str = "";
        }
        sb2.append(str);
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.d ? " optional" : "", "]");
    }
}
