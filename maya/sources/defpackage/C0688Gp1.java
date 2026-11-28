package defpackage;

/* renamed from: Gp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0688Gp1 extends IQ2 {
    public final String b;

    public C0688Gp1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0688Gp1) && TX2.b(this.b, ((C0688Gp1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Local(why="), this.b, ")");
    }
}
