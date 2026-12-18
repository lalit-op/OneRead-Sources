package com.my.target;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f9055b = y.a(260, 272, 268, 276, 516, 520, 532, 528, 524, 512, 264, 256, 280);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Method f9056a;

    public f0() {
        try {
            this.f9056a = BluetoothDevice.class.getMethod("isConnected", new Class[0]);
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    public static List<String> a(BluetoothAdapter bluetoothAdapter, Method method) {
        ArrayList arrayList = new ArrayList();
        try {
            for (BluetoothDevice bluetoothDevice : bluetoothAdapter.getBondedDevices()) {
                if (Arrays.binarySearch(f9055b, bluetoothDevice.getBluetoothClass().getDeviceClass()) < 0 && ((Boolean) method.invoke(bluetoothDevice, new Object[0])).booleanValue()) {
                    String name = bluetoothDevice.getName();
                    if (TextUtils.isEmpty(name)) {
                        continue;
                    } else {
                        arrayList.add(new String(Base64.encode(name.getBytes(), 2), "UTF-8"));
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    @Override // com.my.target.i1
    @SuppressLint({"MissingPermission"})
    public void collectData(Context context) {
        if (this.f9056a == null) {
            return;
        }
        if (!i1.checkPermission("android.permission.BLUETOOTH", context)) {
            removeAll();
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            removeAll();
        } else {
            List<String> listA = a(defaultAdapter, this.f9056a);
            addParam("bdn", !listA.isEmpty() ? y.a(listA) : null);
        }
    }
}
