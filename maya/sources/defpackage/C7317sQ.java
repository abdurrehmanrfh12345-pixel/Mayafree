package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* renamed from: sQ, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7317sQ implements F62 {
    public static final C7067rQ a = new Object();

    @Override // defpackage.F62
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.F62
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.F62
    public final boolean c() {
        boolean z = C6818qQ.d;
        return C6818qQ.d;
    }

    @Override // defpackage.F62
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            C6948qw1 c6948qw1 = C6948qw1.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C2566Yr0.n(list).toArray(new String[0]));
        }
    }
}
