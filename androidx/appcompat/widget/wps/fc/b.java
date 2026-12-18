package androidx.appcompat.widget.wps.fc;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    protected a document;

    public b(a aVar) {
        this.document = aVar;
    }

    public b(b bVar) {
        this.document = bVar.document;
    }

    public abstract b getMetadataTextExtractor();

    public abstract String getText();
}
