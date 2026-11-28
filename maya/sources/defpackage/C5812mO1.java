package defpackage;

/* renamed from: mO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5812mO1 extends AbstractC6103nY2 {
    public final C8811yO1 a;

    public C5812mO1(C8811yO1 c8811yO1) {
        this.a = c8811yO1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5812mO1) && TX2.b(this.a, ((C5812mO1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FireSoon(task=" + this.a + ")";
    }
}
