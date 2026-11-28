package defpackage;

/* loaded from: classes.dex */
public final class FC2 extends GC2 {
    public final int a;
    public final String b;

    public FC2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FC2)) {
            return false;
        }
        FC2 fc2 = (FC2) obj;
        return this.a == fc2.a && TX2.b(this.b, fc2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        switch (this.a) {
            case 1:
                str = "NO_SERVICE";
                break;
            case 2:
                str = "NOT_INSTALLED";
                break;
            case 3:
                str = "SCREEN_LOCKED";
                break;
            case 4:
                str = "CHAT_NOT_FOUND";
                break;
            case 5:
                str = "NO_MESSAGES";
                break;
            case 6:
                str = "NO_MATCH";
                break;
            case 7:
                str = "NOT_MINE";
                break;
            case 8:
                str = "UNKNOWN_SIDE";
                break;
            case 9:
                str = "TOO_MANY";
                break;
            case 10:
                str = "SELECT_FAILED";
                break;
            case 11:
                str = "DIALOG_MISSING";
                break;
            case 12:
                str = "WINDOW_EXPIRED";
                break;
            case TYPE_UINT32_VALUE:
                str = "NOT_CONFIRMED_GONE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }

    public /* synthetic */ FC2(int i) {
        this(i, "");
    }
}
