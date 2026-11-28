package defpackage;

/* renamed from: lw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5698lw1 extends AbstractC8078vS2 {
    public final AbstractC6829qS2 a;
    public final long b;

    public C5698lw1(AbstractC6829qS2 abstractC6829qS2, long j) {
        this.a = abstractC6829qS2;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5698lw1)) {
            return false;
        }
        C5698lw1 c5698lw1 = (C5698lw1) obj;
        return TX2.b(this.a, c5698lw1.a) && this.b == c5698lw1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Refused(outcome=" + this.a + ", serverTimeMs=" + this.b + ")";
    }

    public /* synthetic */ C5698lw1(AbstractC6829qS2 abstractC6829qS2) {
        this(abstractC6829qS2, 0L);
    }
}
