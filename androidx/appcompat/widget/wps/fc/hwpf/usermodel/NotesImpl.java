package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.hwpf.model.NotesTables;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NotesImpl implements Notes {
    private Map<Integer, Integer> anchorToIndexMap = null;
    private final NotesTables notesTables;

    public NotesImpl(NotesTables notesTables) {
        this.notesTables = notesTables;
    }

    private void updateAnchorToIndexMap() {
        if (this.anchorToIndexMap != null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < this.notesTables.getDescriptorsCount(); i10++) {
            map.put(Integer.valueOf(this.notesTables.getDescriptor(i10).getStart()), Integer.valueOf(i10));
        }
        this.anchorToIndexMap = map;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Notes
    public int getNoteAnchorPosition(int i10) {
        return this.notesTables.getDescriptor(i10).getStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Notes
    public int getNoteIndexByAnchorPosition(int i10) {
        updateAnchorToIndexMap();
        Integer num = this.anchorToIndexMap.get(Integer.valueOf(i10));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Notes
    public int getNoteTextEndOffset(int i10) {
        return this.notesTables.getTextPosition(i10).getEnd();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Notes
    public int getNoteTextStartOffset(int i10) {
        return this.notesTables.getTextPosition(i10).getStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Notes
    public int getNotesCount() {
        return this.notesTables.getDescriptorsCount();
    }
}
