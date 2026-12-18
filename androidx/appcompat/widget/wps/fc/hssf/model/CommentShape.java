package androidx.appcompat.widget.wps.fc.hssf.model;

import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.hssf.record.CommonObjectDataSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NoteRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NoteStructureSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.SubRecord;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFComment;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CommentShape extends TextboxShape {
    private NoteRecord _note;

    public CommentShape(HSSFComment hSSFComment, int i10) {
        super(hSSFComment, i10);
        this._note = createNoteRecord(hSSFComment, i10);
        ObjRecord objRecord = getObjRecord();
        List<SubRecord> subRecords = objRecord.getSubRecords();
        int i11 = 0;
        for (int i12 = 0; i12 < subRecords.size(); i12++) {
            SubRecord subRecord = subRecords.get(i12);
            if (subRecord instanceof CommonObjectDataSubRecord) {
                ((CommonObjectDataSubRecord) subRecord).setAutofill(false);
                i11 = i12;
            }
        }
        objRecord.addSubRecord(i11 + 1, new NoteStructureSubRecord());
    }

    private NoteRecord createNoteRecord(HSSFComment hSSFComment, int i10) {
        NoteRecord noteRecord = new NoteRecord();
        noteRecord.setColumn(hSSFComment.getColumn());
        noteRecord.setRow(hSSFComment.getRow());
        noteRecord.setFlags(hSSFComment.isVisible() ? (short) 2 : (short) 0);
        noteRecord.setShapeId(i10);
        noteRecord.setAuthor(hSSFComment.getAuthor() == null ? "" : hSSFComment.getAuthor());
        return noteRecord;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.model.AbstractShape
    public int addStandardOptions(HSSFShape hSSFShape, EscherOptRecord escherOptRecord) {
        super.addStandardOptions(hSSFShape, escherOptRecord);
        Iterator<EscherProperty> it = escherOptRecord.getEscherProperties().iterator();
        while (it.hasNext()) {
            short id2 = it.next().getId();
            if (id2 != 387 && id2 != 448 && id2 != 959) {
                switch (id2) {
                    case 129:
                    case ShapeTypes.DOUBLE_WAVE /* 130 */:
                    case ShapeTypes.PLUS /* 131 */:
                    case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                        break;
                    default:
                        continue;
                }
            }
            it.remove();
        }
        escherOptRecord.addEscherProperty(new EscherSimpleProperty((short) 959, ((HSSFComment) hSSFShape).isVisible() ? 655360 : 655362));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.SHADOWSTYLE__SHADOWOBSURED, 196611));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty((short) 513, 0));
        escherOptRecord.sortProperties();
        return escherOptRecord.getEscherProperties().size();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.model.AbstractShape
    public int getCmoObjectId(int i10) {
        return i10;
    }

    public NoteRecord getNoteRecord() {
        return this._note;
    }
}
