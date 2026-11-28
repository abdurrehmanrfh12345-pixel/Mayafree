package defpackage;

/* loaded from: classes.dex */
public final class G71 extends I71 {
    public final String a;

    public G71(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G71) && TX2.b(this.a, ((G71) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Fail(reason="), this.a, ")");
    }
}
