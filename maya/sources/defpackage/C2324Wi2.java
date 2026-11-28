package defpackage;

/* renamed from: Wi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2324Wi2 extends WJ2 {
    public final C0973Ji2 h;
    public final boolean i;

    public C2324Wi2(C0973Ji2 c0973Ji2, boolean z) {
        this.h = c0973Ji2;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324Wi2)) {
            return false;
        }
        C2324Wi2 c2324Wi2 = (C2324Wi2) obj;
        return TX2.b(this.h, c2324Wi2.h) && this.i == c2324Wi2.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + (this.h.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flying(flight=");
        sb.append(this.h);
        sb.append(", attached=");
        return YK1.c(sb, this.i, ")");
    }
}
