package defpackage;

/* renamed from: lF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5527lF2 {
    public String a;
    public int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5527lF2)) {
            return false;
        }
        C5527lF2 c5527lF2 = (C5527lF2) obj;
        return TX2.b(this.a, c5527lF2.a) && this.b == c5527lF2.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("IdAndState(id=");
        sb.append(this.a);
        sb.append(", state=");
        switch (this.b) {
            case 1:
                str = "ENQUEUED";
                break;
            case 2:
                str = "RUNNING";
                break;
            case 3:
                str = "SUCCEEDED";
                break;
            case 4:
                str = "FAILED";
                break;
            case 5:
                str = "BLOCKED";
                break;
            case 6:
                str = "CANCELLED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }
}
