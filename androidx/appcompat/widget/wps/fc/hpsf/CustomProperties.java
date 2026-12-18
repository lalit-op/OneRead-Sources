package androidx.appcompat.widget.wps.fc.hpsf;

import alldocumentreader.office.viewer.filereader.utils.d;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CustomProperties extends HashMap<Object, CustomProperty> {
    private Map<Long, String> dictionaryIDToName = new HashMap();
    private Map<String, Long> dictionaryNameToID = new HashMap();
    private boolean isPure = true;

    private Object put(CustomProperty customProperty) {
        String name = customProperty.getName();
        Long l10 = this.dictionaryNameToID.get(name);
        if (l10 != null) {
            customProperty.setID(l10.longValue());
        } else {
            Iterator<Long> it = this.dictionaryIDToName.keySet().iterator();
            long j10 = 1;
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                if (jLongValue > j10) {
                    j10 = jLongValue;
                }
            }
            customProperty.setID(j10 + 1);
        }
        return put(name, customProperty);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (!(obj instanceof Long)) {
            if (!(obj instanceof String)) {
                return false;
            }
            obj = this.dictionaryNameToID.get(obj);
        }
        return super.containsKey((Long) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj instanceof CustomProperty) {
            return super.containsValue((CustomProperty) obj);
        }
        Iterator it = super.values().iterator();
        while (it.hasNext()) {
            if (((CustomProperty) it.next()).getValue() == obj) {
                return true;
            }
        }
        return false;
    }

    public Object get(String str) {
        CustomProperty customProperty = (CustomProperty) super.get(this.dictionaryNameToID.get(str));
        if (customProperty != null) {
            return customProperty.getValue();
        }
        return null;
    }

    public int getCodepage() {
        Iterator<CustomProperty> it = values().iterator();
        int iIntValue = -1;
        while (iIntValue == -1 && it.hasNext()) {
            CustomProperty next = it.next();
            if (next.getID() == 1) {
                iIntValue = ((Integer) next.getValue()).intValue();
            }
        }
        return iIntValue;
    }

    public Map<Long, String> getDictionary() {
        return this.dictionaryIDToName;
    }

    public Set<String> idSet() {
        return this.dictionaryNameToID.keySet();
    }

    public boolean isPure() {
        return this.isPure;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.dictionaryNameToID.keySet();
    }

    public Set<String> nameSet() {
        return this.dictionaryNameToID.keySet();
    }

    public CustomProperty put(String str, CustomProperty customProperty) {
        if (str == null) {
            this.isPure = false;
            return null;
        }
        if (!str.equals(customProperty.getName())) {
            StringBuilder sbF = d.f("Parameter \"name\" (", str, ") and custom property's name (");
            sbF.append(customProperty.getName());
            sbF.append(") do not match.");
            throw new IllegalArgumentException(sbF.toString());
        }
        Long lValueOf = Long.valueOf(customProperty.getID());
        Long l10 = this.dictionaryNameToID.get(str);
        this.dictionaryIDToName.remove(l10);
        this.dictionaryNameToID.put(str, lValueOf);
        this.dictionaryIDToName.put(lValueOf, str);
        CustomProperty customProperty2 = (CustomProperty) super.remove(l10);
        super.put(lValueOf, customProperty);
        return customProperty2;
    }

    public Object put(String str, Boolean bool) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(-1L);
        mutableProperty.setType(11L);
        mutableProperty.setValue(bool);
        return put(new CustomProperty(mutableProperty, str));
    }

    public Object put(String str, Double d) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(-1L);
        mutableProperty.setType(5L);
        mutableProperty.setValue(d);
        return put(new CustomProperty(mutableProperty, str));
    }

    public Object put(String str, Integer num) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(-1L);
        mutableProperty.setType(3L);
        mutableProperty.setValue(num);
        return put(new CustomProperty(mutableProperty, str));
    }

    public Object put(String str, Long l10) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(-1L);
        mutableProperty.setType(20L);
        mutableProperty.setValue(l10);
        return put(new CustomProperty(mutableProperty, str));
    }

    public Object put(String str, String str2) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(-1L);
        mutableProperty.setType(31L);
        mutableProperty.setValue(str2);
        return put(new CustomProperty(mutableProperty, str));
    }

    public Object put(String str, Date date) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(-1L);
        mutableProperty.setType(64L);
        mutableProperty.setValue(date);
        return put(new CustomProperty(mutableProperty, str));
    }

    public Object remove(String str) {
        Long l10 = this.dictionaryNameToID.get(str);
        if (l10 == null) {
            return null;
        }
        this.dictionaryIDToName.remove(l10);
        this.dictionaryNameToID.remove(str);
        return super.remove(l10);
    }

    public void setCodepage(int i10) {
        MutableProperty mutableProperty = new MutableProperty();
        mutableProperty.setID(1L);
        mutableProperty.setType(2L);
        mutableProperty.setValue(Integer.valueOf(i10));
        put(new CustomProperty(mutableProperty));
    }

    public void setPure(boolean z10) {
        this.isPure = z10;
    }
}
