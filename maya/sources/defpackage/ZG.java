package defpackage;

/* loaded from: classes2.dex */
public final class ZG {
    public final float a;
    public final float b;

    public ZG(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static boolean b(Float f, Float f2) {
        return f.floatValue() <= f2.floatValue();
    }

    public final boolean a() {
        return this.a > this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ZG) {
            if (!a() || !((ZG) obj).a()) {
                ZG zg = (ZG) obj;
                if (this.a != zg.a || this.b != zg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
