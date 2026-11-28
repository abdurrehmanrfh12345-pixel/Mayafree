package defpackage;

/* renamed from: bB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3003bB extends AbstractC3253cB {
    public final int a;

    public C3003bB(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3003bB) && this.a == ((C3003bB) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "STRIKER_ON_COIN" : "BAD_SHOT" : "NOT_YOUR_TURN" : "GAME_OVER");
        sb.append(")");
        return sb.toString();
    }
}
