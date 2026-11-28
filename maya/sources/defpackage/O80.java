package defpackage;

/* loaded from: classes.dex */
public final class O80 {
    public final M80 a;
    public final N80 b;
    public final float c;
    public final float d;

    public O80(M80 m80, N80 n80, float f, float f2) {
        this.a = m80;
        this.b = n80;
        this.c = f;
        this.d = f2;
    }

    public static O80 a(O80 o80, M80 m80, int i) {
        N80 n80 = (i & 2) != 0 ? o80.b : null;
        float f = o80.c;
        float f2 = o80.d;
        o80.getClass();
        return new O80(m80, n80, f, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O80)) {
            return false;
        }
        O80 o80 = (O80) obj;
        return this.a == o80.a && TX2.b(this.b, o80.b) && Float.compare(this.c, o80.c) == 0 && Float.compare(this.d, o80.d) == 0;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        N80 n80 = this.b;
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, (hashCode + (n80 == null ? 0 : n80.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "Verdict(kind=" + this.a + ", person=" + this.b + ", best=" + this.c + ", second=" + this.d + ")";
    }
}
