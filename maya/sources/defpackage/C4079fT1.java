package defpackage;

/* renamed from: fT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4079fT1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C4079fT1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4079fT1)) {
            return false;
        }
        C4079fT1 c4079fT1 = (C4079fT1) obj;
        return Float.compare(this.a, c4079fT1.a) == 0 && Float.compare(this.b, c4079fT1.b) == 0 && Float.compare(this.c, c4079fT1.c) == 0 && Float.compare(this.d, c4079fT1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Place(cx=" + this.a + ", cy=" + this.b + ", w=" + this.c + ", h=" + this.d + ")";
    }
}
