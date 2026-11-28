package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes2.dex */
public final class NE1 extends OutputStream {
    public final /* synthetic */ OE1 N;

    public NE1(OE1 oe1) {
        this.N = oe1;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.N.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        OE1 oe1 = this.N;
        if (oe1.P) {
            return;
        }
        oe1.flush();
    }

    public final String toString() {
        return this.N + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        OE1 oe1 = this.N;
        if (!oe1.P) {
            oe1.O.f0((byte) i);
            oe1.U();
            return;
        }
        throw new IOException("closed");
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        OE1 oe1 = this.N;
        if (!oe1.P) {
            oe1.O.c0(bArr, i, i2);
            oe1.U();
            return;
        }
        throw new IOException("closed");
    }
}
