package defpackage;

/* loaded from: classes.dex */
public final class MQ extends NQ {
    public final int a;

    public MQ(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MQ) && this.a == ((MQ) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("ConstraintsNotMet(reason="), this.a, ')');
    }
}
