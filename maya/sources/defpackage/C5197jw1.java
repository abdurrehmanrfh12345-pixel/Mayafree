package defpackage;

/* renamed from: jw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5197jw1 {
    public final AbstractC6829qS2 a;
    public final C4195fw1 b;
    public final boolean c;
    public final long d;

    public C5197jw1(AbstractC6829qS2 abstractC6829qS2, C4195fw1 c4195fw1, boolean z, long j) {
        this.a = abstractC6829qS2;
        this.b = c4195fw1;
        this.c = z;
        this.d = j;
    }

    public static C5197jw1 a(C5197jw1 c5197jw1, AbstractC6829qS2 abstractC6829qS2, C4195fw1 c4195fw1, boolean z, long j, int i) {
        if ((i & 1) != 0) {
            abstractC6829qS2 = c5197jw1.a;
        }
        AbstractC6829qS2 abstractC6829qS22 = abstractC6829qS2;
        if ((i & 2) != 0) {
            c4195fw1 = c5197jw1.b;
        }
        C4195fw1 c4195fw12 = c4195fw1;
        if ((i & 4) != 0) {
            z = c5197jw1.c;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            j = c5197jw1.d;
        }
        c5197jw1.getClass();
        return new C5197jw1(abstractC6829qS22, c4195fw12, z2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5197jw1)) {
            return false;
        }
        C5197jw1 c5197jw1 = (C5197jw1) obj;
        return TX2.b(this.a, c5197jw1.a) && TX2.b(this.b, c5197jw1.b) && this.c == c5197jw1.c && this.d == c5197jw1.d;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C4195fw1 c4195fw1 = this.b;
        return Long.hashCode(this.d) + AbstractC2628Zg2.h((hashCode + (c4195fw1 == null ? 0 : c4195fw1.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "PlanView(outcome=" + this.a + ", status=" + this.b + ", asking=" + this.c + ", checkedAt=" + this.d + ")";
    }
}
