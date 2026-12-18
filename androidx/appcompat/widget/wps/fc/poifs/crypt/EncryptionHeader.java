package androidx.appcompat.widget.wps.fc.poifs.crypt;

import androidx.appcompat.widget.wps.fc.EncryptedDocumentException;
import androidx.appcompat.widget.wps.fc.codec.Base64;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DocumentInputStream;
import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.NamedNodeMap;

/* JADX INFO: loaded from: classes.dex */
public class EncryptionHeader {
    public static final int ALGORITHM_AES_128 = 26126;
    public static final int ALGORITHM_AES_192 = 26127;
    public static final int ALGORITHM_AES_256 = 26128;
    public static final int ALGORITHM_RC4 = 26625;
    public static final int HASH_SHA1 = 32772;
    public static final int MODE_CBC = 2;
    public static final int MODE_CFB = 3;
    public static final int MODE_ECB = 1;
    public static final int PROVIDER_AES = 24;
    public static final int PROVIDER_RC4 = 1;
    private final int algorithm;
    private final int cipherMode;
    private final String cspName;
    private final int flags;
    private final int hashAlgorithm;
    private final byte[] keySalt;
    private final int keySize;
    private final int providerType;
    private final int sizeExtra;

    public EncryptionHeader(DocumentInputStream documentInputStream) {
        this.flags = documentInputStream.readInt();
        this.sizeExtra = documentInputStream.readInt();
        this.algorithm = documentInputStream.readInt();
        this.hashAlgorithm = documentInputStream.readInt();
        this.keySize = documentInputStream.readInt();
        this.providerType = documentInputStream.readInt();
        documentInputStream.readLong();
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            char c4 = (char) documentInputStream.readShort();
            if (c4 == 0) {
                this.cspName = sb2.toString();
                this.cipherMode = 1;
                this.keySalt = null;
                return;
            }
            sb2.append(c4);
        }
    }

    public EncryptionHeader(String str) {
        int i10;
        int i11;
        try {
            NamedNodeMap attributes = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(str.getBytes())).getElementsByTagName("keyData").item(0).getAttributes();
            this.keySize = Integer.parseInt(attributes.getNamedItem("keyBits").getNodeValue());
            this.flags = 0;
            this.sizeExtra = 0;
            this.cspName = null;
            int i12 = Integer.parseInt(attributes.getNamedItem("blockSize").getNodeValue());
            if (!"AES".equals(attributes.getNamedItem("cipherAlgorithm").getNodeValue())) {
                throw new EncryptedDocumentException("Unsupported cipher");
            }
            this.providerType = 24;
            if (i12 == 16) {
                i10 = ALGORITHM_AES_128;
            } else if (i12 == 24) {
                i10 = ALGORITHM_AES_192;
            } else {
                if (i12 != 32) {
                    throw new EncryptedDocumentException("Unsupported key length");
                }
                i10 = ALGORITHM_AES_256;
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
            String nodeValue2 = attributes.getNamedItem("hashAlgorithm").getNodeValue();
            int i13 = Integer.parseInt(attributes.getNamedItem("hashSize").getNodeValue());
            if (!"SHA1".equals(nodeValue2) || i13 != 20) {
                throw new EncryptedDocumentException("Unsupported hash algorithm");
            }
            this.hashAlgorithm = HASH_SHA1;
            String nodeValue3 = attributes.getNamedItem("saltValue").getNodeValue();
            int i14 = Integer.parseInt(attributes.getNamedItem("saltSize").getNodeValue());
            byte[] bArrDecodeBase64 = Base64.decodeBase64(nodeValue3.getBytes());
            this.keySalt = bArrDecodeBase64;
            if (bArrDecodeBase64.length != i14) {
                throw new EncryptedDocumentException("Invalid salt length");
            }
        } catch (Exception unused) {
            throw new EncryptedDocumentException("Cannot process encrypted office files!");
        }
    }

    public int getAlgorithm() {
        return this.algorithm;
    }

    public int getCipherMode() {
        return this.cipherMode;
    }

    public String getCspName() {
        return this.cspName;
    }

    public int getFlags() {
        return this.flags;
    }

    public int getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    public byte[] getKeySalt() {
        return this.keySalt;
    }

    public int getKeySize() {
        return this.keySize;
    }

    public int getProviderType() {
        return this.providerType;
    }

    public int getSizeExtra() {
        return this.sizeExtra;
    }
}
