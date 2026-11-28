package defpackage;

/* loaded from: classes.dex */
public final class ZS0 extends AbstractC2825aT0 {
    public final String a;

    public ZS0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZS0) && TX2.b(this.a, ((ZS0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("TimedOut(game="), this.a, ")");
    }
}
