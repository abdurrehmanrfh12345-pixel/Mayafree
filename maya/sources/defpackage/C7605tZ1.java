package defpackage;

/* renamed from: tZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7605tZ1 {
    public final boolean a;
    public final String b;
    public final String c;
    public final int d;

    public C7605tZ1(int i, String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7605tZ1)) {
            return false;
        }
        C7605tZ1 c7605tZ1 = (C7605tZ1) obj;
        return this.a == c7605tZ1.a && TX2.b(this.b, c7605tZ1.b) && TX2.b(this.c, c7605tZ1.c) && this.d == c7605tZ1.d;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Notice(good=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", body=");
        sb.append(this.c);
        sb.append(", fix=");
        switch (this.d) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "BUY";
                break;
            case 3:
                str = "TRY_AGAIN";
                break;
            case 4:
                str = "OTHER_NAME";
                break;
            case 5:
                str = "CHANGE_PAGE";
                break;
            case 6:
                str = "FREE_A_PLACE";
                break;
            case 7:
                str = "SUPPORT";
                break;
            case 8:
                str = "LICENCE";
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
