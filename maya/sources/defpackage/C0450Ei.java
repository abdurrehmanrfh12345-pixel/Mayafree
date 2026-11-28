package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* renamed from: Ei, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0450Ei implements InterfaceC6994r72 {
    public final /* synthetic */ int N;
    public final Object O;
    public final Object P;

    public /* synthetic */ C0450Ei(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r7 != false) goto L29;
     */
    @Override // defpackage.InterfaceC6994r72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long X(C1945Ss c1945Ss, long j) {
        boolean z;
        Object obj = this.O;
        Object obj2 = this.P;
        switch (this.N) {
            case 0:
                InterfaceC6994r72 interfaceC6994r72 = (InterfaceC6994r72) obj2;
                C0554Fi c0554Fi = (C0554Fi) obj;
                c0554Fi.i();
                try {
                    long X = interfaceC6994r72.X(c1945Ss, j);
                    if (c0554Fi.j()) {
                        throw c0554Fi.k(null);
                    }
                    return X;
                } catch (IOException e) {
                    if (c0554Fi.j()) {
                        throw c0554Fi.k(e);
                    }
                    throw e;
                } finally {
                    c0554Fi.j();
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
                }
                boolean z2 = true;
                try {
                    ((C3655dm2) obj2).f();
                    FR1 V = c1945Ss.V(1);
                    int read = ((InputStream) obj).read(V.a, V.c, (int) Math.min(j, 8192 - V.c));
                    if (read == -1) {
                        if (V.b == V.c) {
                            c1945Ss.N = V.a();
                            IR1.a(V);
                        }
                        return -1L;
                    }
                    V.c += read;
                    long j2 = read;
                    c1945Ss.O += j2;
                    return j2;
                } catch (AssertionError e2) {
                    Logger logger = AbstractC1907Si1.a;
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        if (message == null) {
                            z = false;
                            break;
                        } else {
                            z = AbstractC1564Pa2.x(message, "getsockname failed", false);
                            break;
                        }
                    }
                    z2 = false;
                    if (z2) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.N) {
            case 0:
                InterfaceC6994r72 interfaceC6994r72 = (InterfaceC6994r72) this.P;
                C0554Fi c0554Fi = (C0554Fi) this.O;
                c0554Fi.i();
                try {
                    interfaceC6994r72.close();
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
                ((InputStream) this.O).close();
                return;
        }
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        switch (this.N) {
            case 0:
                return (C0554Fi) this.O;
            default:
                return (C3655dm2) this.P;
        }
    }

    public final String toString() {
        switch (this.N) {
            case 0:
                return "AsyncTimeout.source(" + ((InterfaceC6994r72) this.P) + ')';
            default:
                return "source(" + ((InputStream) this.O) + ')';
        }
    }
}
