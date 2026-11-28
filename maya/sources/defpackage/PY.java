package defpackage;

/* loaded from: classes.dex */
public final class PY extends QY {
    public final String a;

    public PY(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PY) && TX2.b(this.a, ((PY) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Text(content="), this.a, ")");
    }
}
