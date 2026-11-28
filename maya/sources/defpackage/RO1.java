package defpackage;

/* loaded from: classes.dex */
public final class RO1 {
    public final C2177Uy a;
    public final int b;

    public RO1(C2177Uy c2177Uy, int i) {
        this.a = c2177Uy;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RO1)) {
            return false;
        }
        RO1 ro1 = (RO1) obj;
        return TX2.b(this.a, ro1.a) && this.b == ro1.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ScoredCandidate(candidate=");
        sb.append(this.a);
        sb.append(", tier=");
        switch (this.b) {
            case 1:
                str = "EXACT_TEXT";
                break;
            case 2:
                str = "EXACT_DESC";
                break;
            case 3:
                str = "PREFIX_TEXT";
                break;
            case 4:
                str = "PREFIX_DESC";
                break;
            case 5:
                str = "CONTAINS_TEXT";
                break;
            case 6:
                str = "CONTAINS_DESC";
                break;
            case 7:
                str = "NONE";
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
