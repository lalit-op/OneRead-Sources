package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i1 {
    private final Map<String, String> map = new HashMap();

    public static boolean checkPermission(String str, Context context) {
        int iCheckCallingOrSelfPermission;
        try {
            iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission(str);
        } catch (Throwable th2) {
            a.j.n(th2, alldocumentreader.office.viewer.filereader.utils.d.f("FPDataProvider: Unable to check ", str, " permission! Unexpected throwable in Context.checkCallingOrSelfPermission() method - "));
            iCheckCallingOrSelfPermission = -1;
        }
        return iCheckCallingOrSelfPermission == 0;
    }

    public boolean addParam(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (this) {
            try {
                if (str2 == null) {
                    return removeParam(str);
                }
                this.map.put(str, str2);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addParams(Map<String, String> map) {
        synchronized (this) {
            this.map.putAll(map);
        }
    }

    public abstract void collectData(Context context);

    public Map<String, String> getData() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.map);
        }
        return map;
    }

    public Map<String, String> getMap() {
        return this.map;
    }

    public String getParam(String str) {
        String str2;
        synchronized (this) {
            str2 = this.map.get(str);
        }
        return str2;
    }

    public void putDataTo(Map<String, String> map) {
        synchronized (this) {
            map.putAll(this.map);
        }
    }

    public void removeAll() {
        synchronized (this) {
            this.map.clear();
        }
    }

    public boolean removeParam(String str) {
        synchronized (this) {
            if (!this.map.containsKey(str)) {
                return false;
            }
            this.map.remove(str);
            return true;
        }
    }
}
