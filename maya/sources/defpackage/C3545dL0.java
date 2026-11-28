package defpackage;

/* renamed from: dL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3545dL0 implements InterfaceC4799iL0 {
    public final C0018Ae a;
    public final boolean b;

    public C3545dL0(C0018Ae c0018Ae, boolean z) {
        this.a = c0018Ae;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3545dL0)) {
            return false;
        }
        C3545dL0 c3545dL0 = (C3545dL0) obj;
        return TX2.b(this.a, c3545dL0.a) && this.b == c3545dL0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Notified(archive=" + this.a + ", reinstall=" + this.b + ")";
    }
}
