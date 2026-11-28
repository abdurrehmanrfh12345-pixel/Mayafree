package defpackage;

/* loaded from: classes.dex */
public final class A72 implements D72 {
    public final String a;

    public A72(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A72) && TX2.b(this.a, ((A72) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(detail="), this.a, ")");
    }
}
