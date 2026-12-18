package androidx.appcompat.widget.wps.fc.poifs.storage;

import androidx.appcompat.widget.wps.fc.poifs.common.POIFSBigBlockSize;
import androidx.appcompat.widget.wps.fc.poifs.common.POIFSConstants;
import androidx.appcompat.widget.wps.fc.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class DocumentBlock extends BigBlock {
    private static final byte _default_value = -1;
    private int _bytes_read;
    private byte[] _data;

    private DocumentBlock(POIFSBigBlockSize pOIFSBigBlockSize) {
        super(pOIFSBigBlockSize);
        byte[] bArr = new byte[pOIFSBigBlockSize.getBigBlockSize()];
        this._data = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public DocumentBlock(RawDataBlock rawDataBlock) throws IOException {
        super(rawDataBlock.getBigBlockSize() == 512 ? POIFSConstants.SMALLER_BIG_BLOCK_SIZE_DETAILS : POIFSConstants.LARGER_BIG_BLOCK_SIZE_DETAILS);
        byte[] data = rawDataBlock.getData();
        this._data = data;
        this._bytes_read = data.length;
    }

    public DocumentBlock(InputStream inputStream, POIFSBigBlockSize pOIFSBigBlockSize) {
        this(pOIFSBigBlockSize);
        int fully = IOUtils.readFully(inputStream, this._data);
        this._bytes_read = fully == -1 ? 0 : fully;
    }

    public static DocumentBlock[] convert(POIFSBigBlockSize pOIFSBigBlockSize, byte[] bArr, int i10) {
        int bigBlockSize = ((pOIFSBigBlockSize.getBigBlockSize() + i10) - 1) / pOIFSBigBlockSize.getBigBlockSize();
        DocumentBlock[] documentBlockArr = new DocumentBlock[bigBlockSize];
        int bigBlockSize2 = 0;
        for (int i11 = 0; i11 < bigBlockSize; i11++) {
            DocumentBlock documentBlock = new DocumentBlock(pOIFSBigBlockSize);
            documentBlockArr[i11] = documentBlock;
            if (bigBlockSize2 < bArr.length) {
                int iMin = Math.min(pOIFSBigBlockSize.getBigBlockSize(), bArr.length - bigBlockSize2);
                System.arraycopy(bArr, bigBlockSize2, documentBlockArr[i11]._data, 0, iMin);
                if (iMin != pOIFSBigBlockSize.getBigBlockSize()) {
                    Arrays.fill(documentBlockArr[i11]._data, iMin, pOIFSBigBlockSize.getBigBlockSize(), (byte) -1);
                }
            } else {
                Arrays.fill(documentBlock._data, (byte) -1);
            }
            bigBlockSize2 += pOIFSBigBlockSize.getBigBlockSize();
        }
        return documentBlockArr;
    }

    public static DataInputBlock getDataInputBlock(DocumentBlock[] documentBlockArr, int i10) {
        if (documentBlockArr == null || documentBlockArr.length == 0) {
            return null;
        }
        POIFSBigBlockSize pOIFSBigBlockSize = documentBlockArr[0].bigBlockSize;
        return new DataInputBlock(documentBlockArr[i10 >> pOIFSBigBlockSize.getHeaderValue()]._data, i10 & (pOIFSBigBlockSize.getBigBlockSize() - 1));
    }

    public static byte getFillByte() {
        return (byte) -1;
    }

    public boolean partiallyRead() {
        return this._bytes_read != this.bigBlockSize.getBigBlockSize();
    }

    public int size() {
        return this._bytes_read;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BigBlock, androidx.appcompat.widget.wps.fc.poifs.storage.BlockWritable
    public /* bridge */ /* synthetic */ void writeBlocks(OutputStream outputStream) {
        super.writeBlocks(outputStream);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BigBlock
    public void writeData(OutputStream outputStream) throws IOException {
        doWriteData(outputStream, this._data);
    }
}
