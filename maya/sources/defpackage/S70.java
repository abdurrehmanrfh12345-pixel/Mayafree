package defpackage;

/* loaded from: classes.dex */
public final class S70 {
    public final String a;

    public S70(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof S70) && TX2.b(this.a, ((S70) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ask(personId="), this.a, ")");
    }
}
