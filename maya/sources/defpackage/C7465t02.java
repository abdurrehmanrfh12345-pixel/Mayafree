package defpackage;

/* renamed from: t02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7465t02 {
    public final String a;
    public final String b;
    public final String c;

    public C7465t02(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7465t02)) {
            return false;
        }
        C7465t02 c7465t02 = (C7465t02) obj;
        return TX2.b(this.a, c7465t02.a) && TX2.b(this.b, c7465t02.b) && TX2.b(this.c, c7465t02.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Have(name=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", updated=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
