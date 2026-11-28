package defpackage;

/* renamed from: Yd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2510Yd0 {
    public final int a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        return a(i, 0) ? "Normal" : a(i, 1) ? "Italic" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2510Yd0) {
            return this.a == ((C2510Yd0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
