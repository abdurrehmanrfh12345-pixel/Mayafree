package defpackage;

/* renamed from: Ty1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2075Ty1 extends MS2 {
    public final String b;
    public final int c;
    public final String d;
    public final int e;

    public C2075Ty1(int i, int i2, String str, String str2) {
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2075Ty1)) {
            return false;
        }
        C2075Ty1 c2075Ty1 = (C2075Ty1) obj;
        return TX2.b(this.b, c2075Ty1.b) && this.c == c2075Ty1.c && TX2.b(this.d, c2075Ty1.d) && this.e == c2075Ty1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC2628Zg2.i(IB0.d(this.c, this.b.hashCode() * 31, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomRolled(room=");
        sb.append(this.b);
        sb.append(", seq=");
        sb.append(this.c);
        sb.append(", seat=");
        sb.append(this.d);
        sb.append(", value=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
