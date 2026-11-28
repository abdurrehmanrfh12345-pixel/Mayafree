package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* renamed from: jp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5168jp0 extends AbstractC4668hp0 {
    public final C1414Np0 Q;
    public long R;
    public boolean S;
    public final /* synthetic */ C2872af T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5168jp0(C2872af c2872af, C1414Np0 c1414Np0) {
        super(c2872af);
        this.T = c2872af;
        this.Q = c1414Np0;
        this.R = -1L;
        this.S = true;
    }

    @Override // defpackage.AbstractC4668hp0, defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (!(!this.O)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!this.S) {
            return -1L;
        }
        long j2 = this.R;
        C2872af c2872af = this.T;
        if (j2 == 0 || j2 == -1) {
            if (j2 != -1) {
                ((InterfaceC5434kt) c2872af.d).C();
            }
            try {
                this.R = ((InterfaceC5434kt) c2872af.d).o0();
                String obj = AbstractC1564Pa2.s0(((InterfaceC5434kt) c2872af.d).C()).toString();
                if (this.R < 0 || (obj.length() > 0 && !AbstractC2396Xa2.u(obj, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.R + obj + '\"');
                }
                if (this.R == 0) {
                    this.S = false;
                    AbstractC0999Jp0.b(((C0868Ii1) c2872af.b).W, this.Q, ((T72) c2872af.f).c());
                    c();
                }
                if (!this.S) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long X = super.X(c1945Ss, Math.min(j, this.R));
        if (X != -1) {
            this.R -= X;
            return X;
        }
        ((WE1) c2872af.c).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        c();
        throw protocolException;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.O) {
            return;
        }
        if (this.S) {
            try {
                z = AbstractC1013Js2.u(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                ((WE1) this.T.c).k();
                c();
            }
        }
        this.O = true;
    }
}
