package androidx.appcompat.widget.wps.fc.hslf.model.textproperties;

import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;

/* JADX INFO: loaded from: classes.dex */
public class AlignmentTextProp extends TextProp {
    public static final int CENTER = 1;
    public static final int JUSTIFY = 3;
    public static final int JUSTIFYLOW = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 2;
    public static final int THAIDISTRIBUTED = 5;

    public AlignmentTextProp() {
        super(2, 2048, CellUtil.ALIGNMENT);
    }
}
