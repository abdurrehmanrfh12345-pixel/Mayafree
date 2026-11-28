package defpackage;

/* renamed from: lE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5522lE1 extends AbstractC5086jU2 {
    public final int a;

    public C5522lE1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5522lE1) && this.a == ((C5522lE1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Resumed(id="), this.a, ")");
    }
}
