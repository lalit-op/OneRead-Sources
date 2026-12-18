package c5;

import a.j;
import android.database.Cursor;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, a> f4880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b> f4881c;
    public final Set<C0043d> d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4884c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f4886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4887g;

        public a(int i10, String str, String str2, String str3, boolean z10, int i11) {
            this.f4882a = str;
            this.f4883b = str2;
            this.d = z10;
            this.f4885e = i10;
            int i12 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i12 = 3;
                } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                    i12 = 2;
                } else if (!upperCase.contains("BLOB")) {
                    i12 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                }
            }
            this.f4884c = i12;
            this.f4886f = str3;
            this.f4887g = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f4885e != aVar.f4885e) {
                return false;
            }
            if (!this.f4882a.equals(aVar.f4882a) || this.d != aVar.d) {
                return false;
            }
            String str = this.f4886f;
            int i10 = this.f4887g;
            int i11 = aVar.f4887g;
            String str2 = aVar.f4886f;
            if (i10 == 1 && i11 == 2 && str != null && !str.equals(str2)) {
                return false;
            }
            if (i10 != 2 || i11 != 1 || str2 == null || str2.equals(str)) {
                return (i10 == 0 || i10 != i11 || (str == null ? str2 == null : str.equals(str2))) && this.f4884c == aVar.f4884c;
            }
            return false;
        }

        public final int hashCode() {
            return (((((this.f4882a.hashCode() * 31) + this.f4884c) * 31) + (this.d ? 1231 : 1237)) * 31) + this.f4885e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Column{name='");
            sb2.append(this.f4882a);
            sb2.append("', type='");
            sb2.append(this.f4883b);
            sb2.append("', affinity='");
            sb2.append(this.f4884c);
            sb2.append("', notNull=");
            sb2.append(this.d);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f4885e);
            sb2.append(", defaultValue='");
            return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f4886f, "'}");
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4890c;
        public final List<String> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<String> f4891e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f4888a = str;
            this.f4889b = str2;
            this.f4890c = str3;
            this.d = Collections.unmodifiableList(list);
            this.f4891e = Collections.unmodifiableList(list2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f4888a.equals(bVar.f4888a) && this.f4889b.equals(bVar.f4889b) && this.f4890c.equals(bVar.f4890c) && this.d.equals(bVar.d)) {
                return this.f4891e.equals(bVar.f4891e);
            }
            return false;
        }

        public final int hashCode() {
            return this.f4891e.hashCode() + ((this.d.hashCode() + j.g(this.f4890c, j.g(this.f4889b, this.f4888a.hashCode() * 31, 31), 31)) * 31);
        }

        public final String toString() {
            return "ForeignKey{referenceTable='" + this.f4888a + "', onDelete='" + this.f4889b + "', onUpdate='" + this.f4890c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.f4891e + '}';
        }
    }

    public static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4894c;
        public final String d;

        public c(int i10, int i11, String str, String str2) {
            this.f4892a = i10;
            this.f4893b = i11;
            this.f4894c = str;
            this.d = str2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            c cVar2 = cVar;
            int i10 = this.f4892a - cVar2.f4892a;
            return i10 == 0 ? this.f4893b - cVar2.f4893b : i10;
        }
    }

    /* JADX INFO: renamed from: c5.d$d, reason: collision with other inner class name */
    public static final class C0043d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f4897c;

        public C0043d(List list, String str, boolean z10) {
            this.f4895a = str;
            this.f4896b = z10;
            this.f4897c = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0043d)) {
                return false;
            }
            C0043d c0043d = (C0043d) obj;
            if (this.f4896b != c0043d.f4896b || !this.f4897c.equals(c0043d.f4897c)) {
                return false;
            }
            String str = this.f4895a;
            boolean zStartsWith = str.startsWith("index_");
            String str2 = c0043d.f4895a;
            return zStartsWith ? str2.startsWith("index_") : str.equals(str2);
        }

        public final int hashCode() {
            String str = this.f4895a;
            return this.f4897c.hashCode() + ((((str.startsWith("index_") ? -1184239155 : str.hashCode()) * 31) + (this.f4896b ? 1 : 0)) * 31);
        }

        public final String toString() {
            return "Index{name='" + this.f4895a + "', unique=" + this.f4896b + ", columns=" + this.f4897c + '}';
        }
    }

    public d(String str, HashMap map, HashSet hashSet, HashSet hashSet2) {
        this.f4879a = str;
        this.f4880b = Collections.unmodifiableMap(map);
        this.f4881c = Collections.unmodifiableSet(hashSet);
        this.d = hashSet2 == null ? null : Collections.unmodifiableSet(hashSet2);
    }

    public static d a(e5.a aVar, String str) {
        HashSet hashSet;
        ArrayList arrayList;
        int i10;
        Cursor cursorA = aVar.a("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorA.getColumnCount() > 0) {
                int columnIndex = cursorA.getColumnIndex("name");
                int columnIndex2 = cursorA.getColumnIndex("type");
                int columnIndex3 = cursorA.getColumnIndex("notnull");
                int columnIndex4 = cursorA.getColumnIndex("pk");
                int columnIndex5 = cursorA.getColumnIndex("dflt_value");
                while (cursorA.moveToNext()) {
                    String string = cursorA.getString(columnIndex);
                    map.put(string, new a(cursorA.getInt(columnIndex4), string, cursorA.getString(columnIndex2), cursorA.getString(columnIndex5), cursorA.getInt(columnIndex3) != 0, 2));
                }
            }
            cursorA.close();
            HashSet hashSet2 = new HashSet();
            Cursor cursorA2 = aVar.a("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorA2.getColumnIndex(FacebookMediationAdapter.KEY_ID);
                int columnIndex7 = cursorA2.getColumnIndex("seq");
                int columnIndex8 = cursorA2.getColumnIndex("table");
                int columnIndex9 = cursorA2.getColumnIndex("on_delete");
                int columnIndex10 = cursorA2.getColumnIndex("on_update");
                ArrayList<c> arrayListB = b(cursorA2);
                int count = cursorA2.getCount();
                int i11 = 0;
                while (i11 < count) {
                    cursorA2.moveToPosition(i11);
                    if (cursorA2.getInt(columnIndex7) != 0) {
                        arrayList = arrayListB;
                        i10 = count;
                    } else {
                        int i12 = cursorA2.getInt(columnIndex6);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (c cVar : arrayListB) {
                            ArrayList arrayList4 = arrayListB;
                            int i13 = count;
                            if (cVar.f4892a == i12) {
                                arrayList2.add(cVar.f4894c);
                                arrayList3.add(cVar.d);
                            }
                            arrayListB = arrayList4;
                            count = i13;
                        }
                        arrayList = arrayListB;
                        i10 = count;
                        hashSet2.add(new b(cursorA2.getString(columnIndex8), cursorA2.getString(columnIndex9), cursorA2.getString(columnIndex10), arrayList2, arrayList3));
                    }
                    i11++;
                    columnIndex6 = columnIndex6;
                    columnIndex7 = columnIndex7;
                    arrayListB = arrayList;
                    count = i10;
                }
                cursorA2.close();
                Cursor cursorA3 = aVar.a("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorA3.getColumnIndex("name");
                    int columnIndex12 = cursorA3.getColumnIndex("origin");
                    int columnIndex13 = cursorA3.getColumnIndex("unique");
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorA3.close();
                        hashSet = null;
                        break;
                    }
                    hashSet = new HashSet();
                    while (true) {
                        if (!cursorA3.moveToNext()) {
                            cursorA3.close();
                            break;
                        }
                        if ("c".equals(cursorA3.getString(columnIndex12))) {
                            C0043d c0043dC = c(aVar, cursorA3.getString(columnIndex11), cursorA3.getInt(columnIndex13) == 1);
                            if (c0043dC == null) {
                                cursorA3.close();
                                hashSet = null;
                                break;
                            }
                            hashSet.add(c0043dC);
                        }
                    }
                    return new d(str, map, hashSet2, hashSet);
                } catch (Throwable th2) {
                    cursorA3.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                cursorA2.close();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorA.close();
            throw th4;
        }
    }

    public static ArrayList b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(FacebookMediationAdapter.KEY_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < count; i10++) {
            cursor.moveToPosition(i10);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static C0043d c(e5.a aVar, String str, boolean z10) {
        Cursor cursorA = aVar.a("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorA.getColumnIndex("seqno");
            int columnIndex2 = cursorA.getColumnIndex("cid");
            int columnIndex3 = cursorA.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorA.moveToNext()) {
                    if (cursorA.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorA.getInt(columnIndex)), cursorA.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new C0043d(arrayList, str, z10);
            }
            return null;
        } finally {
            cursorA.close();
        }
    }

    public final boolean equals(Object obj) {
        Set<C0043d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f4879a;
        if (str == null ? dVar.f4879a != null : !str.equals(dVar.f4879a)) {
            return false;
        }
        Map<String, a> map = this.f4880b;
        if (map == null ? dVar.f4880b != null : !map.equals(dVar.f4880b)) {
            return false;
        }
        Set<b> set2 = this.f4881c;
        if (set2 == null ? dVar.f4881c != null : !set2.equals(dVar.f4881c)) {
            return false;
        }
        Set<C0043d> set3 = this.d;
        if (set3 == null || (set = dVar.d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public final int hashCode() {
        String str = this.f4879a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f4880b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f4881c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f4879a + "', columns=" + this.f4880b + ", foreignKeys=" + this.f4881c + ", indices=" + this.d + '}';
    }
}
