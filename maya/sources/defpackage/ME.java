package defpackage;

/* loaded from: classes.dex */
public final class ME extends AZ2 {
    public final int b;

    public ME(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ME) && this.b == ((ME) obj).b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC6454oy.q(this.b) + ")";
    }
}
