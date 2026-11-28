package defpackage;

/* renamed from: Wj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2325Wj extends DU2 {
    public final int a;

    public C2325Wj(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2325Wj) && this.a == ((C2325Wj) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Fallback(why=");
        switch (this.a) {
            case 1:
                str = "OFFLINE";
                break;
            case 2:
                str = "NO_MODEL";
                break;
            case 3:
                str = "TIMEOUT";
                break;
            case 4:
                str = "FAILED";
                break;
            case 5:
                str = "EMPTY";
                break;
            case 6:
                str = "REFUSED";
                break;
            case 7:
                str = "UNSAFE";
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
