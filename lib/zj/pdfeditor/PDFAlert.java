package lib.zj.pdfeditor;

/* JADX INFO: loaded from: classes2.dex */
public final class PDFAlert {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IconType f14000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ButtonGroupType f14001c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ButtonPressed f14002e;

    public enum ButtonGroupType {
        Ok,
        OkCancel,
        YesNo,
        YesNoCancel
    }

    public enum ButtonPressed {
        None,
        Ok,
        Cancel,
        No,
        Yes
    }

    public enum IconType {
        Error,
        Warning,
        Question,
        Status
    }

    public PDFAlert(String str, IconType iconType, ButtonGroupType buttonGroupType, String str2, ButtonPressed buttonPressed) {
        this.f13999a = str;
        this.f14000b = iconType;
        this.f14001c = buttonGroupType;
        this.d = str2;
        this.f14002e = buttonPressed;
    }
}
