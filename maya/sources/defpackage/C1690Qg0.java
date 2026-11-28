package defpackage;

/* renamed from: Qg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1690Qg0 extends AbstractC4327gS2 {
    public final long a;
    public final EnumC3257cC b;

    public C1690Qg0(long j, EnumC3257cC enumC3257cC) {
        this.a = j;
        this.b = enumC3257cC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1690Qg0)) {
            return false;
        }
        C1690Qg0 c1690Qg0 = (C1690Qg0) obj;
        return this.a == c1690Qg0.a && this.b == c1690Qg0.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pace(waitMs=" + this.a + ", why=" + this.b + ")";
    }
}
