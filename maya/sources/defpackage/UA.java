package defpackage;

/* loaded from: classes.dex */
public final class UA extends VA {
    public final int a;

    public UA(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UA) && this.a == ((UA) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC6454oy.p(this.a) + ")";
    }
}
