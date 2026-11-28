package defpackage;

/* loaded from: classes.dex */
public final class UX extends VX {
    public final String a;

    public UX(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UX) && TX2.b(this.a, ((UX) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("On(via="), this.a, ")");
    }
}
