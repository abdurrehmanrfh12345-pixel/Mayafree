package defpackage;

/* loaded from: classes.dex */
public final class S32 {
    public final ZZ2 a;
    public final C6483p42 b;

    public S32(ZZ2 zz2, C6483p42 c6483p42) {
        this.a = zz2;
        this.b = c6483p42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S32)) {
            return false;
        }
        S32 s32 = (S32) obj;
        return TX2.b(this.a, s32.a) && TX2.b(this.b, s32.b);
    }

    public final int hashCode() {
        ZZ2 zz2 = this.a;
        int hashCode = (zz2 == null ? 0 : zz2.hashCode()) * 31;
        C6483p42 c6483p42 = this.b;
        return hashCode + (c6483p42 != null ? c6483p42.hashCode() : 0);
    }

    public final String toString() {
        return "RollResult(failure=" + this.a + ", ready=" + this.b + ")";
    }
}
