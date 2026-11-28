package defpackage;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* renamed from: aC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2756aC {
    public static final C2756aC c = new C2756aC(SK.t0(new ArrayList()), null);
    public final Set a;
    public final AbstractC4606hZ2 b;

    public C2756aC(Set set, AbstractC4606hZ2 abstractC4606hZ2) {
        this.a = set;
        this.b = abstractC4606hZ2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0050, code lost:
    
        if (r16.charAt(r14 - 1) == '.') goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if (defpackage.AbstractC1564Pa2.P(r16, '.', r14 - 1, 4) == (-1)) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x000e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, InterfaceC0439Ef0 interfaceC0439Ef0) {
        Set set = this.a;
        List list = H30.N;
        List<ZB> list2 = list;
        for (Object obj : set) {
            ZB zb = (ZB) obj;
            String str2 = zb.a;
            boolean z = false;
            if (AbstractC2396Xa2.u(str2, "**.", false)) {
                int length = str2.length() - 3;
                int length2 = str.length() - length;
                if (AbstractC2396Xa2.q(str.length() - length, 3, length, str, zb.a, false)) {
                    if (length2 != 0) {
                    }
                    z = true;
                }
                if (z) {
                    if (list2.isEmpty()) {
                        list2 = new ArrayList();
                    }
                    AbstractC1416Np2.f(list2).add(obj);
                }
            } else {
                if (AbstractC2396Xa2.u(str2, "*.", false)) {
                    int length3 = str2.length() - 1;
                    int length4 = str.length() - length3;
                    if (AbstractC2396Xa2.q(str.length() - length3, 1, length3, str, zb.a, false)) {
                    }
                } else {
                    z = str.equals(str2);
                }
                if (z) {
                }
            }
        }
        if (list2.isEmpty()) {
            return;
        }
        List<X509Certificate> list3 = (List) interfaceC0439Ef0.a();
        for (X509Certificate x509Certificate : list3) {
            C2677Zt c2677Zt = null;
            C2677Zt c2677Zt2 = null;
            for (ZB zb2 : list2) {
                String str3 = zb2.b;
                boolean b = TX2.b(str3, "sha256");
                C2677Zt c2677Zt3 = zb2.c;
                if (b) {
                    if (c2677Zt == null) {
                        c2677Zt = C1779Rc1.F(x509Certificate.getPublicKey().getEncoded()).c("SHA-256");
                    }
                    if (TX2.b(c2677Zt3, c2677Zt)) {
                        return;
                    }
                } else {
                    if (!TX2.b(str3, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + zb2.b);
                    }
                    if (c2677Zt2 == null) {
                        c2677Zt2 = C1779Rc1.F(x509Certificate.getPublicKey().getEncoded()).c("SHA-1");
                    }
                    if (TX2.b(c2677Zt3, c2677Zt2)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list3) {
            sb.append("\n    ");
            sb.append(AbstractC4857iZ2.b(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (ZB zb3 : list2) {
            sb.append("\n    ");
            sb.append(zb3);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2756aC) {
            C2756aC c2756aC = (C2756aC) obj;
            if (TX2.b(c2756aC.a, this.a) && TX2.b(c2756aC.b, this.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() + 1517) * 41;
        AbstractC4606hZ2 abstractC4606hZ2 = this.b;
        return hashCode + (abstractC4606hZ2 != null ? abstractC4606hZ2.hashCode() : 0);
    }
}
