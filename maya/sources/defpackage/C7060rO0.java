package defpackage;

/* renamed from: rO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7060rO0 extends AbstractC6217o03 {
    public final int a;

    public C7060rO0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7060rO0) && this.a == ((C7060rO0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("NotLegal(token="), this.a, ")");
    }
}
