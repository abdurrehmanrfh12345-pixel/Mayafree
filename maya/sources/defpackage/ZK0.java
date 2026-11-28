package defpackage;

/* loaded from: classes.dex */
public final class ZK0 implements InterfaceC4799iL0 {
    public final boolean a;

    public ZK0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZK0) && this.a == ((ZK0) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "NeedsPermission(screenOpened=" + this.a + ")";
    }
}
