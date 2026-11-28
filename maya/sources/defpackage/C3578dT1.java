package defpackage;

/* renamed from: dT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3578dT1 implements InterfaceC3828eT1 {
    public final C4079fT1 a;

    public C3578dT1(C4079fT1 c4079fT1) {
        this.a = c4079fT1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3578dT1) && TX2.b(this.a, ((C3578dT1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Shoot(face=" + this.a + ")";
    }
}
