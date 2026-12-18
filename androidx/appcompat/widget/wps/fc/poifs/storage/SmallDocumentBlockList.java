package androidx.appcompat.widget.wps.fc.poifs.storage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SmallDocumentBlockList extends BlockListImpl {
    public SmallDocumentBlockList(List list) {
        setBlocks((SmallDocumentBlock[]) list.toArray(new SmallDocumentBlock[list.size()]));
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockListImpl, androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public /* bridge */ /* synthetic */ int blockCount() {
        return super.blockCount();
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockListImpl, androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public /* bridge */ /* synthetic */ ListManagedBlock[] fetchBlocks(int i10, int i11) {
        return super.fetchBlocks(i10, i11);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockListImpl, androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public /* bridge */ /* synthetic */ ListManagedBlock remove(int i10) {
        return super.remove(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockListImpl, androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public /* bridge */ /* synthetic */ void setBAT(BlockAllocationTableReader blockAllocationTableReader) throws IOException {
        super.setBAT(blockAllocationTableReader);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockListImpl, androidx.appcompat.widget.wps.fc.poifs.storage.BlockList
    public /* bridge */ /* synthetic */ void zap(int i10) {
        super.zap(i10);
    }
}
