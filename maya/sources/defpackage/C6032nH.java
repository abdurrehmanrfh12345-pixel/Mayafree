package defpackage;

/* renamed from: nH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6032nH extends AbstractC6532pH {
    public final int a;

    public C6032nH(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6032nH) && this.a == ((C6032nH) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("NotRight(why=");
        switch (this.a) {
            case 1:
                str = "ILLEGAL";
                break;
            case 2:
                str = "WRONG_PIECE";
                break;
            case 3:
                str = "NOT_THIS_MOVE";
                break;
            case 4:
                str = "NOT_CHECK";
                break;
            case 5:
                str = "NOT_MATE";
                break;
            case 6:
                str = "STALEMATE";
                break;
            case 7:
                str = "STILL_ATTACKED";
                break;
            case 8:
                str = "WRONG_SQUARE";
                break;
            case 9:
                str = "WRONG_KIND";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
