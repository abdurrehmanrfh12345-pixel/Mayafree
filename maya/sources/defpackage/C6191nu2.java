package defpackage;

/* renamed from: nu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6191nu2 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public C6191nu2(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6191nu2)) {
            return false;
        }
        C6191nu2 c6191nu2 = (C6191nu2) obj;
        return TX2.b(this.a, c6191nu2.a) && this.b == c6191nu2.b && this.c == c6191nu2.c && TX2.b(this.d, c6191nu2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vibe(emoji=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", sub=");
        sb.append(this.c);
        sb.append(", command=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
