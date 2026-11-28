package defpackage;

/* renamed from: o82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6249o82 extends AbstractC6998r82 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C6249o82(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6249o82)) {
            return false;
        }
        C6249o82 c6249o82 = (C6249o82) obj;
        return this.a == c6249o82.a && this.b == c6249o82.b && this.c == c6249o82.c && this.d == c6249o82.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, IB0.d(this.b, AbstractC8195vw.C(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Illegal(reason=");
        switch (this.a) {
            case 1:
                str = "NO_PIECE_THERE";
                break;
            case 2:
                str = "NOT_YOUR_PIECE";
                break;
            case 3:
                str = "CANNOT_REACH";
                break;
            case 4:
                str = "KING_IN_CHECK";
                break;
            case 5:
                str = "NO_SUCH_MOVE";
                break;
            case 6:
                str = "CASTLING_NOT_ALLOWED";
                break;
            case 7:
                str = "GAME_OVER";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", pieceType=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", to=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }

    public /* synthetic */ C6249o82(int i, int i2, int i3) {
        this(i, (i3 & 2) != 0 ? 0 : i2, -1, -1);
    }
}
