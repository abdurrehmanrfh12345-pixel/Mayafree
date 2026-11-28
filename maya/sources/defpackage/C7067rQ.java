package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* renamed from: rQ, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7067rQ implements InterfaceC6092nW {
    @Override // defpackage.InterfaceC6092nW
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = C6818qQ.d;
        return AbstractC6318oQ.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [F62, java.lang.Object] */
    @Override // defpackage.InterfaceC6092nW
    public final F62 c(SSLSocket sSLSocket) {
        return new Object();
    }
}
