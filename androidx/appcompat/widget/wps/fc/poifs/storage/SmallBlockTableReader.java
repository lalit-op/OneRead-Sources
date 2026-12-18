package androidx.appcompat.widget.wps.fc.poifs.storage;

import androidx.appcompat.widget.wps.fc.poifs.common.POIFSBigBlockSize;
import androidx.appcompat.widget.wps.fc.poifs.property.RootProperty;

/* JADX INFO: loaded from: classes.dex */
public final class SmallBlockTableReader {
    public static BlockList getSmallDocumentBlocks(POIFSBigBlockSize pOIFSBigBlockSize, RawDataBlockList rawDataBlockList, RootProperty rootProperty, int i10) {
        SmallDocumentBlockList smallDocumentBlockList = new SmallDocumentBlockList(SmallDocumentBlock.extract(pOIFSBigBlockSize, rawDataBlockList.fetchBlocks(rootProperty.getStartBlock(), -1)));
        new BlockAllocationTableReader(pOIFSBigBlockSize, rawDataBlockList.fetchBlocks(i10, -1), smallDocumentBlockList);
        return smallDocumentBlockList;
    }
}
