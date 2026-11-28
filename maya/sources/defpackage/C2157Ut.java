package defpackage;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* renamed from: Ut, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2157Ut extends FilterOutputStream {
    public final /* synthetic */ int N;
    public final OutputStream O;
    public ByteOrder P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2157Ut(OutputStream outputStream, ByteOrder byteOrder, int i) {
        super(outputStream);
        this.N = i;
        this.O = outputStream;
        this.P = byteOrder;
    }

    public void c(int i) {
        this.O.write(i);
    }

    public final void d(int i) {
        switch (this.N) {
            case 0:
                ByteOrder byteOrder = this.P;
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream = this.O;
                if (byteOrder == byteOrder2) {
                    outputStream.write(i & 255);
                    outputStream.write((i >>> 8) & 255);
                    outputStream.write((i >>> 16) & 255);
                    outputStream.write((i >>> 24) & 255);
                    return;
                }
                if (byteOrder == ByteOrder.BIG_ENDIAN) {
                    outputStream.write((i >>> 24) & 255);
                    outputStream.write((i >>> 16) & 255);
                    outputStream.write((i >>> 8) & 255);
                    outputStream.write(i & 255);
                    return;
                }
                return;
            default:
                ByteOrder byteOrder3 = this.P;
                ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream2 = this.O;
                if (byteOrder3 == byteOrder4) {
                    outputStream2.write(i & 255);
                    outputStream2.write((i >>> 8) & 255);
                    outputStream2.write((i >>> 16) & 255);
                    outputStream2.write((i >>> 24) & 255);
                    return;
                }
                if (byteOrder3 == ByteOrder.BIG_ENDIAN) {
                    outputStream2.write((i >>> 24) & 255);
                    outputStream2.write((i >>> 16) & 255);
                    outputStream2.write((i >>> 8) & 255);
                    outputStream2.write(i & 255);
                    return;
                }
                return;
        }
    }

    public final void g(short s) {
        switch (this.N) {
            case 0:
                ByteOrder byteOrder = this.P;
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream = this.O;
                if (byteOrder == byteOrder2) {
                    outputStream.write(s & 255);
                    outputStream.write((s >>> 8) & 255);
                    return;
                } else {
                    if (byteOrder == ByteOrder.BIG_ENDIAN) {
                        outputStream.write((s >>> 8) & 255);
                        outputStream.write(s & 255);
                        return;
                    }
                    return;
                }
            default:
                ByteOrder byteOrder3 = this.P;
                ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream2 = this.O;
                if (byteOrder3 == byteOrder4) {
                    outputStream2.write(s & 255);
                    outputStream2.write((s >>> 8) & 255);
                    return;
                } else {
                    if (byteOrder3 == ByteOrder.BIG_ENDIAN) {
                        outputStream2.write((s >>> 8) & 255);
                        outputStream2.write(s & 255);
                        return;
                    }
                    return;
                }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.N) {
            case 0:
                this.O.write(bArr);
                return;
            default:
                this.O.write(bArr);
                return;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        switch (this.N) {
            case 0:
                this.O.write(bArr, i, i2);
                return;
            default:
                this.O.write(bArr, i, i2);
                return;
        }
    }
}
