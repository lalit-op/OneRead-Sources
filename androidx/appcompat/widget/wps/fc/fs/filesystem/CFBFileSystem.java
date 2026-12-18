package androidx.appcompat.widget.wps.fc.fs.filesystem;

import androidx.appcompat.widget.wps.fc.fs.storage.BlockAllocationTableReader;
import androidx.appcompat.widget.wps.fc.fs.storage.BlockList;
import androidx.appcompat.widget.wps.fc.fs.storage.HeaderBlock;
import androidx.appcompat.widget.wps.fc.fs.storage.RawDataBlock;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class CFBFileSystem {
    private BlockSize bigBlockSize;
    private HeaderBlock headerBlock;
    private boolean isGetThumbnail;
    private Property root;

    public CFBFileSystem(InputStream inputStream) {
        this(inputStream, false);
    }

    public CFBFileSystem(InputStream inputStream, boolean z10) throws IOException {
        this.bigBlockSize = CFBConstants.SMALLER_BIG_BLOCK_SIZE_DETAILS;
        this.isGetThumbnail = z10;
        try {
            HeaderBlock headerBlock = new HeaderBlock(inputStream);
            this.headerBlock = headerBlock;
            BlockSize bigBlockSize = headerBlock.getBigBlockSize();
            this.bigBlockSize = bigBlockSize;
            BlockList blockList = new BlockList(inputStream, bigBlockSize);
            inputStream.close();
            new BlockAllocationTableReader(this.headerBlock.getBigBlockSize(), this.headerBlock.getBATCount(), this.headerBlock.getBATArray(), this.headerBlock.getXBATCount(), this.headerBlock.getXBATIndex(), blockList);
            ArrayList arrayList = new ArrayList();
            readProperties(blockList.fetchBlocks(this.headerBlock.getPropertyStart(), -1), blockList, arrayList);
            createPropertyTree(this.root, arrayList);
            readPrepertiesRawData(readSmallRawDataBlock(blockList), blockList, this.root);
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    private void createPropertyTree(Property property, List<Property> list) {
        int childPropertyIndex = property.getChildPropertyIndex();
        if (childPropertyIndex < 0) {
            return;
        }
        Stack stack = new Stack();
        while (true) {
            stack.push(list.get(childPropertyIndex));
            while (!stack.isEmpty()) {
                Property property2 = (Property) stack.pop();
                property.addChildProperty(property2);
                if (property2.isDirectory()) {
                    createPropertyTree(property2, list);
                }
                int previousPropertyIndex = property2.getPreviousPropertyIndex();
                if (previousPropertyIndex >= 0) {
                    stack.push(list.get(previousPropertyIndex));
                }
                childPropertyIndex = property2.getNextPropertyIndex();
                if (childPropertyIndex >= 0) {
                }
            }
            return;
        }
    }

    private void getPropertyRawData(Property property, BlockList blockList, BlockList blockList2) {
        String name = property.getName();
        int startBlock = property.getStartBlock();
        RawDataBlock[] rawDataBlockArrFetchBlocks = property.shouldUseSmallBlocks() ? blockList.fetchBlocks(startBlock, this.headerBlock.getPropertyStart()) : blockList2.fetchBlocks(startBlock, this.headerBlock.getPropertyStart());
        if (rawDataBlockArrFetchBlocks == null || rawDataBlockArrFetchBlocks.length == 0) {
            return;
        }
        if (name.equals("Pictures") || name.endsWith("WorkBook") || name.equals("PowerPoint Document") || name.endsWith("Ole") || name.endsWith("ObjInfo") || name.endsWith("ComObj") || name.endsWith("EPRINT")) {
            property.setBlocks(rawDataBlockArrFetchBlocks);
            return;
        }
        int length = rawDataBlockArrFetchBlocks[0].getData().length;
        byte[] bArr = new byte[rawDataBlockArrFetchBlocks.length * length];
        int i10 = 0;
        for (RawDataBlock rawDataBlock : rawDataBlockArrFetchBlocks) {
            if (rawDataBlock != null) {
                System.arraycopy(rawDataBlock.getData(), 0, bArr, i10, length);
                i10 += length;
            }
        }
        property.setDocumentRawData(bArr);
    }

    private void readPrepertiesRawData(BlockList blockList, BlockList blockList2, Property property) {
        for (Property property2 : property.properties.values()) {
            if (property2.isDocument()) {
                getPropertyRawData(property2, blockList, blockList2);
            } else if (property2.isDirectory()) {
                readPrepertiesRawData(blockList, blockList2, property2);
            }
        }
    }

    private void readProperties(RawDataBlock[] rawDataBlockArr, BlockList blockList, List<Property> list) {
        Property property;
        for (RawDataBlock rawDataBlock : rawDataBlockArr) {
            byte[] data = rawDataBlock.getData();
            int length = data.length / 128;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                byte b10 = data[i10 + 66];
                if (b10 == 1 || b10 == 2) {
                    property = new Property(list.size(), data, i10);
                } else {
                    if (b10 == 5) {
                        property = new Property(list.size(), data, i10);
                        this.root = property;
                    }
                    i10 += 128;
                }
                list.add(property);
                i10 += 128;
            }
        }
    }

    private BlockList readSmallRawDataBlock(BlockList blockList) throws IOException {
        RawDataBlock[] rawDataBlockArrFetchBlocks = blockList.fetchBlocks(this.root.getStartBlock(), -1);
        int bigBlockSize = this.headerBlock.getBigBlockSize().getBigBlockSize() / 64;
        ArrayList arrayList = new ArrayList();
        for (RawDataBlock rawDataBlock : rawDataBlockArrFetchBlocks) {
            byte[] data = rawDataBlock.getData();
            for (int i10 = 0; i10 < bigBlockSize; i10++) {
                byte[] bArr = new byte[64];
                System.arraycopy(data, i10 * 64, bArr, 0, 64);
                arrayList.add(new RawDataBlock(bArr));
            }
        }
        BlockList blockList2 = new BlockList((RawDataBlock[]) arrayList.toArray(new RawDataBlock[arrayList.size()]));
        new BlockAllocationTableReader(this.bigBlockSize, blockList.fetchBlocks(this.headerBlock.getSBATStart(), -1), blockList2);
        return blockList2;
    }

    public void dispose() {
        HeaderBlock headerBlock = this.headerBlock;
        if (headerBlock != null) {
            headerBlock.dispose();
            this.headerBlock = null;
        }
        Property property = this.root;
        if (property != null) {
            property.dispose();
        }
    }

    public Property getProperty(String str) {
        return this.root.getChlidProperty(str);
    }

    public byte[] getPropertyRawData(String str) {
        Property property = getProperty(str);
        if (property != null) {
            return property.getDocumentRawData();
        }
        return null;
    }
}
