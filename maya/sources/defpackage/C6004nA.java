package defpackage;

/* renamed from: nA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6004nA {
    public final UY2 a;
    public final TA b;

    public C6004nA(UY2 uy2, TA ta) {
        this.a = uy2;
        this.b = ta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6004nA)) {
            return false;
        }
        C6004nA c6004nA = (C6004nA) obj;
        return TX2.b(this.a, c6004nA.a) && TX2.b(this.b, c6004nA.b);
    }

    public final int hashCode() {
        UY2 uy2 = this.a;
        int hashCode = (uy2 == null ? 0 : uy2.hashCode()) * 31;
        TA ta = this.b;
        return hashCode + (ta != null ? ta.hashCode() : 0);
    }

    public final String toString() {
        return "ShotResult(failure=" + this.a + ", prepared=" + this.b + ")";
    }
}
