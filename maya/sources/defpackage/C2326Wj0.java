package defpackage;

/* renamed from: Wj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2326Wj0 {
    public final int a;

    public C2326Wj0(int i) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Provided count ", i, " should be larger than zero").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2326Wj0) {
            if (this.a == ((C2326Wj0) obj).a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
