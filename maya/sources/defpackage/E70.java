package defpackage;

/* loaded from: classes.dex */
public final class E70 implements G70 {
    public final int a;

    public E70(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E70) && this.a == ((E70) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Hint(problem=" + AbstractC3830eU.t(this.a) + ")";
    }
}
