package androidx.appcompat.widget.wps.fc.fs.storage;

import androidx.appcompat.widget.wps.fc.fs.filesystem.BlockSize;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BlockList {
    private BlockAllocationTableReader _bat;
    private RawDataBlock[] _blocks;

    public BlockList(InputStream inputStream, BlockSize blockSize) throws IOException {
        int i10;
        ArrayList arrayList = new ArrayList();
        int bigBlockSize = blockSize.getBigBlockSize();
        do {
            byte[] bArr = new byte[bigBlockSize];
            i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                break;
            } else {
                arrayList.add(new RawDataBlock(bArr));
            }
        } while (i10 == bigBlockSize);
        this._blocks = (RawDataBlock[]) arrayList.toArray(new RawDataBlock[arrayList.size()]);
    }

    public BlockList(RawDataBlock[] rawDataBlockArr) {
        this._blocks = rawDataBlockArr;
    }

    public int blockCount() {
        return this._blocks.length;
    }

    public RawDataBlock[] fetchBlocks(int i10, int i11) throws IOException {
        BlockAllocationTableReader blockAllocationTableReader = this._bat;
        if (blockAllocationTableReader != null) {
            return blockAllocationTableReader.fetchBlocks(i10, i11, this);
        }
        throw new IOException("Improperly initialized list: no block allocation table provided");
    }

    public RawDataBlock get(int i10) {
        return this._blocks[i10];
    }

    public RawDataBlock remove(int i10) {
        if (i10 >= 0) {
            RawDataBlock[] rawDataBlockArr = this._blocks;
            if (i10 < rawDataBlockArr.length) {
                RawDataBlock rawDataBlock = rawDataBlockArr[i10];
                rawDataBlockArr[i10] = null;
                return rawDataBlock;
            }
        }
        return null;
    }

    public void setBAT(BlockAllocationTableReader blockAllocationTableReader) {
        this._bat = blockAllocationTableReader;
    }

    public void zap(int i10) {
        if (i10 >= 0) {
            RawDataBlock[] rawDataBlockArr = this._blocks;
            if (i10 < rawDataBlockArr.length) {
                rawDataBlockArr[i10] = null;
            }
        }
    }
}
