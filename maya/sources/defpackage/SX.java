package defpackage;

/* loaded from: classes.dex */
public final class SX extends VX {
    public final int a;

    public SX(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SX) && this.a == ((SX) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LeftAlone(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "CALL_ENDED" : "NOT_CONNECTED" : "HEADSET" : "SETTING_OFF" : "HE_SAID_NO");
        sb.append(")");
        return sb.toString();
    }
}
