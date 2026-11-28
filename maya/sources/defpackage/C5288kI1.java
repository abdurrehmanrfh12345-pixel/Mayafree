package defpackage;

/* renamed from: kI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5288kI1 extends AbstractC7348sX2 {
    public final String a;

    public C5288kI1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5288kI1) && TX2.b(this.a, ((C5288kI1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotConfigured(why="), this.a, ")");
    }
}
