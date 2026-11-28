package defpackage;

/* loaded from: classes.dex */
public final class TX extends VX {
    public final boolean a;
    public final boolean b;

    public TX(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TX)) {
            return false;
        }
        TX tx = (TX) obj;
        return this.a == tx.a && this.b == tx.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NotOn(noNotificationAccess=" + this.a + ", noAccessibility=" + this.b + ")";
    }
}
