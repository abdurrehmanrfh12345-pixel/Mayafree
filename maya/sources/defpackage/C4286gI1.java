package defpackage;

/* renamed from: gI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4286gI1 extends AbstractC7098rX2 {
    public final String a;

    public C4286gI1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4286gI1) && TX2.b(this.a, ((C4286gI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotConfigured(why="), this.a, ")");
    }
}
