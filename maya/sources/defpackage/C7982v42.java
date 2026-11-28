package defpackage;

/* renamed from: v42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7982v42 extends AbstractC4465h03 {
    public final int a;

    public C7982v42(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7982v42) && this.a == ((C7982v42) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "WRONG_SEAT" : "NOT_A_DIE" : "GAME_OVER");
        sb.append(")");
        return sb.toString();
    }
}
