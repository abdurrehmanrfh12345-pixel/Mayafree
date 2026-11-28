package defpackage;

/* loaded from: classes.dex */
public final class F50 extends AbstractC3813eP2 {
    public final String c;

    public F50(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F50) && TX2.b(this.c, ((F50) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Skip(reason="), this.c, ")");
    }
}
