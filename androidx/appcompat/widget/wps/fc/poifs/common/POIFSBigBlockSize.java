package androidx.appcompat.widget.wps.fc.poifs.common;

/* JADX INFO: loaded from: classes.dex */
public final class POIFSBigBlockSize {
    private int bigBlockSize;
    private short headerValue;

    public POIFSBigBlockSize(int i10, short s10) {
        this.bigBlockSize = i10;
        this.headerValue = s10;
    }

    public int getBATEntriesPerBlock() {
        return this.bigBlockSize / 4;
    }

    public int getBigBlockSize() {
        return this.bigBlockSize;
    }

    public short getHeaderValue() {
        return this.headerValue;
    }

    public int getNextXBATChainOffset() {
        return getXBATEntriesPerBlock() * 4;
    }

    public int getPropertiesPerBlock() {
        return this.bigBlockSize / 128;
    }

    public int getXBATEntriesPerBlock() {
        return getBATEntriesPerBlock() - 1;
    }
}
