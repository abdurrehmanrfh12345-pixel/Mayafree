package defpackage;

/* renamed from: mH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5782mH extends SZ2 {
    public final int c;

    public C5782mH(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5782mH) && this.c == ((C5782mH) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("TapSquare(square="), this.c, ")");
    }
}
