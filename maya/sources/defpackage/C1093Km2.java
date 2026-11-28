package defpackage;

/* renamed from: Km2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1093Km2 extends AbstractC8816yP2 {
    public final String b;
    public final C1300Mm2 c;

    public C1093Km2(String str, C1300Mm2 c1300Mm2) {
        this.b = str;
        this.c = c1300Mm2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093Km2)) {
            return false;
        }
        C1093Km2 c1093Km2 = (C1093Km2) obj;
        return TX2.b(this.b, c1093Km2.b) && TX2.b(this.c, c1093Km2.c);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        C1300Mm2 c1300Mm2 = this.c;
        return hashCode + (c1300Mm2 == null ? 0 : c1300Mm2.hashCode());
    }

    public final String toString() {
        return "Skip(why=" + this.b + ", site=" + this.c + ")";
    }
}
