package androidx.appcompat.widget.wps.fc.ddf;

import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class EscherContainerRecord extends EscherRecord {
    public static final short BSTORE_CONTAINER = -4095;
    public static final short DGG_CONTAINER = -4096;
    public static final short DG_CONTAINER = -4094;
    public static final short SOLVER_CONTAINER = -4091;
    public static final short SPGR_CONTAINER = -4093;
    public static final short SP_CONTAINER = -4092;
    private final List<EscherRecord> _childRecords = new ArrayList();

    public static final class ReadOnlyIterator implements Iterator<EscherRecord> {
        private int _index = 0;
        private final List<EscherRecord> _list;

        public ReadOnlyIterator(List<EscherRecord> list) {
            this._list = list;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this._index < this._list.size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public EscherRecord next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List<EscherRecord> list = this._list;
            int i10 = this._index;
            this._index = i10 + 1;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public void addChildBefore(EscherRecord escherRecord, int i10) {
        int i11 = 0;
        while (i11 < this._childRecords.size()) {
            if (this._childRecords.get(i11).getRecordId() == i10) {
                this._childRecords.add(i11, escherRecord);
                i11++;
            }
            i11++;
        }
    }

    public void addChildRecord(EscherRecord escherRecord) {
        this._childRecords.add(escherRecord);
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public void display(PrintWriter printWriter, int i10) {
        super.display(printWriter, i10);
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            it.next().display(printWriter, i10 + 1);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public void dispose() {
        if (this._childRecords != null) {
            for (int i10 = 0; i10 < this._childRecords.size(); i10++) {
                this._childRecords.get(i10).dispose();
            }
            this._childRecords.clear();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        int i11 = 8;
        int i12 = i10 + 8;
        while (header > 0 && i12 < bArr.length) {
            EscherRecord escherRecordCreateRecord = escherRecordFactory.createRecord(bArr, i12);
            int iFillFields = escherRecordCreateRecord.fillFields(bArr, i12, escherRecordFactory);
            i11 += iFillFields;
            i12 += iFillFields;
            header -= iFillFields;
            addChildRecord(escherRecordCreateRecord);
        }
        return i11;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public EscherRecord getChild(int i10) {
        return this._childRecords.get(i10);
    }

    public <T extends EscherRecord> T getChildById(short s10) {
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.getRecordId() == s10) {
                return t;
            }
        }
        return null;
    }

    public List<EscherContainerRecord> getChildContainers() {
        ArrayList arrayList = new ArrayList();
        for (EscherRecord escherRecord : this._childRecords) {
            if (escherRecord instanceof EscherContainerRecord) {
                arrayList.add((EscherContainerRecord) escherRecord);
            }
        }
        return arrayList;
    }

    public Iterator<EscherRecord> getChildIterator() {
        return new ReadOnlyIterator(this._childRecords);
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public List<EscherRecord> getChildRecords() {
        return new ArrayList(this._childRecords);
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public String getRecordName() {
        switch (getRecordId()) {
            case -4096:
                return "DggContainer";
            case -4095:
                return "BStoreContainer";
            case -4094:
                return "DgContainer";
            case -4093:
                return "SpgrContainer";
            case -4092:
                return "SpContainer";
            case -4091:
                return "SolverContainer";
            default:
                return "Container 0x" + HexDump.toHex(getRecordId());
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int getRecordSize() {
        Iterator<EscherRecord> it = this._childRecords.iterator();
        int recordSize = 0;
        while (it.hasNext()) {
            recordSize += it.next().getRecordSize();
        }
        return recordSize + 8;
    }

    public void getRecordsById(short s10, List<EscherRecord> list) {
        for (EscherRecord escherRecord : this._childRecords) {
            if (escherRecord instanceof EscherContainerRecord) {
                ((EscherContainerRecord) escherRecord).getRecordsById(s10, list);
            } else if (escherRecord.getRecordId() == s10) {
                list.add(escherRecord);
            }
        }
    }

    public boolean hasChildOfType(short s10) {
        Iterator<EscherRecord> it = this._childRecords.iterator();
        while (it.hasNext()) {
            if (it.next().getRecordId() == s10) {
                return true;
            }
        }
        return false;
    }

    public boolean removeChildRecord(EscherRecord escherRecord) {
        return this._childRecords.remove(escherRecord);
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        Iterator<EscherRecord> it = this._childRecords.iterator();
        int recordSize = 0;
        while (it.hasNext()) {
            recordSize += it.next().getRecordSize();
        }
        LittleEndian.putInt(bArr, i10 + 4, recordSize);
        int iSerialize = i10 + 8;
        Iterator<EscherRecord> it2 = this._childRecords.iterator();
        while (it2.hasNext()) {
            iSerialize += it2.next().serialize(iSerialize, bArr, escherSerializationListener);
        }
        int i11 = iSerialize - i10;
        escherSerializationListener.afterRecordSerialize(iSerialize, getRecordId(), i11, this);
        return i11;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public void setChildRecords(List<EscherRecord> list) {
        List<EscherRecord> list2 = this._childRecords;
        if (list == list2) {
            throw new IllegalStateException("Child records private data member has escaped");
        }
        list2.clear();
        this._childRecords.addAll(list);
    }

    public String toString() {
        String property = System.getProperty("line.separator");
        StringBuffer stringBuffer = new StringBuffer();
        if (this._childRecords.size() > 0) {
            stringBuffer.append("  children: " + property);
            int i10 = 0;
            for (EscherRecord escherRecord : this._childRecords) {
                stringBuffer.append("   Child " + i10 + ":" + property);
                String strReplaceAll = String.valueOf(escherRecord).replaceAll("\n", "\n    ");
                stringBuffer.append("    ");
                stringBuffer.append(strReplaceAll);
                stringBuffer.append(property);
                i10++;
            }
        }
        return EscherContainerRecord.class.getName() + " (" + getRecordName() + "):" + property + "  isContainer: " + isContainerRecord() + property + "  options: 0x" + HexDump.toHex(getOptions()) + property + "  recordId: 0x" + HexDump.toHex(getRecordId()) + property + "  numchildren: " + this._childRecords.size() + property + stringBuffer.toString();
    }
}
