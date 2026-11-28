package defpackage;

/* loaded from: classes.dex */
public final class DP1 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;

    public DP1(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("TOPIC: ");
        sb.append(this.a);
        sb.append("\nLENGTH: ");
        int i = this.c;
        sb.append(i);
        sb.append(" minutes (~");
        sb.append(BU2.l(i, 1, 30) * 140);
        sb.append(" spoken words)\n");
        String str = this.b;
        if (!AbstractC2396Xa2.p(str)) {
            sb.append("AUDIENCE / STYLE: ");
            sb.append(str);
            sb.append('\n');
        }
        String str2 = this.d;
        if (!AbstractC2396Xa2.p(str2)) {
            sb.append("TONE: ");
            sb.append(str2);
            sb.append('\n');
        }
        sb.append("LANGUAGE: ");
        sb.append(this.e);
        sb.append('\n');
        String str3 = this.f;
        if (!AbstractC2396Xa2.p(str3)) {
            sb.append("ALSO ASKED FOR: ");
            sb.append(str3);
            sb.append('\n');
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DP1)) {
            return false;
        }
        DP1 dp1 = (DP1) obj;
        return TX2.b(this.a, dp1.a) && TX2.b(this.b, dp1.b) && this.c == dp1.c && TX2.b(this.d, dp1.d) && TX2.b(this.e, dp1.e) && TX2.b(this.f, dp1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScriptBrief(topic=");
        sb.append(this.a);
        sb.append(", audience=");
        sb.append(this.b);
        sb.append(", minutes=");
        sb.append(this.c);
        sb.append(", tone=");
        sb.append(this.d);
        sb.append(", language=");
        sb.append(this.e);
        sb.append(", extra=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
