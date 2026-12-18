package androidx.appcompat.widget.wps.fc.hslf.model.textproperties;

/* JADX INFO: loaded from: classes.dex */
public class AutoNumberTextProp {
    private int numberingType;
    private int start;

    public AutoNumberTextProp() {
        this.numberingType = -1;
        this.start = 0;
    }

    public AutoNumberTextProp(int i10, int i11) {
        this.numberingType = i10;
        this.start = i11;
    }

    public void dispose() {
    }

    public int getNumberingType() {
        return this.numberingType;
    }

    public int getStart() {
        return this.start;
    }

    public void setNumberingType(int i10) {
        this.numberingType = i10;
    }

    public void setStart(int i10) {
        this.start = i10;
    }
}
