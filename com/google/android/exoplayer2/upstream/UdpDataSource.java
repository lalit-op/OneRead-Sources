package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import ja.e;
import ja.j;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class UdpDataSource extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f6805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DatagramPacket f6806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f6807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f6808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MulticastSocket f6809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InetAddress f6810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6812m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public UdpDataSource() {
        super(true);
        this.f6804e = 8000;
        byte[] bArr = new byte[2000];
        this.f6805f = bArr;
        this.f6806g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // ja.h
    public final void close() {
        this.f6807h = null;
        MulticastSocket multicastSocket = this.f6809j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f6810k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f6809j = null;
        }
        DatagramSocket datagramSocket = this.f6808i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f6808i = null;
        }
        this.f6810k = null;
        this.f6812m = 0;
        if (this.f6811l) {
            this.f6811l = false;
            p();
        }
    }

    @Override // ja.h
    public final Uri l() {
        return this.f6807h;
    }

    @Override // ja.h
    public final long m(j jVar) throws UdpDataSourceException {
        Uri uri = jVar.f13049a;
        this.f6807h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f6807h.getPort();
        q(jVar);
        try {
            this.f6810k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f6810k, port);
            if (this.f6810k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f6809j = multicastSocket;
                multicastSocket.joinGroup(this.f6810k);
                this.f6808i = this.f6809j;
            } else {
                this.f6808i = new DatagramSocket(inetSocketAddress);
            }
            this.f6808i.setSoTimeout(this.f6804e);
            this.f6811l = true;
            r(jVar);
            return -1L;
        } catch (IOException e4) {
            throw new UdpDataSourceException(e4, 2001);
        } catch (SecurityException e10) {
            throw new UdpDataSourceException(e10, 2006);
        }
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws UdpDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f6812m;
        DatagramPacket datagramPacket = this.f6806g;
        if (i12 == 0) {
            try {
                DatagramSocket datagramSocket = this.f6808i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f6812m = length;
                o(length);
            } catch (SocketTimeoutException e4) {
                throw new UdpDataSourceException(e4, 2002);
            } catch (IOException e10) {
                throw new UdpDataSourceException(e10, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i13 = this.f6812m;
        int iMin = Math.min(i13, i11);
        System.arraycopy(this.f6805f, length2 - i13, bArr, i10, iMin);
        this.f6812m -= iMin;
        return iMin;
    }
}
