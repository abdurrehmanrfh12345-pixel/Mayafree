package defpackage;

/* renamed from: cG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3275cG1 extends AbstractC3086bV2 {
    public final String b;

    public C3275cG1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3275cG1) && TX2.b(this.b, ((C3275cG1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("TermuxPrivate(raw="), this.b, ")");
    }
}
