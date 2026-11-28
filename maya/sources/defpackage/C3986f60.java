package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: f60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3986f60 extends InputStream implements DataInput {
    public static final ByteOrder R = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder S = ByteOrder.BIG_ENDIAN;
    public final DataInputStream N;
    public ByteOrder O;
    public final int P;
    public int Q;

    public C3986f60(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.N.available();
    }

    public final void c(long j) {
        int i = this.Q;
        if (i > j) {
            this.Q = 0;
            DataInputStream dataInputStream = this.N;
            dataInputStream.reset();
            dataInputStream.mark(this.P);
        } else {
            j -= i;
        }
        int i2 = (int) j;
        if (skipBytes(i2) != i2) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.N.mark(i);
    }

    @Override // java.io.InputStream
    public final int read() {
        this.Q++;
        return this.N.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.Q++;
        return this.N.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        int i = this.Q + 1;
        this.Q = i;
        if (i > this.P) {
            throw new EOFException();
        }
        int read = this.N.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.Q += 2;
        return this.N.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) {
        int i3 = this.Q + i2;
        this.Q = i3;
        if (i3 <= this.P) {
            if (this.N.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readInt() {
        int i = this.Q + 4;
        this.Q = i;
        if (i > this.P) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.N;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.O;
        if (byteOrder == R) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == S) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.O);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        int i = this.Q + 8;
        this.Q = i;
        if (i > this.P) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.N;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.O;
        if (byteOrder == R) {
            return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == S) {
            return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
        }
        throw new IOException("Invalid byte order: " + this.O);
    }

    @Override // java.io.DataInput
    public final short readShort() {
        int i = this.Q + 2;
        this.Q = i;
        if (i > this.P) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.N;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.O;
        if (byteOrder == R) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == S) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.O);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.Q += 2;
        return this.N.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.Q++;
        return this.N.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        int i = this.Q + 2;
        this.Q = i;
        if (i > this.P) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.N;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.O;
        if (byteOrder == R) {
            return (read2 << 8) + read;
        }
        if (byteOrder == S) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.O);
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        int min = Math.min(i, this.P - this.Q);
        int i2 = 0;
        while (i2 < min) {
            i2 += this.N.skipBytes(min - i2);
        }
        this.Q += i2;
        return i2;
    }

    public C3986f60(InputStream inputStream, ByteOrder byteOrder) {
        this.O = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.N = dataInputStream;
        int available = dataInputStream.available();
        this.P = available;
        this.Q = 0;
        dataInputStream.mark(available);
        this.O = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.N.read(bArr, i, i2);
        this.Q += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        int length = this.Q + bArr.length;
        this.Q = length;
        if (length <= this.P) {
            if (this.N.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    public C3986f60(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }
}
