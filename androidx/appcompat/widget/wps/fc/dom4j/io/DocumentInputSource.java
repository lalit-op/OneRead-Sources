package androidx.appcompat.widget.wps.fc.dom4j.io;

import androidx.appcompat.widget.wps.fc.dom4j.Document;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes.dex */
class DocumentInputSource extends InputSource {
    private Document document;

    public DocumentInputSource() {
    }

    public DocumentInputSource(Document document) {
        this.document = document;
        setSystemId(document.getName());
    }

    @Override // org.xml.sax.InputSource
    public Reader getCharacterStream() {
        try {
            StringWriter stringWriter = new StringWriter();
            XMLWriter xMLWriter = new XMLWriter(stringWriter);
            xMLWriter.write(this.document);
            xMLWriter.flush();
            return new StringReader(stringWriter.toString());
        } catch (IOException e4) {
            return new Reader() { // from class: androidx.appcompat.widget.wps.fc.dom4j.io.DocumentInputSource.1
                @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // java.io.Reader
                public int read(char[] cArr, int i10, int i11) throws IOException {
                    throw e4;
                }
            };
        }
    }

    public Document getDocument() {
        return this.document;
    }

    @Override // org.xml.sax.InputSource
    public void setCharacterStream(Reader reader) {
        throw new UnsupportedOperationException();
    }

    public void setDocument(Document document) {
        this.document = document;
        setSystemId(document.getName());
    }
}
