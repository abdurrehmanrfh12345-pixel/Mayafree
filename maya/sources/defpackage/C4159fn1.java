package defpackage;

/* renamed from: fn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4159fn1 {
    public final String a;
    public final String b;
    public final String c;

    public C4159fn1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str3;
        this.c = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4159fn1)) {
            return false;
        }
        C4159fn1 c4159fn1 = (C4159fn1) obj;
        return TX2.b(this.a, c4159fn1.a) && "".equals("") && TX2.b(this.b, c4159fn1.b) && TX2.b(this.c, c4159fn1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 961, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpsIdentity(licenseKey=");
        sb.append(this.a);
        sb.append(", email=, userName=");
        sb.append(this.b);
        sb.append(", phone=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
