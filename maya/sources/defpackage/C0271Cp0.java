package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: Cp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0271Cp0 implements InterfaceC6994r72 {
    public final InterfaceC5434kt N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;

    public C0271Cp0(InterfaceC5434kt interfaceC5434kt) {
        this.N = interfaceC5434kt;
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        int i;
        int readInt;
        do {
            int i2 = this.R;
            InterfaceC5434kt interfaceC5434kt = this.N;
            if (i2 != 0) {
                long X = interfaceC5434kt.X(c1945Ss, Math.min(j, i2));
                if (X == -1) {
                    return -1L;
                }
                this.R -= (int) X;
                return X;
            }
            interfaceC5434kt.r(this.S);
            this.S = 0;
            if ((this.P & 4) != 0) {
                return -1L;
            }
            i = this.Q;
            int t = AbstractC1013Js2.t(interfaceC5434kt);
            this.R = t;
            this.O = t;
            int readByte = interfaceC5434kt.readByte() & 255;
            this.P = interfaceC5434kt.readByte() & 255;
            Logger logger = C0375Dp0.R;
            if (logger.isLoggable(Level.FINE)) {
                C2677Zt c2677Zt = AbstractC5919mp0.a;
                logger.fine(AbstractC5919mp0.a(true, this.Q, this.O, readByte, this.P));
            }
            readInt = interfaceC5434kt.readInt() & Reader.READ_DONE;
            this.Q = readInt;
            if (readByte != 9) {
                throw new IOException(AbstractC8195vw.f(readByte, " != TYPE_CONTINUATION"));
            }
        } while (readInt == i);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.N.f();
    }
}
