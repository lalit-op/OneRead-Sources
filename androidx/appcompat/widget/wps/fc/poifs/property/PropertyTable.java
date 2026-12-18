package androidx.appcompat.widget.wps.fc.poifs.property;

import androidx.appcompat.widget.wps.fc.poifs.common.POIFSBigBlockSize;
import androidx.appcompat.widget.wps.fc.poifs.storage.BlockWritable;
import androidx.appcompat.widget.wps.fc.poifs.storage.HeaderBlock;
import androidx.appcompat.widget.wps.fc.poifs.storage.PropertyBlock;
import androidx.appcompat.widget.wps.fc.poifs.storage.RawDataBlockList;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PropertyTable extends PropertyTableBase implements BlockWritable {
    private POIFSBigBlockSize _bigBigBlockSize;
    private BlockWritable[] _blocks;

    public PropertyTable(HeaderBlock headerBlock) {
        super(headerBlock);
        this._bigBigBlockSize = headerBlock.getBigBlockSize();
        this._blocks = null;
    }

    public PropertyTable(HeaderBlock headerBlock, RawDataBlockList rawDataBlockList) {
        super(headerBlock, PropertyFactory.convertToProperties(rawDataBlockList.fetchBlocks(headerBlock.getPropertyStart(), -1)));
        this._bigBigBlockSize = headerBlock.getBigBlockSize();
        this._blocks = null;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.filesystem.BATManaged
    public int countBlocks() {
        BlockWritable[] blockWritableArr = this._blocks;
        if (blockWritableArr == null) {
            return 0;
        }
        return blockWritableArr.length;
    }

    public void preWrite() {
        List<Property> list = this._properties;
        Property[] propertyArr = (Property[]) list.toArray(new Property[list.size()]);
        for (int i10 = 0; i10 < propertyArr.length; i10++) {
            propertyArr[i10].setIndex(i10);
        }
        this._blocks = PropertyBlock.createPropertyBlockArray(this._bigBigBlockSize, this._properties);
        for (Property property : propertyArr) {
            property.preWrite();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.BlockWritable
    public void writeBlocks(OutputStream outputStream) {
        if (this._blocks == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            BlockWritable[] blockWritableArr = this._blocks;
            if (i10 >= blockWritableArr.length) {
                return;
            }
            blockWritableArr[i10].writeBlocks(outputStream);
            i10++;
        }
    }
}
