package defpackage;

/* loaded from: classes.dex */
public final class Q71 extends AbstractC5565lP0 {
    public final String c;

    public Q71(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Q71) && TX2.b(this.c, ((Q71) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Allow(type="), this.c, ")");
    }
}
