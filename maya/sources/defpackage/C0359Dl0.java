package defpackage;

/* renamed from: Dl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0359Dl0 {
    public final float a;
    public final float b;

    public C0359Dl0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0359Dl0)) {
            return false;
        }
        C0359Dl0 c0359Dl0 = (C0359Dl0) obj;
        return Float.compare(this.a, c0359Dl0.a) == 0 && Float.compare(this.b, c0359Dl0.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pulse(grow=" + this.a + ", alpha=" + this.b + ")";
    }
}
