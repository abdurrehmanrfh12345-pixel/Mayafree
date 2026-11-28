package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: Di, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0346Di implements InterfaceC4856iZ1 {
    public final /* synthetic */ int N;
    public final Object O;
    public final Object P;

    public /* synthetic */ C0346Di(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.N) {
            case 0:
                InterfaceC4856iZ1 interfaceC4856iZ1 = (InterfaceC4856iZ1) this.P;
                C0554Fi c0554Fi = (C0554Fi) this.O;
                c0554Fi.i();
                try {
                    interfaceC4856iZ1.close();
                    if (c0554Fi.j()) {
                        throw c0554Fi.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!c0554Fi.j()) {
                        throw e;
                    }
                    throw c0554Fi.k(e);
                } finally {
                    c0554Fi.j();
                }
            default:
                ((OutputStream) this.O).close();
                return;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        switch (this.N) {
            case 0:
                return (C0554Fi) this.O;
            default:
                return (C3655dm2) this.P;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
        switch (this.N) {
            case 0:
                InterfaceC4856iZ1 interfaceC4856iZ1 = (InterfaceC4856iZ1) this.P;
                C0554Fi c0554Fi = (C0554Fi) this.O;
                c0554Fi.i();
                try {
                    interfaceC4856iZ1.flush();
                    if (c0554Fi.j()) {
                        throw c0554Fi.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!c0554Fi.j()) {
                        throw e;
                    }
                    throw c0554Fi.k(e);
                } finally {
                    c0554Fi.j();
                }
            default:
                ((OutputStream) this.O).flush();
                return;
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        switch (this.N) {
            case 0:
                AbstractC6890qi.b(c1945Ss.O, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j <= 0) {
                        return;
                    }
                    FR1 fr1 = c1945Ss.N;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += fr1.c - fr1.b;
                            if (j2 >= j) {
                                j2 = j;
                            } else {
                                fr1 = fr1.f;
                            }
                        }
                    }
                    InterfaceC4856iZ1 interfaceC4856iZ1 = (InterfaceC4856iZ1) this.P;
                    C0554Fi c0554Fi = (C0554Fi) this.O;
                    c0554Fi.i();
                    try {
                        interfaceC4856iZ1.j(c1945Ss, j2);
                        if (c0554Fi.j()) {
                            throw c0554Fi.k(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!c0554Fi.j()) {
                            throw e;
                        }
                        throw c0554Fi.k(e);
                    } finally {
                        c0554Fi.j();
                    }
                }
            default:
                AbstractC6890qi.b(c1945Ss.O, 0L, j);
                while (j > 0) {
                    ((C3655dm2) this.P).f();
                    FR1 fr12 = c1945Ss.N;
                    int min = (int) Math.min(j, fr12.c - fr12.b);
                    ((OutputStream) this.O).write(fr12.a, fr12.b, min);
                    int i = fr12.b + min;
                    fr12.b = i;
                    long j3 = min;
                    j -= j3;
                    c1945Ss.O -= j3;
                    if (i == fr12.c) {
                        c1945Ss.N = fr12.a();
                        IR1.a(fr12);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.N) {
            case 0:
                return "AsyncTimeout.sink(" + ((InterfaceC4856iZ1) this.P) + ')';
            default:
                return "sink(" + ((OutputStream) this.O) + ')';
        }
    }
}
