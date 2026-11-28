package defpackage;

/* renamed from: Ul2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2128Ul2 {
    public final String a;
    public final int b;
    public final String c;

    public C2128Ul2(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2128Ul2)) {
            return false;
        }
        C2128Ul2 c2128Ul2 = (C2128Ul2) obj;
        return TX2.b(this.a, c2128Ul2.a) && this.b == c2128Ul2.b && TX2.b(this.c, c2128Ul2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Entry(name=");
        sb.append(this.a);
        sb.append(", reason=");
        switch (this.b) {
            case 1:
                str = "SAFETY";
                break;
            case 2:
                str = "STOP_VERB";
                break;
            case 3:
                str = "PERSONA";
                break;
            case 4:
                str = "MULTILINE";
                break;
            case 5:
                str = "COMPOSABLE";
                break;
            case 6:
                str = "DAILY";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
