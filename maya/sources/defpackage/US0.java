package defpackage;

/* loaded from: classes.dex */
public final class US0 extends AbstractC2825aT0 {
    public final String a;
    public final int b;
    public final String c;

    public US0(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof US0)) {
            return false;
        }
        US0 us0 = (US0) obj;
        return TX2.b(this.a, us0.a) && this.b == us0.b && TX2.b(this.c, us0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(game=");
        sb.append(this.a);
        sb.append(", why=");
        switch (this.b) {
            case 1:
                str = "UNSUPPORTED";
                break;
            case 2:
                str = "GAME";
                break;
            case 3:
                str = "IN_ROOM";
                break;
            case 4:
                str = "OFFLINE";
                break;
            case 5:
                str = "NO_ANSWER";
                break;
            case 6:
                str = "DROPPED";
                break;
            case 7:
                str = "RATE_LIMITED";
                break;
            case 8:
                str = "LICENCE";
                break;
            case 9:
                str = "REFUSED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }

    public /* synthetic */ US0(String str, int i) {
        this(str, i, "");
    }
}
