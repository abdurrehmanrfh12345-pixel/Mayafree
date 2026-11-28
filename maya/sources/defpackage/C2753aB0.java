package defpackage;

/* renamed from: aB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2753aB0 {
    public final int a;
    public final int b;
    public final String c;

    public C2753aB0(int i, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2753aB0)) {
            return false;
        }
        C2753aB0 c2753aB0 = (C2753aB0) obj;
        return this.a == c2753aB0.a && this.b == c2753aB0.b && TX2.b(this.c, c2753aB0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3637di0.i(this.b, AbstractC8195vw.C(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Advice(outcome=");
        switch (this.a) {
            case 1:
                str = "OK";
                break;
            case 2:
                str = "WRONG_TEXT";
                break;
            case 3:
                str = "REJECTED";
                break;
            case 4:
                str = "NOT_ALLOWED";
                break;
            case 5:
                str = "NO_INTERNET";
                break;
            case 6:
                str = "BUSY";
                break;
            case 7:
                str = "UNKNOWN";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", tone=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "WAIT" : "BAD" : "GOOD");
        sb.append(", message=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
