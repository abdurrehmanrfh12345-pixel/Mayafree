package defpackage;

/* renamed from: Oa0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1458Oa0 extends AbstractC3066bQ2 {
    public final C4242g71 c;

    public C1458Oa0(C4242g71 c4242g71) {
        this.c = c4242g71;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1458Oa0) && TX2.b(this.c, ((C1458Oa0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Item(item=" + this.c + ")";
    }
}
