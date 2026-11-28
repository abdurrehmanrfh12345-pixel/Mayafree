package defpackage;

/* renamed from: gp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4416gp implements InterfaceC4667hp {
    public final String a;
    public final boolean b;

    public C4416gp(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4416gp)) {
            return false;
        }
        C4416gp c4416gp = (C4416gp) obj;
        return TX2.b(this.a, c4416gp.a) && this.b == c4416gp.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Password(password=" + this.a + ", onlyIfDefault=" + this.b + ")";
    }
}
