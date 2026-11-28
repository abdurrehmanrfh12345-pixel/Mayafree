package defpackage;

/* loaded from: classes2.dex */
public final class ZB {
    public final String a;
    public final String b;
    public final C2677Zt c;

    public ZB(String str, String str2) {
        if ((!AbstractC2396Xa2.u(str, "*.", false) || AbstractC1564Pa2.L(str, "*", 1, false, 4) != -1) && ((!AbstractC2396Xa2.u(str, "**.", false) || AbstractC1564Pa2.L(str, "*", 2, false, 4) != -1) && AbstractC1564Pa2.L(str, "*", 0, false, 6) != -1)) {
            throw new IllegalArgumentException("Unexpected pattern: ".concat(str).toString());
        }
        String e = AbstractC3583dU2.e(str);
        if (e == null) {
            throw new IllegalArgumentException("Invalid pattern: ".concat(str));
        }
        this.a = e;
        if (AbstractC2396Xa2.u(str2, "sha1/", false)) {
            this.b = "sha1";
            C2677Zt p = C1779Rc1.p(str2.substring(5));
            if (p == null) {
                throw new IllegalArgumentException("Invalid pin hash: ".concat(str2));
            }
            this.c = p;
            return;
        }
        if (!AbstractC2396Xa2.u(str2, "sha256/", false)) {
            throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(str2));
        }
        this.b = "sha256";
        C2677Zt p2 = C1779Rc1.p(str2.substring(7));
        if (p2 == null) {
            throw new IllegalArgumentException("Invalid pin hash: ".concat(str2));
        }
        this.c = p2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZB)) {
            return false;
        }
        ZB zb = (ZB) obj;
        return TX2.b(this.a, zb.a) && TX2.b(this.b, zb.b) && TX2.b(this.c, zb.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return this.b + '/' + this.c.a();
    }
}
