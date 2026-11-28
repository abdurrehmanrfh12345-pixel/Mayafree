package defpackage;

/* loaded from: classes.dex */
public final class W72 extends E03 {
    public final String a;

    public W72(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W72) && TX2.b(this.a, ((W72) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Stopped(text="), this.a, ")");
    }
}
