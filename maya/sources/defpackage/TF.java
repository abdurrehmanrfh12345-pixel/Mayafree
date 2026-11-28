package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class TF implements AutoCloseable {
    public final C1527Or1 N;
    public InputStream O;
    public long P;

    public TF(C1527Or1 c1527Or1) {
        this.N = c1527Or1;
    }

    public final byte[] c(int i, long j) {
        try {
            InputStream inputStream = this.O;
            if (inputStream == null || j < this.P) {
                if (inputStream != null) {
                    inputStream.close();
                }
                C1527Or1 c1527Or1 = this.N;
                InputStream y = ((C1631Pr1) c1527Or1.e).y((C6432os1) c1527Or1.d);
                if (y == null) {
                    throw new IOException("source gone");
                }
                this.O = y;
                this.P = 0L;
            }
            InputStream inputStream2 = this.O;
            while (true) {
                long j2 = this.P;
                if (j2 >= j) {
                    byte[] bArr = new byte[i];
                    int i2 = 0;
                    while (i2 < i) {
                        int read = inputStream2.read(bArr, i2, i - i2);
                        if (read < 0) {
                            break;
                        }
                        i2 += read;
                    }
                    this.P += i2;
                    if (i2 == i) {
                        return bArr;
                    }
                    return null;
                }
                long skip = inputStream2.skip(j - j2);
                if (skip > 0) {
                    this.P += skip;
                } else {
                    if (inputStream2.read() < 0) {
                        return null;
                    }
                    this.P++;
                }
            }
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        try {
            InputStream inputStream = this.O;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable unused) {
        }
        this.O = null;
    }
}
