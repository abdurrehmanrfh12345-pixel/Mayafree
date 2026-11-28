package defpackage;

/* loaded from: classes.dex */
public final class K02 {
    public final boolean a;
    public final int b;
    public final String c;

    public K02(String str, int i, boolean z) {
        this.a = z;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K02)) {
            return false;
        }
        K02 k02 = (K02) obj;
        return this.a == k02.a && this.b == k02.b && TX2.b(this.c, k02.c);
    }

    public final int hashCode() {
        int i = AbstractC3637di0.i(this.b, Boolean.hashCode(this.a) * 31, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(sleep=");
        sb.append(this.a);
        sb.append(", why=");
        switch (this.b) {
            case 1:
                str = "ASKED";
                break;
            case 2:
                str = "TYPED";
                break;
            case 3:
                str = "ASKED_EARLIER";
                break;
            case 4:
                str = "ANSWERED_HER";
                break;
            case 5:
                str = "APP_ENDING";
                break;
            case 6:
                str = "WEAK_ONLY";
                break;
            case 7:
                str = "OTHER_WORDS";
                break;
            case 8:
                str = "NO_WORDS";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", words=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
