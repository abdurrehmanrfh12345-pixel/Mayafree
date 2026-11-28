package defpackage;

/* loaded from: classes.dex */
public final class TK0 implements UK0 {
    public final int a;

    public TK0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TK0) && this.a == ((TK0) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + IB0.t(this.a) + ")";
    }
}
