package defpackage;

/* renamed from: gL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4297gL0 implements InterfaceC4799iL0 {
    public final C0018Ae a;
    public final boolean b;

    public C4297gL0(C0018Ae c0018Ae, boolean z) {
        this.a = c0018Ae;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4297gL0)) {
            return false;
        }
        C4297gL0 c4297gL0 = (C4297gL0) obj;
        return TX2.b(this.a, c4297gL0.a) && this.b == c4297gL0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StillOpen(archive=" + this.a + ", notified=" + this.b + ")";
    }
}
