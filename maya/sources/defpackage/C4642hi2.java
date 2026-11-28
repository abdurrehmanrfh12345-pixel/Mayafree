package defpackage;

/* renamed from: hi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4642hi2 extends AbstractC5643li2 {
    public final int a;

    public C4642hi2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4642hi2) && this.a == ((C4642hi2) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(why=");
        switch (this.a) {
            case 1:
                str = "OFFLINE";
                break;
            case 2:
                str = "NO_RELEASE";
                break;
            case 3:
                str = "DOWNLOAD";
                break;
            case 4:
                str = "NO_SPACE";
                break;
            case 5:
                str = "NO_DOWNLOADER";
                break;
            case 6:
                str = "INSTALLER";
                break;
            case 7:
                str = "CANCELLED";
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
