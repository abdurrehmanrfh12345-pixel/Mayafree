package defpackage;

/* renamed from: il1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4903il1 implements InterfaceC5404kl1 {
    public final C5654ll1 a;
    public final boolean b;

    public C4903il1(C5654ll1 c5654ll1, boolean z) {
        this.a = c5654ll1;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4903il1)) {
            return false;
        }
        C4903il1 c4903il1 = (C4903il1) obj;
        return TX2.b(this.a, c4903il1.a) && this.b == c4903il1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Done(pack=" + this.a + ", sourceRemoved=" + this.b + ")";
    }
}
