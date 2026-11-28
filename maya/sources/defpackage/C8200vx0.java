package defpackage;

/* renamed from: vx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8200vx0 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof C8200vx0) {
            return this.a == ((C8200vx0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        return i == 1 ? "Touch" : i == 2 ? "Keyboard" : "Error";
    }
}
