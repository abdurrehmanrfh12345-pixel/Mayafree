package defpackage;

/* renamed from: xo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8663xo {
    public final float a;

    public final boolean equals(Object obj) {
        if (obj instanceof C8663xo) {
            return Float.compare(this.a, ((C8663xo) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.a + ')';
    }
}
