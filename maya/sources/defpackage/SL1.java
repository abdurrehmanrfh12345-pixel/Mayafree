package defpackage;

/* loaded from: classes.dex */
public final class SL1 extends PX2 {
    public final OL1 a;

    public SL1(OL1 ol1) {
        this.a = ol1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SL1) && TX2.b(this.a, ((SL1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Applied(move=" + this.a + ")";
    }
}
