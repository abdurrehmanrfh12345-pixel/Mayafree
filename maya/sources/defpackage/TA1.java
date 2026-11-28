package defpackage;

/* loaded from: classes.dex */
public final class TA1 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof TA1) {
            return this.a == ((TA1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.a + ')';
    }
}
