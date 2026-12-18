package androidx.appcompat.widget.wps.fc.hslf;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.fs.filesystem.CFBFileSystem;
import androidx.appcompat.widget.wps.fc.fs.filesystem.Property;
import androidx.appcompat.widget.wps.fc.hslf.blip.Metafile;
import androidx.appcompat.widget.wps.fc.hslf.exceptions.CorruptPowerPointFileException;
import androidx.appcompat.widget.wps.fc.hslf.exceptions.EncryptedPowerPointFileException;
import androidx.appcompat.widget.wps.fc.hslf.record.CurrentUserAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.ExOleObjStg;
import androidx.appcompat.widget.wps.fc.hslf.record.PersistPtrHolder;
import androidx.appcompat.widget.wps.fc.hslf.record.PersistRecord;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import androidx.appcompat.widget.wps.fc.hslf.record.UserEditAtom;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.ObjectData;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData;
import androidx.appcompat.widget.wps.system.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HSLFSlideShow {
    protected static final int CHECKSUM_SIZE = 16;
    private Property _docProp;
    private byte[] _docstream;
    private ObjectData[] _objects;
    private List<PictureData> _pictures;
    private Record[] _records;
    private CFBFileSystem cfbFS;
    private g control;
    private CurrentUserAtom currentUser;
    private int index = 0;

    public HSLFSlideShow(g gVar, String str) {
        this.control = gVar;
        this.cfbFS = new CFBFileSystem(new FileInputStream(str));
        readCurrentUserStream();
        readPowerPointStream();
        if (this.cfbFS.getPropertyRawData("EncryptedSummary") != null) {
            throw new EncryptedPowerPointFileException("Cannot process encrypted office files!");
        }
        buildRecords();
        readOtherStreams();
    }

    private void buildRecords() {
        this._records = read((int) this.currentUser.getCurrentEditOffset());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Record[] read(int i10) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        while (i10 != 0) {
            UserEditAtom userEditAtom = (UserEditAtom) Record.buildRecordAtOffset(this._docProp.getRecordData(i10), 0, i10);
            arrayList.add(Integer.valueOf(i10));
            int persistPointersOffset = userEditAtom.getPersistPointersOffset();
            PersistPtrHolder persistPtrHolder = (PersistPtrHolder) Record.buildRecordAtOffset(this._docProp.getRecordData(persistPointersOffset), 0, persistPointersOffset);
            arrayList.add(Integer.valueOf(persistPointersOffset));
            Hashtable<Integer, Integer> slideLocationsLookup = persistPtrHolder.getSlideLocationsLookup();
            for (Integer num : slideLocationsLookup.keySet()) {
                Integer num2 = slideLocationsLookup.get(num);
                arrayList.add(num2);
                map.put(num2, num);
            }
            i10 = userEditAtom.getLastUserEditAtomOffset();
        }
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[arrayList.size()]);
        Arrays.sort(numArr);
        Record[] recordArr = new Record[arrayList.size()];
        for (int i11 = 0; i11 < numArr.length; i11++) {
            Integer num3 = numArr[i11];
            Object objBuildRecordAtOffset = Record.buildRecordAtOffset(this._docProp.getRecordData(num3.intValue()), 0, num3.intValue());
            recordArr[i11] = objBuildRecordAtOffset;
            if (objBuildRecordAtOffset instanceof PersistRecord) {
                ((PersistRecord) objBuildRecordAtOffset).setPersistId(((Integer) map.get(num3)).intValue());
            }
        }
        return recordArr;
    }

    private void readCurrentUserStream() {
        try {
            this.currentUser = new CurrentUserAtom(this.cfbFS);
        } catch (IOException unused) {
            this.currentUser = new CurrentUserAtom();
        }
    }

    private void readOtherStreams() {
    }

    private void readPictures() {
        Property property;
        int i10;
        if (this.control == null || (property = this.cfbFS.getProperty("Pictures")) == null) {
            return;
        }
        this._pictures = new ArrayList();
        long propertyRawDataSize = property.getPropertyRawDataSize();
        int i11 = 0;
        while (i11 <= propertyRawDataSize - 8) {
            property.getUShort(i11);
            int i12 = i11 + 2;
            int uShort = property.getUShort(i12);
            int i13 = i12 + 2;
            int i14 = property.getInt(i13);
            int i15 = i13 + 4;
            if (i14 < 0) {
                return;
            }
            if (uShort == 0) {
                i10 = i15;
            } else {
                try {
                    PictureData pictureDataCreate = PictureData.create(uShort - RecordTypes.EscherBlip_START);
                    pictureDataCreate.setOffset(i11);
                    pictureDataCreate.setRawData(new byte[i14]);
                    boolean z10 = true;
                    if (pictureDataCreate.getType() == 5 || pictureDataCreate.getType() == 6 || pictureDataCreate.getType() == 7 || pictureDataCreate.getType() == 3 || pictureDataCreate.getType() == 2) {
                        this.index++;
                        StringBuilder sb2 = new StringBuilder();
                        i10 = i15;
                        sb2.append(String.valueOf(System.currentTimeMillis() + ((long) this.index)));
                        sb2.append(".tmp");
                        File file = new File(this.control.c().g().f16401a + File.separator + sb2.toString());
                        try {
                            file.createNewFile();
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            if (pictureDataCreate.getType() == 3 || pictureDataCreate.getType() == 2) {
                                pictureDataCreate.setRawData(property.getRecordData(pictureDataCreate.getOffset()));
                                ((Metafile) pictureDataCreate).writeByte_WMFAndEMF(fileOutputStream);
                            } else if (pictureDataCreate.getType() == 6) {
                                int i16 = i10 + 17;
                                if (property.getLong(i16) == 727905341920923785L) {
                                    property.writeByte(fileOutputStream, i16, i14 - 17);
                                } else {
                                    int i17 = i10 + 33;
                                    if (property.getLong(i17) == 727905341920923785L) {
                                        property.writeByte(fileOutputStream, i17, i14 - 33);
                                    }
                                }
                            } else {
                                property.writeByte(fileOutputStream, i10 + 17, i14 - 17);
                            }
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            this.control.c().c().a(false, e4);
                        }
                        pictureDataCreate.setTempFilePath(file.getAbsolutePath());
                    } else {
                        i10 = i15;
                    }
                    try {
                        if (this._pictures != null) {
                            for (int i18 = 0; i18 < this._pictures.size(); i18++) {
                                if (this._pictures.get(i18).getTempFilePath().equals(pictureDataCreate.getTempFilePath())) {
                                    z10 = false;
                                    break;
                                }
                            }
                        }
                        if (z10) {
                            this._pictures.add(pictureDataCreate);
                        }
                    } catch (IllegalArgumentException e10) {
                        e = e10;
                        this.control.c().c().a(false, e);
                    }
                } catch (IllegalArgumentException e11) {
                    e = e11;
                    i10 = i15;
                }
            }
            i11 = i10 + i14;
        }
    }

    private void readPowerPointStream() {
        this._docstream = this.cfbFS.getPropertyRawData("PowerPoint Document");
        this._docProp = this.cfbFS.getProperty("PowerPoint Document");
    }

    public int addPicture(PictureData pictureData) {
        int offset;
        if (this._pictures == null) {
            try {
                readPictures();
            } catch (IOException e4) {
                throw new CorruptPowerPointFileException(e4.getMessage());
            }
        }
        if (this._pictures.size() > 0) {
            List<PictureData> list = this._pictures;
            PictureData pictureData2 = list.get(list.size() - 1);
            offset = pictureData2.getOffset() + pictureData2.getRawData().length + 8;
        } else {
            offset = 0;
        }
        pictureData.setOffset(offset);
        this._pictures.add(pictureData);
        return offset;
    }

    public synchronized int appendRootLevelRecord(Record record) {
        int i10;
        Record[] recordArr = this._records;
        Record[] recordArr2 = new Record[recordArr.length + 1];
        i10 = -1;
        boolean z10 = false;
        for (int length = recordArr.length - 1; length >= 0; length--) {
            if (z10) {
                recordArr2[length] = this._records[length];
            } else {
                Record[] recordArr3 = this._records;
                recordArr2[length + 1] = recordArr3[length];
                if (recordArr3[length] instanceof PersistPtrHolder) {
                    recordArr2[length] = record;
                    i10 = length;
                    z10 = true;
                }
            }
        }
        this._records = recordArr2;
        return i10;
    }

    public void dispose() {
        CurrentUserAtom currentUserAtom = this.currentUser;
        if (currentUserAtom != null) {
            currentUserAtom.dispose();
            this.currentUser = null;
        }
        Record[] recordArr = this._records;
        if (recordArr != null) {
            for (Record record : recordArr) {
                record.dispose();
            }
            this._records = null;
        }
        List<PictureData> list = this._pictures;
        if (list != null) {
            Iterator<PictureData> it = list.iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            this._pictures.clear();
            this._pictures = null;
        }
        ObjectData[] objectDataArr = this._objects;
        if (objectDataArr != null) {
            for (ObjectData objectData : objectDataArr) {
                objectData.dispose();
            }
            this._objects = null;
        }
        CFBFileSystem cFBFileSystem = this.cfbFS;
        if (cFBFileSystem != null) {
            cFBFileSystem.dispose();
            this.cfbFS = null;
        }
        this.control = null;
        this._docstream = null;
    }

    public CurrentUserAtom getCurrentUserAtom() {
        return this.currentUser;
    }

    public ObjectData[] getEmbeddedObjects() {
        if (this._objects == null) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                Record[] recordArr = this._records;
                if (i10 >= recordArr.length) {
                    break;
                }
                Record record = recordArr[i10];
                if (record instanceof ExOleObjStg) {
                    arrayList.add(new ObjectData((ExOleObjStg) record));
                }
                i10++;
            }
            this._objects = (ObjectData[]) arrayList.toArray(new ObjectData[arrayList.size()]);
        }
        return this._objects;
    }

    public PictureData[] getPictures() {
        if (this._pictures == null) {
            try {
                readPictures();
            } catch (IOException e4) {
                throw new CorruptPowerPointFileException(e4.getMessage());
            } catch (OutOfMemoryError e10) {
                Log.d("exception", "HSLFSlideShow getPictures OutOfMemoryError: " + e10);
                this.control.c().c().a(true, e10);
                this.control.h(23, Boolean.TRUE);
                this.control = null;
            }
        }
        List<PictureData> list = this._pictures;
        if (list != null) {
            return (PictureData[]) list.toArray(new PictureData[list.size()]);
        }
        return null;
    }

    public Record[] getRecords() {
        return this._records;
    }

    public byte[] getUnderlyingBytes() {
        return this._docstream;
    }
}
