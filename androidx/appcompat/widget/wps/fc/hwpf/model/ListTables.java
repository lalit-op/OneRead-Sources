package androidx.appcompat.widget.wps.fc.hwpf.model;

import a.a;
import androidx.appcompat.widget.wps.fc.hwpf.model.io.HWPFOutputStream;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class ListTables {
    private static final int LIST_DATA_SIZE = 28;
    private static final int LIST_FORMAT_OVERRIDE_SIZE = 16;
    private static POILogger log = POILogFactory.getLogger(ListTables.class);
    ListMap _listMap = new ListMap();
    ArrayList<ListFormatOverride> _overrideList = new ArrayList<>();

    public static class ListMap implements Map<Integer, POIListData> {
        private ArrayList<Integer> keyList;
        private HashMap<Integer, POIListData> parent;

        private ListMap() {
            this.keyList = new ArrayList<>();
            this.parent = new HashMap<>();
        }

        @Override // java.util.Map
        public void clear() {
            this.keyList.clear();
            this.parent.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.parent.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.parent.containsValue(obj);
        }

        @Override // java.util.Map
        public Set<Map.Entry<Integer, POIListData>> entrySet() {
            throw new IllegalStateException("Use sortedKeys() + get() instead");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public POIListData get(Object obj) {
            return this.parent.get(obj);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.parent.isEmpty();
        }

        @Override // java.util.Map
        public Set<Integer> keySet() {
            throw new IllegalStateException("Use sortedKeys() instead");
        }

        @Override // java.util.Map
        public POIListData put(Integer num, POIListData pOIListData) {
            this.keyList.add(num);
            return this.parent.put(num, pOIListData);
        }

        @Override // java.util.Map
        public void putAll(Map<? extends Integer, ? extends POIListData> map) {
            for (Map.Entry<? extends Integer, ? extends POIListData> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public POIListData remove(Object obj) {
            this.keyList.remove(obj);
            return this.parent.remove(obj);
        }

        @Override // java.util.Map
        public int size() {
            return this.parent.size();
        }

        public List<Integer> sortedKeys() {
            return Collections.unmodifiableList(this.keyList);
        }

        @Override // java.util.Map
        public Collection<POIListData> values() {
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = this.keyList.iterator();
            while (it.hasNext()) {
                arrayList.add(this.parent.get(it.next()));
            }
            return arrayList;
        }
    }

    public ListTables() {
    }

    public ListTables(byte[] bArr, int i10, int i11) {
        short s10 = LittleEndian.getShort(bArr, i10);
        int i12 = i10 + 2;
        int sizeInBytes = (s10 * 28) + i12;
        for (int i13 = 0; i13 < s10; i13++) {
            POIListData pOIListData = new POIListData(bArr, i12);
            this._listMap.put(Integer.valueOf(pOIListData.getLsid()), pOIListData);
            i12 += 28;
            int iNumLevels = pOIListData.numLevels();
            for (int i14 = 0; i14 < iNumLevels; i14++) {
                POIListLevel pOIListLevel = new POIListLevel(bArr, sizeInBytes);
                pOIListData.setLevel(i14, pOIListLevel);
                sizeInBytes += pOIListLevel.getSizeInBytes();
            }
        }
        int i15 = LittleEndian.getInt(bArr, i11);
        int i16 = i11 + 4;
        int sizeInBytes2 = (i15 * 16) + i16;
        for (int i17 = 0; i17 < i15; i17++) {
            ListFormatOverride listFormatOverride = new ListFormatOverride(bArr, i16);
            i16 += 16;
            int iNumOverrides = listFormatOverride.numOverrides();
            for (int i18 = 0; i18 < iNumOverrides; i18++) {
                while (sizeInBytes2 < bArr.length && bArr[sizeInBytes2] == -1) {
                    sizeInBytes2++;
                }
                if (sizeInBytes2 < bArr.length) {
                    ListFormatOverrideLevel listFormatOverrideLevel = new ListFormatOverrideLevel(bArr, sizeInBytes2);
                    listFormatOverride.setOverride(i18, listFormatOverrideLevel);
                    sizeInBytes2 = listFormatOverrideLevel.getSizeInBytes() + sizeInBytes2;
                }
            }
            this._overrideList.add(listFormatOverride);
        }
    }

    public int addList(POIListData pOIListData, ListFormatOverride listFormatOverride) {
        int lsid = pOIListData.getLsid();
        while (this._listMap.get((Object) Integer.valueOf(lsid)) != null) {
            lsid = pOIListData.resetListID();
            listFormatOverride.setLsid(lsid);
        }
        this._listMap.put(Integer.valueOf(lsid), pOIListData);
        this._overrideList.add(listFormatOverride);
        return lsid;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        ListTables listTables = (ListTables) obj;
        if (this._listMap.size() == listTables._listMap.size()) {
            for (Integer num : this._listMap.keySet()) {
                if (!this._listMap.get((Object) num).equals(listTables._listMap.get((Object) num))) {
                    return false;
                }
            }
            int size = this._overrideList.size();
            if (size == listTables._overrideList.size()) {
                for (int i10 = 0; i10 < size; i10++) {
                    if (!this._overrideList.get(i10).equals(listTables._overrideList.get(i10))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public POIListLevel getLevel(int i10, int i11) {
        POIListData pOIListData = this._listMap.get((Object) Integer.valueOf(i10));
        if (i11 < pOIListData.numLevels()) {
            return pOIListData.getLevels()[i11];
        }
        POILogger pOILogger = log;
        int i12 = POILogger.WARN;
        StringBuilder sbI = a.i("Requested level ", i11, " which was greater than the maximum defined (");
        sbI.append(pOIListData.numLevels());
        sbI.append(")");
        pOILogger.log(i12, sbI.toString());
        return null;
    }

    public POIListData getListData(int i10) {
        return this._listMap.get((Object) Integer.valueOf(i10));
    }

    public ListFormatOverride getOverride(int i10) {
        if (this._overrideList.size() >= i10) {
            return this._overrideList.get(i10 - 1);
        }
        return null;
    }

    public int getOverrideCount() {
        return this._overrideList.size();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    public int getOverrideIndexFromListID(int i10) {
        int size = this._overrideList.size();
        int i11 = 0;
        while (i11 < size) {
            int lsid = this._overrideList.get(i11).getLsid();
            i11++;
            if (lsid == i10) {
                if (i11 != -1) {
                    return i11;
                }
                throw new NoSuchElementException("No list found with the specified ID");
            }
        }
        i11 = -1;
        if (i11 != -1) {
            return i11;
        }
        throw new NoSuchElementException("No list found with the specified ID");
    }

    public void writeListDataTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        int size = this._listMap.size();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2];
        LittleEndian.putShort(bArr, (short) size);
        hWPFOutputStream.write(bArr);
        Iterator<Integer> it = this._listMap.sortedKeys().iterator();
        while (it.hasNext()) {
            POIListData pOIListData = this._listMap.get((Object) it.next());
            hWPFOutputStream.write(pOIListData.toByteArray());
            for (POIListLevel pOIListLevel : pOIListData.getLevels()) {
                byteArrayOutputStream.write(pOIListLevel.toByteArray());
            }
        }
        hWPFOutputStream.write(byteArrayOutputStream.toByteArray());
    }

    public void writeListOverridesTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int size = this._overrideList.size();
        byte[] bArr = new byte[4];
        LittleEndian.putInt(bArr, size);
        hWPFOutputStream.write(bArr);
        for (int i10 = 0; i10 < size; i10++) {
            ListFormatOverride listFormatOverride = this._overrideList.get(i10);
            hWPFOutputStream.write(listFormatOverride.toByteArray());
            for (ListFormatOverrideLevel listFormatOverrideLevel : listFormatOverride.getLevelOverrides()) {
                byteArrayOutputStream.write(listFormatOverrideLevel.toByteArray());
            }
        }
        hWPFOutputStream.write(byteArrayOutputStream.toByteArray());
    }
}
