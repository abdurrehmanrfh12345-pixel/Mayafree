package defpackage;

/* renamed from: yD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8765yD {
    public final int a;
    public final EnumC0636Gc1 b;
    public final int c;
    public final String d;
    public final String e;

    public C8765yD(int i, EnumC0636Gc1 enumC0636Gc1, int i2, String str, String str2) {
        this.a = i;
        this.b = enumC0636Gc1;
        this.c = i2;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8765yD)) {
            return false;
        }
        C8765yD c8765yD = (C8765yD) obj;
        return this.a == c8765yD.a && this.b == c8765yD.b && this.c == c8765yD.c && TX2.b(this.d, c8765yD.d) && TX2.b(this.e, c8765yD.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(IB0.d(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoachNote(ply=");
        sb.append(this.a);
        sb.append(", cls=");
        sb.append(this.b);
        sb.append(", lossCp=");
        sb.append(this.c);
        sb.append(", better=");
        sb.append(this.d);
        sb.append(", betterUci=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
