package defpackage;

/* renamed from: ke2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5377ke2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public C5377ke2(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5377ke2)) {
            return false;
        }
        C5377ke2 c5377ke2 = (C5377ke2) obj;
        return TX2.b(this.a, c5377ke2.a) && TX2.b(this.b, c5377ke2.b) && TX2.b(this.c, c5377ke2.c) && TX2.b(this.d, c5377ke2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SymbolHit(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", exchange=");
        sb.append(this.c);
        sb.append(", type=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
