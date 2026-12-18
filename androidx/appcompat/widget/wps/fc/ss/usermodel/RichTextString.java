package androidx.appcompat.widget.wps.fc.ss.usermodel;

/* JADX INFO: loaded from: classes.dex */
public interface RichTextString {
    void applyFont(int i10, int i11, IFont iFont);

    void applyFont(int i10, int i11, short s10);

    void applyFont(IFont iFont);

    void applyFont(short s10);

    void clearFormatting();

    int getIndexOfFormattingRun(int i10);

    String getString();

    int length();

    int numFormattingRuns();
}
