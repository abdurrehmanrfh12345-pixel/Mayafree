package defpackage;

/* loaded from: classes.dex */
public final class Z5 extends AbstractC2983b6 {
    public final X7 a;

    public Z5(X7 x7) {
        this.a = x7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Z5) && TX2.b(this.a, ((Z5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(setup=" + this.a + ")";
    }
}
