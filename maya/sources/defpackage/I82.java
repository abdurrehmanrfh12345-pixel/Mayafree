package defpackage;

/* loaded from: classes.dex */
public final class I82 extends L82 {
    public final String a;

    public I82(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof I82) && TX2.b(this.a, ((I82) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Heard(text="), this.a, ")");
    }
}
