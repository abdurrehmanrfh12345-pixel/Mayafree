package defpackage;

/* renamed from: gH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4280gH {
    public final String a;
    public final String b;
    public final String c;

    public C4280gH(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4280gH)) {
            return false;
        }
        C4280gH c4280gH = (C4280gH) obj;
        return TX2.b(this.a, c4280gH.a) && TX2.b(this.b, c4280gH.b) && TX2.b(this.c, c4280gH.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Puzzle(id=");
        sb.append(this.a);
        sb.append(", fen=");
        sb.append(this.b);
        sb.append(", solution=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
