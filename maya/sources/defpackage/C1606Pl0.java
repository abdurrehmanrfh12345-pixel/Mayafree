package defpackage;

/* renamed from: Pl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1606Pl0 {
    public final String a;
    public final String b;
    public final String c;

    public C1606Pl0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1606Pl0)) {
            return false;
        }
        C1606Pl0 c1606Pl0 = (C1606Pl0) obj;
        return TX2.b(this.a, c1606Pl0.a) && TX2.b(this.b, c1606Pl0.b) && TX2.b(this.c, c1606Pl0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GzTile(game=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", sub=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
