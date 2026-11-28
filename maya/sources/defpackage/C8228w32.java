package defpackage;

/* renamed from: w32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8228w32 extends AbstractC8478x32 {
    public final int a;

    public C8228w32(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8228w32) && this.a == ((C8228w32) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "GAME_OVER" : "NOT_YOUR_TURN" : "NO_GAME");
        sb.append(")");
        return sb.toString();
    }
}
