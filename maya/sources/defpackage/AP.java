package defpackage;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes2.dex */
public final class AP {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public AP(List list) {
        this.a = list;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [yP, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String[], java.io.Serializable] */
    public final C9063zP a(SSLSocket sSLSocket) {
        C9063zP c9063zP;
        int i;
        boolean z;
        int i2 = this.b;
        List list = this.a;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                c9063zP = null;
                break;
            }
            c9063zP = (C9063zP) list.get(i2);
            if (c9063zP.b(sSLSocket)) {
                this.b = i2 + 1;
                break;
            }
            i2++;
        }
        if (c9063zP == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i3 = this.b;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((C9063zP) list.get(i3)).b(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.c = z;
        boolean z2 = this.d;
        String[] strArr = c9063zP.c;
        String[] p = strArr != null ? AbstractC1013Js2.p(sSLSocket.getEnabledCipherSuites(), strArr, UF.c) : sSLSocket.getEnabledCipherSuites();
        ?? r6 = c9063zP.d;
        String[] p2 = r6 != 0 ? AbstractC1013Js2.p(sSLSocket.getEnabledProtocols(), r6, C1891Se1.b) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C6108na c6108na = UF.c;
        byte[] bArr = AbstractC1013Js2.a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (c6108na.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            String str = supportedCipherSuites[i];
            p = (String[]) Arrays.copyOf(p, p.length + 1);
            p[p.length - 1] = str;
        }
        ?? obj = new Object();
        obj.a = c9063zP.a;
        obj.c = strArr;
        obj.d = r6;
        obj.b = c9063zP.b;
        obj.c((String[]) Arrays.copyOf(p, p.length));
        obj.f((String[]) Arrays.copyOf(p2, p2.length));
        C9063zP a = obj.a();
        if (a.c() != null) {
            sSLSocket.setEnabledProtocols(a.d);
        }
        if (a.a() != null) {
            sSLSocket.setEnabledCipherSuites(a.c);
        }
        return c9063zP;
    }
}
