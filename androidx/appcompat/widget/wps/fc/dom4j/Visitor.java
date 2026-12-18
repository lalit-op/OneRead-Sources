package androidx.appcompat.widget.wps.fc.dom4j;

/* JADX INFO: loaded from: classes.dex */
public interface Visitor {
    void visit(Attribute attribute);

    void visit(CDATA cdata);

    void visit(Comment comment);

    void visit(Document document);

    void visit(DocumentType documentType);

    void visit(Element element);

    void visit(Entity entity);

    void visit(Namespace namespace);

    void visit(ProcessingInstruction processingInstruction);

    void visit(Text text);
}
