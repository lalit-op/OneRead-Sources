package androidx.appcompat.widget.wps.fc.poifs.crypt;

import androidx.appcompat.widget.wps.fc.EncryptedDocumentException;
import androidx.appcompat.widget.wps.fc.codec.Base64;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DocumentInputStream;
import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
public class EncryptionVerifier {
    private final int algorithm;
    private final int cipherMode;
    private final byte[] encryptedKey;
    private final byte[] salt;
    private final int spinCount;
    private final byte[] verifier;
    private final byte[] verifierHash;
    private final int verifierHashSize;

    public EncryptionVerifier(DocumentInputStream documentInputStream, int i10) {
        if (documentInputStream.readInt() != 16) {
            throw new RuntimeException("Salt size != 16 !?");
        }
        byte[] bArr = new byte[16];
        this.salt = bArr;
        documentInputStream.readFully(bArr);
        byte[] bArr2 = new byte[16];
        this.verifier = bArr2;
        documentInputStream.readFully(bArr2);
        this.verifierHashSize = documentInputStream.readInt();
        byte[] bArr3 = new byte[i10];
        this.verifierHash = bArr3;
        documentInputStream.readFully(bArr3);
        this.spinCount = 50000;
        this.algorithm = EncryptionHeader.ALGORITHM_AES_128;
        this.cipherMode = 1;
        this.encryptedKey = null;
    }

    public EncryptionVerifier(String str) {
        NamedNodeMap attributes;
        int i10;
        int i11;
        try {
            NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(str.getBytes())).getElementsByTagName("keyEncryptor");
            int i12 = 0;
            NodeList childNodes = elementsByTagName.item(0).getChildNodes();
            while (true) {
                if (i12 >= childNodes.getLength()) {
                    attributes = null;
                    break;
                }
                Node nodeItem = childNodes.item(i12);
                if (nodeItem.getNodeName().equals("p:encryptedKey")) {
                    attributes = nodeItem.getAttributes();
                    break;
                }
                i12++;
            }
            if (attributes == null) {
                throw new EncryptedDocumentException("Cannot process encrypted office files!");
            }
            this.spinCount = Integer.parseInt(attributes.getNamedItem("spinCount").getNodeValue());
            this.verifier = Base64.decodeBase64(attributes.getNamedItem("encryptedVerifierHashInput").getNodeValue().getBytes());
            byte[] bArrDecodeBase64 = Base64.decodeBase64(attributes.getNamedItem("saltValue").getNodeValue().getBytes());
            this.salt = bArrDecodeBase64;
            this.encryptedKey = Base64.decodeBase64(attributes.getNamedItem("encryptedKeyValue").getNodeValue().getBytes());
            if (Integer.parseInt(attributes.getNamedItem("saltSize").getNodeValue()) != bArrDecodeBase64.length) {
                throw new EncryptedDocumentException("Cannot process encrypted office files!");
            }
            this.verifierHash = Base64.decodeBase64(attributes.getNamedItem("encryptedVerifierHashValue").getNodeValue().getBytes());
            int i13 = Integer.parseInt(attributes.getNamedItem("blockSize").getNodeValue());
            if (!"AES".equals(attributes.getNamedItem("cipherAlgorithm").getNodeValue())) {
                throw new EncryptedDocumentException("Unsupported cipher");
            }
            if (i13 == 16) {
                i10 = EncryptionHeader.ALGORITHM_AES_128;
            } else if (i13 == 24) {
                i10 = EncryptionHeader.ALGORITHM_AES_192;
            } else {
                if (i13 != 32) {
                    throw new EncryptedDocumentException("Unsupported block size");
                }
                i10 = EncryptionHeader.ALGORITHM_AES_256;
            }
            this.algorithm = i10;
            String nodeValue = attributes.getNamedItem("cipherChaining").getNodeValue();
            if ("ChainingModeCBC".equals(nodeValue)) {
                i11 = 2;
            } else {
                if (!"ChainingModeCFB".equals(nodeValue)) {
                    throw new EncryptedDocumentException("Unsupported chaining mode");
                }
                i11 = 3;
            }
            this.cipherMode = i11;
            this.verifierHashSize = Integer.parseInt(attributes.getNamedItem("hashSize").getNodeValue());
        } catch (Exception unused) {
            throw new EncryptedDocumentException("Unable to parse keyEncryptor");
        }
    }

    public int getAlgorithm() {
        return this.algorithm;
    }

    public int getCipherMode() {
        return this.cipherMode;
    }

    public byte[] getEncryptedKey() {
        return this.encryptedKey;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public int getSpinCount() {
        return this.spinCount;
    }

    public byte[] getVerifier() {
        return this.verifier;
    }

    public byte[] getVerifierHash() {
        return this.verifierHash;
    }
}
