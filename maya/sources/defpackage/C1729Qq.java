package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* renamed from: Qq, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1729Qq implements F62 {
    public static final C1625Pq a = new Object();

    @Override // defpackage.F62
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.F62
    public final String b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : TX2.b(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.F62
    public final boolean c() {
        boolean z = C1521Oq.d;
        return C1521Oq.d;
    }

    @Override // defpackage.F62
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C6948qw1 c6948qw1 = C6948qw1.a;
            parameters.setApplicationProtocols((String[]) C2566Yr0.n(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
