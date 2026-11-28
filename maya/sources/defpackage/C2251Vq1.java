package defpackage;

/* renamed from: Vq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2251Vq1 extends AbstractC2355Wq1 {
    public final String a;

    public C2251Vq1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2251Vq1) && TX2.b(this.a, ((C2251Vq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreachable(text="), this.a, ")");
    }
}
