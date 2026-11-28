package defpackage;

/* renamed from: uL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7799uL1 {
    public final long a = ZK.h;
    public final C5300kL1 b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7799uL1)) {
            return false;
        }
        C7799uL1 c7799uL1 = (C7799uL1) obj;
        return ZK.c(this.a, c7799uL1.a) && TX2.b(this.b, c7799uL1.b);
    }

    public final int hashCode() {
        int i = ZK.i;
        int hashCode = Long.hashCode(this.a) * 31;
        C5300kL1 c5300kL1 = this.b;
        return hashCode + (c5300kL1 != null ? c5300kL1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        AbstractC1815Rl1.j(this.a, ", rippleAlpha=", sb);
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
