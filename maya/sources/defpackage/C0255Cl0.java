package defpackage;

/* renamed from: Cl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0255Cl0 {
    public final float a;
    public final float b;
    public final boolean c;

    public C0255Cl0(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0255Cl0)) {
            return false;
        }
        C0255Cl0 c0255Cl0 = (C0255Cl0) obj;
        return Float.compare(this.a, c0255Cl0.a) == 0 && Float.compare(this.b, c0255Cl0.b) == 0 && this.c == c0255Cl0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Press(shift=");
        sb.append(this.a);
        sb.append(", lip=");
        sb.append(this.b);
        sb.append(", pressedLook=");
        return YK1.c(sb, this.c, ")");
    }
}
