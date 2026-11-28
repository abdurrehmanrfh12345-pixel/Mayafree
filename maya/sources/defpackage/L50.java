package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes2.dex */
public final class L50 extends AbstractC8124ve0 {
    public final long O;
    public long P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ M50 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L50(M50 m50, InterfaceC6994r72 interfaceC6994r72, long j) {
        super(interfaceC6994r72);
        this.T = m50;
        this.O = j;
        this.Q = true;
        if (j == 0) {
            c(null);
        }
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        if (!(!this.S)) {
            throw new IllegalStateException("closed".toString());
        }
        try {
            long X = this.N.X(c1945Ss, j);
            if (this.Q) {
                this.Q = false;
                ((C3841eW2) this.T.e).getClass();
            }
            if (X == -1) {
                c(null);
                return -1L;
            }
            long j2 = this.P + X;
            long j3 = this.O;
            if (j3 == -1 || j2 <= j3) {
                this.P = j2;
                if (j2 == j3) {
                    c(null);
                }
                return X;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw c(e);
        }
    }

    public final IOException c(IOException iOException) {
        if (this.R) {
            return iOException;
        }
        this.R = true;
        M50 m50 = this.T;
        if (iOException == null && this.Q) {
            this.Q = false;
            ((C3841eW2) m50.e).getClass();
        }
        return m50.a(true, false, iOException);
    }

    @Override // defpackage.AbstractC8124ve0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.S) {
            return;
        }
        this.S = true;
        try {
            super.close();
            c(null);
        } catch (IOException e) {
            throw c(e);
        }
    }
}
