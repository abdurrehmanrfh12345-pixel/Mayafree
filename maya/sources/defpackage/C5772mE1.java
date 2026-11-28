package defpackage;

/* renamed from: mE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5772mE1 extends AbstractC5086jU2 {
    public final int a;

    public C5772mE1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5772mE1) && this.a == ((C5772mE1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Run(id="), this.a, ")");
    }
}
