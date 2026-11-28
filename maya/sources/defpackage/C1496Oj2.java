package defpackage;

/* renamed from: Oj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1496Oj2 {
    public final int a;

    public /* synthetic */ C1496Oj2(int i) {
        this.a = i;
    }

    public static final /* synthetic */ C1496Oj2 a() {
        return new C1496Oj2(3);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static String c(int i) {
        return b(i, 1) ? "Left" : b(i, 2) ? "Right" : b(i, 3) ? "Center" : b(i, 4) ? "Justify" : b(i, 5) ? "Start" : b(i, 6) ? "End" : b(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1496Oj2) {
            return this.a == ((C1496Oj2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
