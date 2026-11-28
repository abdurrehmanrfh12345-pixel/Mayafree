package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes2.dex */
public final class W2 {
    public final C3841eW2 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final C2756aC e;
    public final C0767Hj0 f;
    public final Proxy g;
    public final ProxySelector h;
    public final C1414Np0 i;
    public final List j;
    public final List k;

    public W2(String str, int i, C3841eW2 c3841eW2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C2756aC c2756aC, C0767Hj0 c0767Hj0, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        this.a = c3841eW2;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = c2756aC;
        this.f = c0767Hj0;
        this.g = proxy;
        this.h = proxySelector;
        C1207Lp0 c1207Lp0 = new C1207Lp0();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            c1207Lp0.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            c1207Lp0.a = "https";
        }
        String e = AbstractC3583dU2.e(C1310Mp0.F(str, 0, 0, false, 7));
        if (e == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        c1207Lp0.d = e;
        if (1 > i || i >= 65536) {
            throw new IllegalArgumentException(AbstractC4244g8.j("unexpected port: ", i).toString());
        }
        c1207Lp0.e = i;
        this.i = c1207Lp0.a();
        this.j = AbstractC1013Js2.x(list);
        this.k = AbstractC1013Js2.x(list2);
    }

    public final boolean a(W2 w2) {
        return TX2.b(this.a, w2.a) && TX2.b(this.f, w2.f) && TX2.b(this.j, w2.j) && TX2.b(this.k, w2.k) && TX2.b(this.h, w2.h) && TX2.b(this.g, w2.g) && TX2.b(this.c, w2.c) && TX2.b(this.d, w2.d) && TX2.b(this.e, w2.e) && this.i.e == w2.i.e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof W2) {
            W2 w2 = (W2) obj;
            if (TX2.b(this.i, w2.i) && a(w2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + AbstractC8232w42.d(this.k, AbstractC8232w42.d(this.j, (this.f.hashCode() + ((this.a.hashCode() + AbstractC2628Zg2.i(527, this.i.i, 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        C1414Np0 c1414Np0 = this.i;
        sb.append(c1414Np0.d);
        sb.append(':');
        sb.append(c1414Np0.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        return AT0.j(sb, str, '}');
    }
}
