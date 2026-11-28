package defpackage;

/* renamed from: vt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8184vt0 extends AbstractC8934yt0 {
    public final int a;
    public final String b;

    public C8184vt0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8184vt0)) {
            return false;
        }
        C8184vt0 c8184vt0 = (C8184vt0) obj;
        return this.a == c8184vt0.a && TX2.b(this.b, c8184vt0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(why=");
        switch (this.a) {
            case 1:
                str = "NO_PROVIDER";
                break;
            case 2:
                str = "UNREADABLE";
                break;
            case 3:
                str = "REFUSED";
                break;
            case 4:
                str = "RATE_LIMITED";
                break;
            case 5:
                str = "NETWORK";
                break;
            case 6:
                str = "FAILED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
