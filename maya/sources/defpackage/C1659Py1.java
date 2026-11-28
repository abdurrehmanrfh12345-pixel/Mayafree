package defpackage;

/* renamed from: Py1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1659Py1 extends MS2 {
    public final NL1 b;

    public C1659Py1(NL1 nl1) {
        this.b = nl1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1659Py1) && TX2.b(this.b, ((C1659Py1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "RoomChatLine(line=" + this.b + ")";
    }
}
