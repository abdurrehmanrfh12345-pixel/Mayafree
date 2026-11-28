package defpackage;

/* renamed from: cL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3294cL0 implements InterfaceC4799iL0 {
    public final C0018Ae a;

    public C3294cL0(C0018Ae c0018Ae) {
        this.a = c0018Ae;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3294cL0) && TX2.b(this.a, ((C3294cL0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotShown(archive=" + this.a + ")";
    }
}
