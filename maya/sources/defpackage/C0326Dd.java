package defpackage;

/* renamed from: Dd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0326Dd implements InterfaceC0534Fd {
    public final int a;

    public C0326Dd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0326Dd) && this.a == ((C0326Dd) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Skip(why=");
        switch (this.a) {
            case 1:
                str = "TIER_UNKNOWN";
                break;
            case 2:
                str = "NOT_LICENSED";
                break;
            case 3:
                str = "ALREADY_ON_DISK";
                break;
            case 4:
                str = "DOWNLOADING";
                break;
            case 5:
                str = "WAITING_FOR_WIFI";
                break;
            case 6:
                str = "NOT_SUPPORTED";
                break;
            case 7:
                str = "LANGUAGE";
                break;
            case 8:
                str = "DISK_UNREADABLE";
                break;
            case 9:
                str = "KEY_NOT_INCLUDED";
                break;
            case 10:
                str = "KEY_REFUSED";
                break;
            case 11:
                str = "RETRY_GAP";
                break;
            case 12:
                str = "NO_NETWORK";
                break;
            case TYPE_UINT32_VALUE:
                str = "NETWORK_UNKNOWN";
                break;
            case TYPE_ENUM_VALUE:
                str = "DATA_SAVER";
                break;
            case 15:
                str = "IN_SESSION";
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
