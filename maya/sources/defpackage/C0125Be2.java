package defpackage;

/* renamed from: Be2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0125Be2 {
    public final int a;
    public final int b;
    public final int c;

    public C0125Be2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0125Be2)) {
            return false;
        }
        C0125Be2 c0125Be2 = (C0125Be2) obj;
        return this.a == c0125Be2.a && this.b == c0125Be2.b && this.c == c0125Be2.c;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Token(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", kind=");
        switch (this.c) {
            case 1:
                str = "KEYWORD";
                break;
            case 2:
                str = "TYPE";
                break;
            case 3:
                str = "STRING";
                break;
            case 4:
                str = "NUMBER";
                break;
            case 5:
                str = "COMMENT";
                break;
            case 6:
                str = "TAG";
                break;
            case 7:
                str = "ATTR";
                break;
            case 8:
                str = "HEADING";
                break;
            case 9:
                str = "CODE";
                break;
            case 10:
                str = "PUNCT";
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
