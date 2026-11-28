package defpackage;

/* renamed from: hL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4548hL0 implements InterfaceC4799iL0 {
    public final String a;
    public final int b;

    public C4548hL0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4548hL0)) {
            return false;
        }
        C4548hL0 c4548hL0 = (C4548hL0) obj;
        return TX2.b(this.a, c4548hL0.a) && this.b == c4548hL0.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Unreadable(path=" + this.a + ", why=" + IB0.t(this.b) + ")";
    }
}
