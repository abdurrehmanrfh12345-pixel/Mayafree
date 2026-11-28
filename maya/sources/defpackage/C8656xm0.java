package defpackage;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* renamed from: xm0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8656xm0 {
    public final EnumC5158jm2 a;
    public final UF b;
    public final List c;
    public final C0021Ae2 d;

    public C8656xm0(EnumC5158jm2 enumC5158jm2, UF uf, List list, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = enumC5158jm2;
        this.b = uf;
        this.c = list;
        this.d = new C0021Ae2(new D4(interfaceC0439Ef0, 5));
    }

    public final List a() {
        return (List) this.d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8656xm0) {
            C8656xm0 c8656xm0 = (C8656xm0) obj;
            if (c8656xm0.a == this.a && TX2.b(c8656xm0.b, this.b) && TX2.b(c8656xm0.a(), a()) && TX2.b(c8656xm0.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((a().hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        List<Certificate> a = a();
        ArrayList arrayList = new ArrayList(UK.t(a, 10));
        for (Certificate certificate : a) {
            arrayList.add(certificate instanceof X509Certificate ? ((X509Certificate) certificate).getSubjectDN().toString() : certificate.getType());
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.a);
        sb.append(" cipherSuite=");
        sb.append(this.b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.c;
        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
        for (Certificate certificate2 : list) {
            arrayList2.add(certificate2 instanceof X509Certificate ? ((X509Certificate) certificate2).getSubjectDN().toString() : certificate2.getType());
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
