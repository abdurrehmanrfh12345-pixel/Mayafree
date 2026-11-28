package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public final class KK1 extends Reader {
    public final InterfaceC5434kt N;
    public final Charset O;
    public boolean P;
    public InputStreamReader Q;

    public KK1(InterfaceC5434kt interfaceC5434kt, Charset charset) {
        this.N = interfaceC5434kt;
        this.O = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0589Fq2 c0589Fq2;
        this.P = true;
        InputStreamReader inputStreamReader = this.Q;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            c0589Fq2 = C0589Fq2.a;
        } else {
            c0589Fq2 = null;
        }
        if (c0589Fq2 == null) {
            this.N.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) {
        if (this.P) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.Q;
        if (inputStreamReader == null) {
            InterfaceC5434kt interfaceC5434kt = this.N;
            inputStreamReader = new InputStreamReader(interfaceC5434kt.q0(), AbstractC1013Js2.s(interfaceC5434kt, this.O));
            this.Q = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
