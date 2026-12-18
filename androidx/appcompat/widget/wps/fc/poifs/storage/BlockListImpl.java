package androidx.appcompat.widget.wps.fc.poifs.storage;

import a.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
abstract class BlockListImpl implements BlockList {
    private ListManagedBlock[] _blocks = new ListManagedBlock[0];
    private BlockAllocationTableReader _bat = null;

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public int blockCount() {
        return this._blocks.length;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public ListManagedBlock[] fetchBlocks(int i10, int i11) throws IOException {
        BlockAllocationTableReader blockAllocationTableReader = this._bat;
        if (blockAllocationTableReader != null) {
            return blockAllocationTableReader.fetchBlocks(i10, i11, this);
        }
        throw new IOException("Improperly initialized list: no block allocation table provided");
    }

    public ListManagedBlock get(int i10) {
        return this._blocks[i10];
    }

    public int remainingBlocks() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ListManagedBlock[] listManagedBlockArr = this._blocks;
            if (i10 >= listManagedBlockArr.length) {
                return i11;
            }
            if (listManagedBlockArr[i10] != null) {
                i11++;
            }
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public ListManagedBlock remove(int i10) throws IOException {
        try {
            ListManagedBlock[] listManagedBlockArr = this._blocks;
            ListManagedBlock listManagedBlock = listManagedBlockArr[i10];
            if (listManagedBlock != null) {
                listManagedBlockArr[i10] = null;
                return listManagedBlock;
            }
            throw new IOException("block[ " + i10 + " ] already removed - does your POIFS have circular or duplicate block references?");
        } catch (ArrayIndexOutOfBoundsException unused) {
            StringBuilder sbI = a.i("Cannot remove block[ ", i10, " ]; out of range[ 0 - ");
            sbI.append(this._blocks.length - 1);
            sbI.append(" ]");
            throw new IOException(sbI.toString());
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public void setBAT(BlockAllocationTableReader blockAllocationTableReader) throws IOException {
        if (this._bat != null) {
            throw new IOException("Attempt to replace existing BlockAllocationTable");
        }
        this._bat = blockAllocationTableReader;
    }

    public void setBlocks(ListManagedBlock[] listManagedBlockArr) {
        this._blocks = listManagedBlockArr;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public void zap(int i10) {
        if (i10 >= 0) {
            ListManagedBlock[] listManagedBlockArr = this._blocks;
            if (i10 < listManagedBlockArr.length) {
                listManagedBlockArr[i10] = null;
            }
        }
    }
}
