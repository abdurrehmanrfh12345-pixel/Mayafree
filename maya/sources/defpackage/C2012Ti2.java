package defpackage;

/* renamed from: Ti2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2012Ti2 extends AbstractC2220Vi2 {
    public final int a;

    public C2012Ti2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2012Ti2) && this.a == ((C2012Ti2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("TimedOut(seconds="), this.a, ")");
    }
}
