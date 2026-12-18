package lib.zj.pdfeditor;

/* JADX INFO: loaded from: classes2.dex */
public class PDFAlertInternal {
    public final int buttonGroupType;
    public int buttonPressed;
    public final int iconType;
    public final String message;
    public final String title;

    public PDFAlertInternal(String str, int i10, int i11, String str2, int i12) {
        this.message = str;
        this.iconType = i10;
        this.buttonGroupType = i11;
        this.title = str2;
        this.buttonPressed = i12;
    }

    public PDFAlertInternal(PDFAlert pDFAlert) {
        this.message = pDFAlert.f13999a;
        this.iconType = pDFAlert.f14000b.ordinal();
        this.buttonGroupType = pDFAlert.f14001c.ordinal();
        this.title = pDFAlert.f13999a;
        this.buttonPressed = pDFAlert.f14002e.ordinal();
    }

    public PDFAlert toAlert() {
        return new PDFAlert(this.message, PDFAlert.IconType.values()[this.iconType], PDFAlert.ButtonGroupType.values()[this.buttonGroupType], this.title, PDFAlert.ButtonPressed.values()[this.buttonPressed]);
    }
}
