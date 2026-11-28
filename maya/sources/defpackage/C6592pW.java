package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* renamed from: pW, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6592pW implements InterfaceC4856iZ1 {
    public final /* synthetic */ int N = 0;
    public boolean O;
    public final Object P;
    public final Object Q;

    public C6592pW(C1945Ss c1945Ss, Deflater deflater) {
        this.P = new OE1(c1945Ss);
        this.Q = deflater;
    }

    public void c(boolean z) {
        FR1 V;
        int deflate;
        InterfaceC5183jt interfaceC5183jt = (InterfaceC5183jt) this.P;
        C1945Ss e = interfaceC5183jt.e();
        while (true) {
            V = e.V(1);
            Deflater deflater = (Deflater) this.Q;
            byte[] bArr = V.a;
            if (z) {
                try {
                    int i = V.c;
                    deflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e2) {
                    throw new IOException("Deflater already closed", e2);
                }
            } else {
                int i2 = V.c;
                deflate = deflater.deflate(bArr, i2, 8192 - i2);
            }
            if (deflate > 0) {
                V.c += deflate;
                e.O += deflate;
                interfaceC5183jt.U();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (V.b == V.c) {
            e.N = V.a();
            IR1.a(V);
        }
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.N) {
            case 0:
                Deflater deflater = (Deflater) this.Q;
                if (this.O) {
                    return;
                }
                try {
                    deflater.finish();
                    c(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((InterfaceC5183jt) this.P).close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.O = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                if (this.O) {
                    return;
                }
                this.O = true;
                C2872af c2872af = (C2872af) this.Q;
                c2872af.getClass();
                C8374we0 c8374we0 = (C8374we0) this.P;
                C3655dm2 c3655dm2 = c8374we0.e;
                c8374we0.e = C3655dm2.d;
                c3655dm2.a();
                c3655dm2.b();
                c2872af.a = 3;
                return;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        switch (this.N) {
            case 0:
                return ((InterfaceC5183jt) this.P).f();
            default:
                return (C8374we0) this.P;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
        switch (this.N) {
            case 0:
                c(true);
                ((InterfaceC5183jt) this.P).flush();
                return;
            default:
                if (this.O) {
                    return;
                }
                ((InterfaceC5183jt) ((C2872af) this.Q).e).flush();
                return;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        switch (this.N) {
            case 0:
                AbstractC6890qi.b(c1945Ss.O, 0L, j);
                while (j > 0) {
                    FR1 fr1 = c1945Ss.N;
                    int min = (int) Math.min(j, fr1.c - fr1.b);
                    ((Deflater) this.Q).setInput(fr1.a, fr1.b, min);
                    c(false);
                    long j2 = min;
                    c1945Ss.O -= j2;
                    int i = fr1.b + min;
                    fr1.b = i;
                    if (i == fr1.c) {
                        c1945Ss.N = fr1.a();
                        IR1.a(fr1);
                    }
                    j -= j2;
                }
                return;
            default:
                if (!(!this.O)) {
                    throw new IllegalStateException("closed".toString());
                }
                AbstractC1013Js2.c(c1945Ss.O, 0L, j);
                ((InterfaceC5183jt) ((C2872af) this.Q).e).j(c1945Ss, j);
                return;
        }
    }

    public String toString() {
        switch (this.N) {
            case 0:
                return "DeflaterSink(" + ((InterfaceC5183jt) this.P) + ')';
            default:
                return super.toString();
        }
    }

    public C6592pW(C2872af c2872af) {
        this.Q = c2872af;
        this.P = new C8374we0(((InterfaceC5183jt) c2872af.e).f());
    }
}
