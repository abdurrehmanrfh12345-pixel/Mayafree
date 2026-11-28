package defpackage;

/* loaded from: classes.dex */
public final class OW {
    public int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OW) && this.a == ((OW) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("DeltaCounter(count="), this.a, ')');
    }
}
