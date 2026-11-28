package defpackage;

/* loaded from: classes.dex */
public final class WK0 implements InterfaceC4799iL0 {
    public final C0018Ae a;

    public WK0(C0018Ae c0018Ae) {
        this.a = c0018Ae;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WK0) && TX2.b(this.a, ((WK0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Behind(archive=" + this.a + ")";
    }
}
