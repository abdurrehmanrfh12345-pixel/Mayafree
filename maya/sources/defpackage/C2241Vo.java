package defpackage;

/* renamed from: Vo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2241Vo implements O8 {
    public final float a;

    public C2241Vo(float f) {
        this.a = f;
    }

    @Override // defpackage.O8
    public final int a(int i, int i2, HD0 hd0) {
        return Math.round((1 + this.a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2241Vo) && Float.compare(this.a, ((C2241Vo) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC4244g8.m(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
