package defpackage;

/* renamed from: wO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8310wO0 {
    public final int a;
    public final int b;

    public C8310wO0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8310wO0)) {
            return false;
        }
        C8310wO0 c8310wO0 = (C8310wO0) obj;
        return this.a == c8310wO0.a && this.b == c8310wO0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoStats(played=");
        sb.append(this.a);
        sb.append(", won=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
