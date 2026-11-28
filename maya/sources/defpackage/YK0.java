package defpackage;

/* loaded from: classes.dex */
public final class YK0 implements InterfaceC4799iL0 {
    public final C0018Ae a;

    public YK0(C0018Ae c0018Ae) {
        this.a = c0018Ae;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YK0) && TX2.b(this.a, ((YK0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Installed(archive=" + this.a + ")";
    }
}
