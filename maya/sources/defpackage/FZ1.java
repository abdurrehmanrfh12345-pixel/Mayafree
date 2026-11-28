package defpackage;

/* loaded from: classes.dex */
public final class FZ1 implements HZ1 {
    public final int a;

    public FZ1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FZ1) && this.a == ((FZ1) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Unreachable(cause=" + AbstractC4244g8.t(this.a) + ")";
    }
}
