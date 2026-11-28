package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* renamed from: oW, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6342oW implements F62 {
    public final InterfaceC6092nW a;
    public F62 b;

    public C6342oW(InterfaceC6092nW interfaceC6092nW) {
        this.a = interfaceC6092nW;
    }

    @Override // defpackage.F62
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // defpackage.F62
    public final String b(SSLSocket sSLSocket) {
        F62 e = e(sSLSocket);
        if (e != null) {
            return e.b(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.F62
    public final boolean c() {
        return true;
    }

    @Override // defpackage.F62
    public final void d(SSLSocket sSLSocket, String str, List list) {
        F62 e = e(sSLSocket);
        if (e != null) {
            e.d(sSLSocket, str, list);
        }
    }

    public final synchronized F62 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.c(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
