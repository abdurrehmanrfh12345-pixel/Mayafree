package defpackage;

/* renamed from: x20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8472x20 extends PN2 {
    public final int c;

    public C8472x20(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8472x20) && this.c == ((C8472x20) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Ambiguous(hits="), this.c, ")");
    }
}
