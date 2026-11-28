package defpackage;

/* renamed from: nB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6011nB2 extends AbstractC7510tB2 {
    public final String a;

    public C6011nB2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6011nB2) && TX2.b(this.a, ((C6011nB2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Blocked(why="), this.a, ")");
    }
}
