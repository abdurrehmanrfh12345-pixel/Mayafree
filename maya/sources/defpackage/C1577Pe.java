package defpackage;

/* renamed from: Pe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1577Pe extends AbstractC8582xT2 {
    public final int a;

    public C1577Pe(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1577Pe) && this.a == ((C1577Pe) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Hold(why=");
        switch (this.a) {
            case 1:
                str = "OWN_APP";
                break;
            case 2:
                str = "HAS_OWN_PATH";
                break;
            case 3:
                str = "APP_NOT_CHOSEN";
                break;
            case 4:
                str = "ALERTS_OFF";
                break;
            case 5:
                str = "ONGOING";
                break;
            case 6:
                str = "GROUP_SUMMARY";
                break;
            case 7:
                str = "SILENT";
                break;
            case 8:
                str = "CATEGORY";
                break;
            case 9:
                str = "EMPTY";
                break;
            case 10:
                str = "BURST";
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
