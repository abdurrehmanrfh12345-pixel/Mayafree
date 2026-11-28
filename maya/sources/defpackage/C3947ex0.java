package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: ex0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3947ex0 implements InterfaceC6994r72 {
    public final InterfaceC5434kt N;
    public final Inflater O;
    public int P;
    public boolean Q;

    public C3947ex0(PE1 pe1, Inflater inflater) {
        this.N = pe1;
        this.O = inflater;
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        do {
            long c = c(c1945Ss, j);
            if (c > 0) {
                return c;
            }
            Inflater inflater = this.O;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.N.K());
        throw new EOFException("source exhausted prematurely");
    }

    public final long c(C1945Ss c1945Ss, long j) {
        Inflater inflater = this.O;
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            FR1 V = c1945Ss.V(1);
            int min = (int) Math.min(j, 8192 - V.c);
            boolean needsInput = inflater.needsInput();
            InterfaceC5434kt interfaceC5434kt = this.N;
            if (needsInput && !interfaceC5434kt.K()) {
                FR1 fr1 = interfaceC5434kt.e().N;
                int i = fr1.c;
                int i2 = fr1.b;
                int i3 = i - i2;
                this.P = i3;
                inflater.setInput(fr1.a, i2, i3);
            }
            int inflate = inflater.inflate(V.a, V.c, min);
            int i4 = this.P;
            if (i4 != 0) {
                int remaining = i4 - inflater.getRemaining();
                this.P -= remaining;
                interfaceC5434kt.r(remaining);
            }
            if (inflate > 0) {
                V.c += inflate;
                long j2 = inflate;
                c1945Ss.O += j2;
                return j2;
            }
            if (V.b == V.c) {
                c1945Ss.N = V.a();
                IR1.a(V);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Q) {
            return;
        }
        this.O.end();
        this.Q = true;
        this.N.close();
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.N.f();
    }

    public C3947ex0(InterfaceC6994r72 interfaceC6994r72, Inflater inflater) {
        this(new PE1(interfaceC6994r72), inflater);
    }
}
