package defpackage;

/* renamed from: Vw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2275Vw1 {
    public final String a;
    public final AbstractC4701hx1 b;

    public C2275Vw1(AbstractC4701hx1 abstractC4701hx1, String str) {
        this.a = str;
        this.b = abstractC4701hx1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2275Vw1)) {
            return false;
        }
        C2275Vw1 c2275Vw1 = (C2275Vw1) obj;
        return TX2.b(this.a, c2275Vw1.a) && TX2.b(this.b, c2275Vw1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        AbstractC4701hx1 abstractC4701hx1 = this.b;
        return hashCode + (abstractC4701hx1 == null ? 0 : abstractC4701hx1.hashCode());
    }

    public final String toString() {
        return "AcceptOutcome(inviteId=" + this.a + ", reply=" + this.b + ")";
    }
}
