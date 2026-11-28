package defpackage;

/* renamed from: lH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5532lH extends SZ2 {
    public final int c;

    public C5532lH(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5532lH) && this.c == ((C5532lH) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Rescue(from="), this.c, ")");
    }
}
