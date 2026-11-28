package defpackage;

/* renamed from: oG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6280oG1 extends AbstractC6530pG1 {
    public final C7029rG1 a;
    public final AbstractC3086bV2 b;

    public C6280oG1(C7029rG1 c7029rG1, AbstractC3086bV2 abstractC3086bV2) {
        this.a = c7029rG1;
        this.b = abstractC3086bV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6280oG1)) {
            return false;
        }
        C6280oG1 c6280oG1 = (C6280oG1) obj;
        return TX2.b(this.a, c6280oG1.a) && TX2.b(this.b, c6280oG1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(video=" + this.a + ", which=" + this.b + ")";
    }
}
