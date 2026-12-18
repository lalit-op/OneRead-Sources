package androidx.appcompat.widget.wps.fc.ss.usermodel;

/* JADX INFO: loaded from: classes.dex */
public enum PageOrder {
    DOWN_THEN_OVER(1),
    OVER_THEN_DOWN(2);

    private static PageOrder[] _table = new PageOrder[3];
    private int order;

    static {
        for (PageOrder pageOrder : values()) {
            _table[pageOrder.getValue()] = pageOrder;
        }
    }

    PageOrder(int i10) {
        this.order = i10;
    }

    public static PageOrder valueOf(int i10) {
        return _table[i10];
    }

    public int getValue() {
        return this.order;
    }
}
