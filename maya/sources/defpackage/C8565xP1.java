package defpackage;

/* renamed from: xP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8565xP1 {
    public final int a;
    public final boolean b;

    public C8565xP1(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8565xP1)) {
            return false;
        }
        C8565xP1 c8565xP1 = (C8565xP1) obj;
        return this.a == c8565xP1.a && this.b == c8565xP1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(outcome=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? "null" : "KEEP_WAITING" : "SATISFIED");
        sb.append(", seenOnce=");
        return YK1.c(sb, this.b, ")");
    }
}
