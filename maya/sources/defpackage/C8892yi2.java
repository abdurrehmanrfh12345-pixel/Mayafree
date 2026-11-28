package defpackage;

/* renamed from: yi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8892yi2 {
    public final int a;
    public final C8642xi2 b;

    public C8892yi2(int i, C8642xi2 c8642xi2) {
        this.a = i;
        this.b = c8642xi2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8892yi2)) {
            return false;
        }
        C8892yi2 c8892yi2 = (C8892yi2) obj;
        return this.a == c8892yi2.a && TX2.b(this.b, c8892yi2.b);
    }

    public final int hashCode() {
        int C = AbstractC8195vw.C(this.a) * 31;
        C8642xi2 c8642xi2 = this.b;
        return C + (c8642xi2 == null ? 0 : c8642xi2.hashCode());
    }

    public final String toString() {
        return "Verdict(why=" + AbstractC2628Zg2.A(this.a) + ", port=" + this.b + ")";
    }
}
