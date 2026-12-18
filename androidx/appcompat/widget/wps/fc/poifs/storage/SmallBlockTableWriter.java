package androidx.appcompat.widget.wps.fc.poifs.storage;

import androidx.appcompat.widget.wps.fc.poifs.common.POIFSBigBlockSize;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.BATManaged;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSDocument;
import androidx.appcompat.widget.wps.fc.poifs.property.RootProperty;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SmallBlockTableWriter implements BlockWritable, BATManaged {
    private int _big_block_count;
    private RootProperty _root;
    private BlockAllocationTableWriter _sbat;
    private List _small_blocks = new ArrayList();

    public SmallBlockTableWriter(POIFSBigBlockSize pOIFSBigBlockSize, List list, RootProperty rootProperty) {
        this._sbat = new BlockAllocationTableWriter(pOIFSBigBlockSize);
        this._root = rootProperty;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            POIFSDocument pOIFSDocument = (POIFSDocument) it.next();
            BlockWritable[] smallBlocks = pOIFSDocument.getSmallBlocks();
            if (smallBlocks.length != 0) {
                pOIFSDocument.setStartBlock(this._sbat.allocateSpace(smallBlocks.length));
                for (BlockWritable blockWritable : smallBlocks) {
                    this._small_blocks.add(blockWritable);
                }
            } else {
                pOIFSDocument.setStartBlock(-2);
            }
        }
        this._sbat.simpleCreateBlocks();
        this._root.setSize(this._small_blocks.size());
        this._big_block_count = SmallDocumentBlock.fill(pOIFSBigBlockSize, this._small_blocks);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.filesystem.BATManaged
    public int countBlocks() {
        return this._big_block_count;
    }

    public BlockAllocationTableWriter getSBAT() {
        return this._sbat;
    }

    public int getSBATBlockCount() {
        return (this._big_block_count + 15) / 16;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.filesystem.BATManaged
    public void setStartBlock(int i10) {
        this._root.setStartBlock(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockWritable
    public void writeBlocks(OutputStream outputStream) {
        Iterator it = this._small_blocks.iterator();
        while (it.hasNext()) {
            ((BlockWritable) it.next()).writeBlocks(outputStream);
        }
    }
}
