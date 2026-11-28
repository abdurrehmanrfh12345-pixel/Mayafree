package defpackage;

/* renamed from: jH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5031jH extends SZ2 {
    public final int c;

    public C5031jH(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5031jH) && this.c == ((C5031jH) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("MovePiece(from="), this.c, ")");
    }
}
