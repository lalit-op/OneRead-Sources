package androidx.appcompat.widget.wps.fc.hslf.record;

import androidx.appcompat.widget.wps.fc.util.ArrayUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class RecordContainer extends Record {
    protected Record[] _children;
    private Boolean changingChildRecordsLock = Boolean.TRUE;

    private void addChildAt(Record record, int i10) {
        synchronized (this.changingChildRecordsLock) {
            appendChild(record);
            moveChildRecords(this._children.length - 1, i10, 1);
        }
    }

    private void appendChild(Record record) {
        synchronized (this.changingChildRecordsLock) {
            Record[] recordArr = this._children;
            Record[] recordArr2 = new Record[recordArr.length + 1];
            System.arraycopy(recordArr, 0, recordArr2, 0, recordArr.length);
            recordArr2[this._children.length] = record;
            this._children = recordArr2;
        }
    }

    private int findChildLocation(Record record) {
        synchronized (this.changingChildRecordsLock) {
            int i10 = 0;
            while (true) {
                Record[] recordArr = this._children;
                if (i10 >= recordArr.length) {
                    return -1;
                }
                if (recordArr[i10].equals(record)) {
                    return i10;
                }
                i10++;
            }
        }
    }

    public static void handleParentAwareRecords(RecordContainer recordContainer) {
        for (Object obj : recordContainer.getChildRecords()) {
            if (obj instanceof ParentAwareRecord) {
                ((ParentAwareRecord) obj).setParentRecord(recordContainer);
            }
            if (obj instanceof RecordContainer) {
                handleParentAwareRecords((RecordContainer) obj);
            }
        }
    }

    private void moveChildRecords(int i10, int i11, int i12) {
        if (i10 == i11 || i12 == 0) {
            return;
        }
        int i13 = i10 + i12;
        Record[] recordArr = this._children;
        if (i13 > recordArr.length) {
            throw new IllegalArgumentException("Asked to move more records than there are!");
        }
        ArrayUtil.arrayMoveWithin(recordArr, i10, i11, i12);
    }

    public void addChildAfter(Record record, Record record2) {
        synchronized (this.changingChildRecordsLock) {
            int iFindChildLocation = findChildLocation(record2);
            if (iFindChildLocation == -1) {
                throw new IllegalArgumentException("Asked to add a new child after another record, but that record wasn't one of our children!");
            }
            addChildAt(record, iFindChildLocation + 1);
        }
    }

    public void addChildBefore(Record record, Record record2) {
        synchronized (this.changingChildRecordsLock) {
            int iFindChildLocation = findChildLocation(record2);
            if (iFindChildLocation == -1) {
                throw new IllegalArgumentException("Asked to add a new child before another record, but that record wasn't one of our children!");
            }
            addChildAt(record, iFindChildLocation);
        }
    }

    public void appendChildRecord(Record record) {
        synchronized (this.changingChildRecordsLock) {
            appendChild(record);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public void dispose() {
        Record[] recordArr = this._children;
        if (recordArr != null) {
            for (Record record : recordArr) {
                if (record != null) {
                    record.dispose();
                }
            }
            this._children = null;
        }
    }

    public Record findFirstOfType(long j10) {
        int i10 = 0;
        while (true) {
            Record[] recordArr = this._children;
            if (i10 >= recordArr.length) {
                return null;
            }
            if (recordArr[i10].getRecordType() == j10) {
                return this._children[i10];
            }
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public Record[] getChildRecords() {
        return this._children;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public boolean isAnAtom() {
        return false;
    }

    public void moveChildBefore(Record record, Record record2) {
        moveChildrenBefore(record, 1, record2);
    }

    public void moveChildrenAfter(Record record, int i10, Record record2) {
        if (i10 < 1) {
            return;
        }
        synchronized (this.changingChildRecordsLock) {
            int iFindChildLocation = findChildLocation(record2);
            if (iFindChildLocation == -1) {
                throw new IllegalArgumentException("Asked to move children before another record, but that record wasn't one of our children!");
            }
            int i11 = iFindChildLocation + 1;
            int iFindChildLocation2 = findChildLocation(record);
            if (iFindChildLocation2 == -1) {
                throw new IllegalArgumentException("Asked to move a record that wasn't a child!");
            }
            moveChildRecords(iFindChildLocation2, i11, i10);
        }
    }

    public void moveChildrenBefore(Record record, int i10, Record record2) {
        if (i10 < 1) {
            return;
        }
        synchronized (this.changingChildRecordsLock) {
            int iFindChildLocation = findChildLocation(record2);
            if (iFindChildLocation == -1) {
                throw new IllegalArgumentException("Asked to move children before another record, but that record wasn't one of our children!");
            }
            int iFindChildLocation2 = findChildLocation(record);
            if (iFindChildLocation2 == -1) {
                throw new IllegalArgumentException("Asked to move a record that wasn't a child!");
            }
            moveChildRecords(iFindChildLocation2, iFindChildLocation, i10);
        }
    }

    public Record removeChild(Record record) {
        ArrayList arrayList = new ArrayList();
        Record record2 = null;
        for (Record record3 : this._children) {
            if (record3 != record) {
                arrayList.add(record3);
            } else {
                record2 = record3;
            }
        }
        this._children = (Record[]) arrayList.toArray(new Record[arrayList.size()]);
        return record2;
    }

    public void setChildRecord(Record[] recordArr) {
        this._children = recordArr;
    }
}
