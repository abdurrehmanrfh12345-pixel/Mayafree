package defpackage;

/* loaded from: classes.dex */
public final class ZN0 extends AbstractC5216k03 {
    public final int a;

    public ZN0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZN0) && this.a == ((ZN0) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + IB0.p(this.a) + ")";
    }
}
