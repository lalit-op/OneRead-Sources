package com.rtfparserkit.parser.standard;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements cf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final af.a f10082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f10083b = new ArrayDeque();

    public c(af.a aVar) {
        this.f10082a = aVar;
    }

    @Override // cf.b
    public final boolean b() {
        return false;
    }

    @Override // cf.b
    public final h c() {
        return (h) this.f10083b.getLast();
    }

    @Override // cf.b
    public final void d() {
        this.f10083b.removeLast();
    }

    @Override // cf.b
    public final void e(h hVar) {
        ParserEventType type = hVar.getType();
        ParserEventType parserEventType = ParserEventType.DOCUMENT_END_EVENT;
        ArrayDeque arrayDeque = this.f10083b;
        af.a aVar = this.f10082a;
        if (type == parserEventType) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((h) it.next()).a(aVar);
            }
            arrayDeque.clear();
        } else {
            h hVar2 = (h) arrayDeque.peekLast();
            if (hVar2 != null) {
                ParserEventType type2 = hVar2.getType();
                ParserEventType parserEventType2 = ParserEventType.STRING_EVENT;
                if (type2 == parserEventType2 && hVar.getType() == parserEventType2) {
                    hVar = new j(((j) arrayDeque.removeLast()).f10094a + ((j) hVar).f10094a);
                }
            }
            arrayDeque.add(hVar);
            if (arrayDeque.size() <= 5) {
                return;
            } else {
                hVar = (h) arrayDeque.removeFirst();
            }
        }
        hVar.a(aVar);
    }
}
