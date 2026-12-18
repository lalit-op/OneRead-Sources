package androidx.appcompat.widget.wps.fc.hslf.record;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public interface PositionDependentRecord {
    void dispose();

    int getLastOnDiskOffset();

    void setLastOnDiskOffset(int i10);

    void updateOtherRecordReferences(Hashtable<Integer, Integer> hashtable);
}
