package defpackage;

import android.net.Network;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* renamed from: ao0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2909ao0 {
    public static final C5744m71 d;
    public final C0868Ii1 a;
    public volatile InterfaceC0439Ef0 b;
    public volatile C1727Qp1 c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json");
    }

    public C2909ao0() {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c0764Hi1.b(2500L, timeUnit);
        c0764Hi1.d(2500L, timeUnit);
        c0764Hi1.e(2500L, timeUnit);
        this.a = new C0868Ii1(c0764Hi1);
    }

    public final C0868Ii1 a(Network network) {
        if (network == null) {
            return this.a;
        }
        C1727Qp1 c1727Qp1 = this.c;
        if (c1727Qp1 != null) {
            Network network2 = (Network) c1727Qp1.N;
            C0868Ii1 c0868Ii1 = (C0868Ii1) c1727Qp1.O;
            if (TX2.b(network2, network)) {
                return c0868Ii1;
            }
        }
        C0764Hi1 a = this.a.a();
        SocketFactory socketFactory = network.getSocketFactory();
        if (socketFactory instanceof SSLSocketFactory) {
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
        }
        if (!socketFactory.equals(a.o)) {
            a.C = null;
        }
        a.o = socketFactory;
        C0868Ii1 c0868Ii12 = new C0868Ii1(a);
        this.c = new C1727Qp1(network, c0868Ii12);
        return c0868Ii12;
    }

    public final C8155vm b(InterfaceC0439Ef0 interfaceC0439Ef0) {
        try {
            PJ1 pj1 = (PJ1) interfaceC0439Ef0.a();
            InterfaceC0439Ef0 interfaceC0439Ef02 = this.b;
            JK1 f = a(interfaceC0439Ef02 != null ? (Network) interfaceC0439Ef02.a() : null).b(pj1).f();
            try {
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                C8155vm c8155vm = AbstractC2396Xa2.p(y) ? null : new C8155vm(f.Q, new JSONObject(y));
                PZ2.s(f, null);
                return c8155vm;
            } finally {
            }
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public final C8155vm c(String str, String str2, String str3, JSONObject jSONObject) {
        String c = SJ2.c(str);
        if (c == null) {
            return null;
        }
        return b(new C1461Ob(this, c, str2, str3, jSONObject));
    }
}
