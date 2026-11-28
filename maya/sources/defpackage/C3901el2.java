package defpackage;

/* renamed from: el2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3901el2 {
    public static final C3901el2 c = new C3901el2(2, false);
    public static final C3901el2 d = new C3901el2(1, true);
    public final int a;
    public final boolean b;

    public C3901el2(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3901el2)) {
            return false;
        }
        C3901el2 c3901el2 = (C3901el2) obj;
        return this.a == c3901el2.a && this.b == c3901el2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return equals(c) ? "TextMotion.Static" : equals(d) ? "TextMotion.Animated" : "Invalid";
    }
}
