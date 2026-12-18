package alldocumentreader.office.viewer.filereader.viewer.data;

/* JADX INFO: loaded from: classes.dex */
public enum ViewType {
    CONTINUOUS(0),
    PAGE_BY_PAGE(1);

    private final int value;

    ViewType(int i10) {
        this.value = i10;
    }

    public final int getValue() {
        return this.value;
    }
}
