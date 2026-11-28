package defpackage;

/* renamed from: Ue0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2098Ue0 {
    public final boolean a;
    public final int b;

    public C2098Ue0(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2098Ue0)) {
            return false;
        }
        C2098Ue0 c2098Ue0 = (C2098Ue0) obj;
        return this.a == c2098Ue0.a && this.b == c2098Ue0.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(fetch=");
        sb.append(this.a);
        sb.append(", why=");
        switch (this.b) {
            case 1:
                str = "FETCH";
                break;
            case 2:
                str = "NOT_FREE";
                break;
            case 3:
                str = "ORB_CHOSEN";
                break;
            case 4:
                str = "LOW_RAM";
                break;
            case 5:
                str = "BATTERY_SAVER";
                break;
            case 6:
                str = "NO_FREE_CHARACTER";
                break;
            case 7:
                str = "ALREADY_INSTALLED";
                break;
            case 8:
                str = "ALREADY_TRIED";
                break;
            case 9:
                str = "LOW_STORAGE";
                break;
            case 10:
                str = "DOWNLOAD_IN_PROGRESS";
                break;
            case 11:
                str = "SESSION_STARTING";
                break;
            case 12:
                str = "OFFLINE";
                break;
            case TYPE_UINT32_VALUE:
                str = "METERED";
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
