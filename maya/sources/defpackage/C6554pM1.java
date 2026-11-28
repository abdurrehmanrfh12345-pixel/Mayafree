package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* renamed from: pM1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6554pM1 {
    public final W2 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public C6554pM1(W2 w2, Proxy proxy, InetSocketAddress inetSocketAddress) {
        this.a = w2;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6554pM1) {
            C6554pM1 c6554pM1 = (C6554pM1) obj;
            if (TX2.b(c6554pM1.a, this.a) && TX2.b(c6554pM1.b, this.b) && TX2.b(c6554pM1.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
