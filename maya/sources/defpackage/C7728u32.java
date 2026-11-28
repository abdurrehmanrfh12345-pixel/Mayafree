package defpackage;

/* renamed from: u32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7728u32 {
    public final C5057jN1 a;
    public final B42 b;

    public C7728u32(C5057jN1 c5057jN1, B42 b42) {
        this.a = c5057jN1;
        this.b = b42;
    }

    public static C7728u32 a(C7728u32 c7728u32, C5057jN1 c5057jN1) {
        B42 b42 = c7728u32.b;
        c7728u32.getClass();
        return new C7728u32(c5057jN1, b42);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7728u32)) {
            return false;
        }
        C7728u32 c7728u32 = (C7728u32) obj;
        return TX2.b(this.a, c7728u32.a) && TX2.b(this.b, c7728u32.b);
    }

    public final int hashCode() {
        C5057jN1 c5057jN1 = this.a;
        return this.b.hashCode() + ((c5057jN1 == null ? 0 : c5057jN1.hashCode()) * 31);
    }

    public final String toString() {
        return "SnakesData(current=" + this.a + ", stats=" + this.b + ")";
    }

    public /* synthetic */ C7728u32() {
        this(null, new B42(0, 0));
    }
}
