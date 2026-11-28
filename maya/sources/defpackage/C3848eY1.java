package defpackage;

/* renamed from: eY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3848eY1 {
    public final float a;

    public C3848eY1(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3848eY1) && Float.compare(this.a, ((C3848eY1) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Raise(volume=" + this.a + ")";
    }
}
