package defpackage;

/* renamed from: Vh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2216Vh2 {
    public final String a;
    public final String b;
    public final int c;

    public C2216Vh2(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2216Vh2)) {
            return false;
        }
        C2216Vh2 c2216Vh2 = (C2216Vh2) obj;
        return TX2.b(this.a, c2216Vh2.a) && TX2.b(this.b, c2216Vh2.b) && this.c == c2216Vh2.c;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Advice(message=");
        sb.append(this.a);
        sb.append(", button=");
        sb.append(this.b);
        sb.append(", cure=");
        switch (this.c) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "ASK";
                break;
            case 3:
                str = "APP_SETTINGS";
                break;
            case 4:
                str = "GET_TERMUX";
                break;
            case 5:
                str = "DOWNLOAD_TERMUX";
                break;
            case 6:
                str = "REMOVE_TERMUX";
                break;
            case 7:
                str = "TEST";
                break;
            case 8:
                str = "PASTE_LINE";
                break;
            case 9:
                str = "OPEN_TERMUX";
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
