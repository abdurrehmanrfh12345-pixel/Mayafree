package defpackage;

/* renamed from: eL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3795eL0 implements InterfaceC4799iL0 {
    public final C0018Ae a;
    public final boolean b;

    public C3795eL0(C0018Ae c0018Ae, boolean z) {
        this.a = c0018Ae;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3795eL0)) {
            return false;
        }
        C3795eL0 c3795eL0 = (C3795eL0) obj;
        return TX2.b(this.a, c3795eL0.a) && this.b == c3795eL0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Opened(archive=" + this.a + ", reinstall=" + this.b + ")";
    }
}
