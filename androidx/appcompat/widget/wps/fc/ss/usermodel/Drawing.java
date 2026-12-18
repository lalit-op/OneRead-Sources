package androidx.appcompat.widget.wps.fc.ss.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.usermodel.IClientAnchor;

/* JADX INFO: loaded from: classes.dex */
public interface Drawing {
    IClientAnchor createAnchor(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    Comment createCellComment(IClientAnchor iClientAnchor);

    Chart createChart(IClientAnchor iClientAnchor);

    Picture createPicture(IClientAnchor iClientAnchor, int i10);
}
