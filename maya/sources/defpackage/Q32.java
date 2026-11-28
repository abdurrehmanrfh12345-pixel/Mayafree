package defpackage;

/* loaded from: classes.dex */
public final class Q32 extends ZZ2 {
    public final int a;

    public Q32(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Q32) && this.a == ((Q32) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Rules(why=" + YK1.k(this.a) + ")";
    }
}
