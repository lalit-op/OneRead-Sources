package androidx.appcompat.widget.wps.fc.hslf;

import androidx.appcompat.widget.wps.fc.hslf.exceptions.CorruptPowerPointFileException;
import androidx.appcompat.widget.wps.fc.hslf.record.CurrentUserAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.DocumentEncryptionAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.PersistPtrHolder;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.UserEditAtom;

/* JADX INFO: loaded from: classes.dex */
public final class EncryptedSlideShow {
    public static boolean checkIfEncrypted(HSLFSlideShow hSLFSlideShow) {
        return false;
    }

    public static DocumentEncryptionAtom fetchDocumentEncryptionAtom(HSLFSlideShow hSLFSlideShow) {
        CurrentUserAtom currentUserAtom = hSLFSlideShow.getCurrentUserAtom();
        if (currentUserAtom.getCurrentEditOffset() != 0) {
            if (currentUserAtom.getCurrentEditOffset() > hSLFSlideShow.getUnderlyingBytes().length) {
                throw new CorruptPowerPointFileException("The CurrentUserAtom claims that the offset of last edit details are past the end of the file");
            }
            try {
                Record recordBuildRecordAtOffset = Record.buildRecordAtOffset(hSLFSlideShow.getUnderlyingBytes(), (int) currentUserAtom.getCurrentEditOffset());
                if (recordBuildRecordAtOffset == null || !(recordBuildRecordAtOffset instanceof UserEditAtom)) {
                    return null;
                }
                Record recordBuildRecordAtOffset2 = Record.buildRecordAtOffset(hSLFSlideShow.getUnderlyingBytes(), ((UserEditAtom) recordBuildRecordAtOffset).getPersistPointersOffset());
                if (!(recordBuildRecordAtOffset2 instanceof PersistPtrHolder)) {
                    return null;
                }
                PersistPtrHolder persistPtrHolder = (PersistPtrHolder) recordBuildRecordAtOffset2;
                int i10 = -1;
                for (int i11 : persistPtrHolder.getKnownSlideIDs()) {
                    if (i11 > i10) {
                        i10 = i11;
                    }
                }
                if (i10 == -1) {
                    return null;
                }
                Record recordBuildRecordAtOffset3 = Record.buildRecordAtOffset(hSLFSlideShow.getUnderlyingBytes(), persistPtrHolder.getSlideLocationsLookup().get(Integer.valueOf(i10)).intValue());
                if (recordBuildRecordAtOffset3 instanceof DocumentEncryptionAtom) {
                    return (DocumentEncryptionAtom) recordBuildRecordAtOffset3;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                return null;
            }
        }
        return null;
    }
}
