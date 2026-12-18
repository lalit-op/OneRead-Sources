package net.lingala.zip4j.model.enums;

import com.google.ads.ADRequestList;

/* JADX INFO: loaded from: classes2.dex */
public enum RandomAccessFileMode {
    READ(ADRequestList.ORDER_R),
    WRITE("rw");

    private String value;

    RandomAccessFileMode(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
