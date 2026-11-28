package defpackage;

/* renamed from: Qq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1731Qq1 extends AbstractC2355Wq1 {
    public final String a;

    public C1731Qq1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1731Qq1) && TX2.b(this.a, ((C1731Qq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Answer(text="), this.a, ")");
    }
}
