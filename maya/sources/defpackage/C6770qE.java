package defpackage;

/* renamed from: qE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6770qE {
    public final AbstractC9106zZ2 a;
    public final LE b;
    public final C3778eH c;

    public C6770qE(AbstractC9106zZ2 abstractC9106zZ2, LE le, C3778eH c3778eH) {
        this.a = abstractC9106zZ2;
        this.b = le;
        this.c = c3778eH;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6770qE)) {
            return false;
        }
        C6770qE c6770qE = (C6770qE) obj;
        return TX2.b(this.a, c6770qE.a) && TX2.b(this.b, c6770qE.b) && TX2.b(this.c, c6770qE.c);
    }

    public final int hashCode() {
        AbstractC9106zZ2 abstractC9106zZ2 = this.a;
        int hashCode = (abstractC9106zZ2 == null ? 0 : abstractC9106zZ2.hashCode()) * 31;
        LE le = this.b;
        int hashCode2 = (hashCode + (le == null ? 0 : le.hashCode())) * 31;
        C3778eH c3778eH = this.c;
        return hashCode2 + (c3778eH != null ? c3778eH.hashCode() : 0);
    }

    public final String toString() {
        return "MoveResult(failure=" + this.a + ", prepared=" + this.b + ", described=" + this.c + ")";
    }
}
