package defpackage;

/* loaded from: classes.dex */
public final class G7 extends J7 {
    public final String a;

    public G7(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G7) && TX2.b(this.a, ((G7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Aborted(text="), this.a, ")");
    }
}
