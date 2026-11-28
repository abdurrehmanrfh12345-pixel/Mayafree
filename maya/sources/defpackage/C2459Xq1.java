package defpackage;

/* renamed from: Xq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2459Xq1 extends AbstractC3173br1 {
    public final String a;

    public C2459Xq1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2459Xq1) && TX2.b(this.a, ((C2459Xq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotRunning(text="), this.a, ")");
    }
}
