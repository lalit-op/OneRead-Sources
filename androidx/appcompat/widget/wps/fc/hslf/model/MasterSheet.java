package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.TextProp;
import androidx.appcompat.widget.wps.fc.hslf.record.SheetContainer;

/* JADX INFO: loaded from: classes.dex */
public abstract class MasterSheet extends Sheet {
    public MasterSheet(SheetContainer sheetContainer, int i10) {
        super(sheetContainer, i10);
    }

    public static boolean isPlaceholder(Shape shape) {
        return (shape instanceof TextShape) && ((TextShape) shape).getPlaceholderAtom() != null;
    }

    public abstract TextProp getStyleAttribute(int i10, int i11, String str, boolean z10);
}
