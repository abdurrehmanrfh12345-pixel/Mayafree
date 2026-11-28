package defpackage;

/* renamed from: Xd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2408Xd2 extends AbstractC2871ae2 {
    public final String a;

    public C2408Xd2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2408Xd2) && TX2.b(this.a, ((C2408Xd2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotPossible(why="), this.a, ")");
    }
}
