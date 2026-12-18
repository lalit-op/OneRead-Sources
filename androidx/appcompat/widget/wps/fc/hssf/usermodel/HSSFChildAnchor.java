package androidx.appcompat.widget.wps.fc.hssf.usermodel;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFChildAnchor extends HSSFAnchor {
    public HSSFChildAnchor() {
    }

    public HSSFChildAnchor(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFAnchor
    public boolean isHorizontallyFlipped() {
        return this.dx1 > this.dx2;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFAnchor
    public boolean isVerticallyFlipped() {
        return this.dy1 > this.dy2;
    }

    public void setAnchor(int i10, int i11, int i12, int i13) {
        this.dx1 = i10;
        this.dy1 = i11;
        this.dx2 = i12;
        this.dy2 = i13;
    }
}
