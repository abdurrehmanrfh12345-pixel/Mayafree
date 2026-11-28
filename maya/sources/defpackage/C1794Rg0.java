package defpackage;

/* renamed from: Rg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1794Rg0 extends AbstractC4327gS2 {
    public final EnumC3257cC a;
    public final long b;

    public C1794Rg0(long j, EnumC3257cC enumC3257cC) {
        this.a = enumC3257cC;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1794Rg0)) {
            return false;
        }
        C1794Rg0 c1794Rg0 = (C1794Rg0) obj;
        return this.a == c1794Rg0.a && this.b == c1794Rg0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Skip(why=" + this.a + ", untilMs=" + this.b + ")";
    }
}
