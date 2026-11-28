package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: Rs, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1841Rs extends InputStream {
    public final /* synthetic */ int N;
    public final /* synthetic */ InterfaceC5434kt O;

    public /* synthetic */ C1841Rs(InterfaceC5434kt interfaceC5434kt, int i) {
        this.N = i;
        this.O = interfaceC5434kt;
    }

    private final void c() {
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.N) {
            case 0:
                return (int) Math.min(((C1945Ss) this.O).O, Reader.READ_DONE);
            default:
                PE1 pe1 = (PE1) this.O;
                if (pe1.P) {
                    throw new IOException("closed");
                }
                return (int) Math.min(pe1.O.O, Reader.READ_DONE);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.N) {
            case 0:
                return;
            default:
                ((PE1) this.O).close();
                return;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.N) {
            case 0:
                C1945Ss c1945Ss = (C1945Ss) this.O;
                if (c1945Ss.O > 0) {
                    return c1945Ss.readByte() & 255;
                }
                return -1;
            default:
                PE1 pe1 = (PE1) this.O;
                if (!pe1.P) {
                    C1945Ss c1945Ss2 = pe1.O;
                    if (c1945Ss2.O == 0 && pe1.N.X(c1945Ss2, 8192L) == -1) {
                        return -1;
                    }
                    return c1945Ss2.readByte() & 255;
                }
                throw new IOException("closed");
        }
    }

    public final String toString() {
        switch (this.N) {
            case 0:
                return ((C1945Ss) this.O) + ".inputStream()";
            default:
                return ((PE1) this.O) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        switch (this.N) {
            case 0:
                return ((C1945Ss) this.O).z(bArr, i, i2);
            default:
                PE1 pe1 = (PE1) this.O;
                if (!pe1.P) {
                    AbstractC6890qi.b(bArr.length, i, i2);
                    C1945Ss c1945Ss = pe1.O;
                    if (c1945Ss.O == 0 && pe1.N.X(c1945Ss, 8192L) == -1) {
                        return -1;
                    }
                    return c1945Ss.z(bArr, i, i2);
                }
                throw new IOException("closed");
        }
    }
}
