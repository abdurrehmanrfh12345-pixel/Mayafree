package defpackage;

/* renamed from: k51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5236k51 extends W03 {
    public final boolean a;

    public C5236k51(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5236k51) && this.a == ((C5236k51) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return YK1.c(new StringBuilder("Weaker(guardian="), this.a, ")");
    }
}
