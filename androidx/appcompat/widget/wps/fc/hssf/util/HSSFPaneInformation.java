package androidx.appcompat.widget.wps.fc.hssf.util;

/* JADX INFO: loaded from: classes.dex */
public class HSSFPaneInformation {
    public static final byte PANE_LOWER_LEFT = 2;
    public static final byte PANE_LOWER_RIGHT = 0;
    public static final byte PANE_UPPER_LEFT = 3;
    public static final byte PANE_UPPER_RIGHT = 1;
    private byte activePane;
    private boolean frozen;
    private short leftColumn;
    private short topRow;
    private short x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private short f2523y;

    public HSSFPaneInformation(short s10, short s11, short s12, short s13, byte b10, boolean z10) {
        this.x = s10;
        this.f2523y = s11;
        this.topRow = s12;
        this.leftColumn = s13;
        this.activePane = b10;
        this.frozen = z10;
    }

    public byte getActivePane() {
        return this.activePane;
    }

    public short getHorizontalSplitPosition() {
        return this.f2523y;
    }

    public short getHorizontalSplitTopRow() {
        return this.topRow;
    }

    public short getVerticalSplitLeftColumn() {
        return this.leftColumn;
    }

    public short getVerticalSplitPosition() {
        return this.x;
    }

    public boolean isFreezePane() {
        return this.frozen;
    }
}
