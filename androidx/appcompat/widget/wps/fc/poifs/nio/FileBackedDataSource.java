package androidx.appcompat.widget.wps.fc.poifs.nio;

import androidx.appcompat.widget.wps.fc.util.IOUtils;
import com.google.ads.ADRequestList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public class FileBackedDataSource extends DataSource {
    private FileChannel channel;

    public FileBackedDataSource(File file) throws FileNotFoundException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.toString());
        }
        this.channel = new RandomAccessFile(file, ADRequestList.ORDER_R).getChannel();
    }

    public FileBackedDataSource(FileChannel fileChannel) {
        this.channel = fileChannel;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.nio.DataSource
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.nio.DataSource
    public void copyTo(OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(outputStream);
        FileChannel fileChannel = this.channel;
        fileChannel.transferTo(0L, fileChannel.size(), writableByteChannelNewChannel);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.nio.DataSource
    public ByteBuffer read(int i10, long j10) throws IOException {
        if (j10 >= size()) {
            throw new IllegalArgumentException("Position " + j10 + " past the end of the file");
        }
        this.channel.position(j10);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        if (IOUtils.readFully(this.channel, byteBufferAllocate) != -1) {
            byteBufferAllocate.position(0);
            return byteBufferAllocate;
        }
        throw new IllegalArgumentException("Position " + j10 + " past the end of the file");
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.nio.DataSource
    public long size() {
        return this.channel.size();
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.nio.DataSource
    public void write(ByteBuffer byteBuffer, long j10) throws IOException {
        this.channel.write(byteBuffer, j10);
    }
}
