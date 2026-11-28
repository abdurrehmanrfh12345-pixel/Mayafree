package defpackage;

/* loaded from: classes.dex */
public final class GZ1 implements HZ1 {
    public final boolean a;

    public GZ1(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GZ1) && this.a == ((GZ1) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Unverified(clock=" + this.a + ")";
    }
}
