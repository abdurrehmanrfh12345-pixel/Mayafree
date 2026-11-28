package defpackage;

/* loaded from: classes.dex */
public final class FU1 extends AbstractC4857iZ2 {
    public final String a;

    public FU1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FU1) && TX2.b(this.a, ((FU1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Open(key="), this.a, ")");
    }
}
