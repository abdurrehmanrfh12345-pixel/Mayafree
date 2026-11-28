package defpackage;

/* renamed from: qD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6767qD0 {
    public final String a;
    public final String b;

    public C6767qD0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        String str = this.b;
        boolean p = AbstractC2396Xa2.p(str);
        String str2 = this.a;
        return p ? AbstractC5894mj.j(str2, ", written in its own script") : str.equalsIgnoreCase("Latin") ? str2 : AbstractC2396Xa2.o(str2, "Urdu") ? AbstractC5894mj.j(str2, ", written in the Urdu (Perso-Arabic, Nastaliq) script") : AbstractC2628Zg2.l(str2, ", written in the ", str, " script");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6767qD0)) {
            return false;
        }
        C6767qD0 c6767qD0 = (C6767qD0) obj;
        return TX2.b(this.a, c6767qD0.a) && TX2.b(this.b, c6767qD0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(name=");
        sb.append(this.a);
        sb.append(", script=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
