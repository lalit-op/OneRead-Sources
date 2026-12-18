package com.my.target;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l4<T> {
    public int height;
    private T t;
    public final String url;
    public int width;

    public l4(String str) {
        this.url = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return this.width == l4Var.width && this.height == l4Var.height && this.url.equals(l4Var.url) && Objects.equals(this.t, l4Var.t);
    }

    public T getData() {
        return this.t;
    }

    public int getHeight() {
        return this.height;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(this.url);
    }

    public void setData(T t) {
        this.t = t;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
