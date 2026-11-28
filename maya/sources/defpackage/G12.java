package defpackage;

/* loaded from: classes.dex */
public final class G12 implements O12 {
    public final int a;

    public G12(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G12) && this.a == ((G12) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
