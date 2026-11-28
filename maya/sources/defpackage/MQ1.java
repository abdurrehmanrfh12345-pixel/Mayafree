package defpackage;

/* loaded from: classes.dex */
public final class MQ1 extends NQ1 {
    public final SU1 a;

    public MQ1(SU1 su1) {
        this.a = su1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MQ1) && TX2.b(this.a, ((MQ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(matcher=" + this.a + ")";
    }
}
