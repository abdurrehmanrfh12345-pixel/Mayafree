package defpackage;

/* renamed from: Nb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1357Nb implements LA1 {
    public final int b;

    public C1357Nb(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return C1357Nb.class.equals(obj != null ? obj.getClass() : null) && this.b == ((C1357Nb) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("AndroidPointerIcon(type="), this.b, ')');
    }
}
