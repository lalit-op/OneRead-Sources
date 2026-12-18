package androidx.appcompat.widget.wps.fc.poifs.crypt;

import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryNode;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DocumentInputStream;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.NPOIFSFileSystem;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes.dex */
public class EncryptionInfo {
    private final int encryptionFlags;
    private final EncryptionHeader header;
    private final EncryptionVerifier verifier;
    private final int versionMajor;
    private final int versionMinor;

    public EncryptionInfo(DirectoryNode directoryNode) {
        EncryptionVerifier encryptionVerifier;
        DocumentInputStream documentInputStreamCreateDocumentInputStream = directoryNode.createDocumentInputStream("EncryptionInfo");
        short s10 = documentInputStreamCreateDocumentInputStream.readShort();
        this.versionMajor = s10;
        short s11 = documentInputStreamCreateDocumentInputStream.readShort();
        this.versionMinor = s11;
        int i10 = documentInputStreamCreateDocumentInputStream.readInt();
        this.encryptionFlags = i10;
        if (s10 == 4 && s11 == 4 && i10 == 64) {
            StringBuilder sb2 = new StringBuilder();
            int iAvailable = documentInputStreamCreateDocumentInputStream.available();
            byte[] bArr = new byte[iAvailable];
            documentInputStreamCreateDocumentInputStream.read(bArr);
            for (int i11 = 0; i11 < iAvailable; i11++) {
                sb2.append((char) bArr[i11]);
            }
            String string = sb2.toString();
            this.header = new EncryptionHeader(string);
            encryptionVerifier = new EncryptionVerifier(string);
        } else {
            documentInputStreamCreateDocumentInputStream.readInt();
            EncryptionHeader encryptionHeader = new EncryptionHeader(documentInputStreamCreateDocumentInputStream);
            this.header = encryptionHeader;
            encryptionVerifier = encryptionHeader.getAlgorithm() == 26625 ? new EncryptionVerifier(documentInputStreamCreateDocumentInputStream, 20) : new EncryptionVerifier(documentInputStreamCreateDocumentInputStream, 32);
        }
        this.verifier = encryptionVerifier;
    }

    public EncryptionInfo(NPOIFSFileSystem nPOIFSFileSystem) {
        this(nPOIFSFileSystem.getRoot());
    }

    public EncryptionInfo(POIFSFileSystem pOIFSFileSystem) {
        this(pOIFSFileSystem.getRoot());
    }

    public int getEncryptionFlags() {
        return this.encryptionFlags;
    }

    public EncryptionHeader getHeader() {
        return this.header;
    }

    public EncryptionVerifier getVerifier() {
        return this.verifier;
    }

    public int getVersionMajor() {
        return this.versionMajor;
    }

    public int getVersionMinor() {
        return this.versionMinor;
    }
}
