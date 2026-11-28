package defpackage;

import java.util.List;

/* renamed from: Gz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0726Gz {
    public final int a;
    public final MY1 b;
    public final C6758qB c;
    public final List d;

    public C0726Gz(int i, MY1 my1, C6758qB c6758qB, int i2) {
        my1 = (i2 & 2) != 0 ? null : my1;
        c6758qB = (i2 & 4) != 0 ? null : c6758qB;
        H30 h30 = H30.N;
        this.a = i;
        this.b = my1;
        this.c = c6758qB;
        this.d = h30;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0726Gz)) {
            return false;
        }
        C0726Gz c0726Gz = (C0726Gz) obj;
        return this.a == c0726Gz.a && TX2.b(this.b, c0726Gz.b) && TX2.b(this.c, c0726Gz.c) && TX2.b(this.d, c0726Gz.d);
    }

    public final int hashCode() {
        int i = this.a;
        int C = (i == 0 ? 0 : AbstractC8195vw.C(i)) * 31;
        MY1 my1 = this.b;
        int hashCode = (C + (my1 == null ? 0 : my1.hashCode())) * 31;
        C6758qB c6758qB = this.c;
        return this.d.hashCode() + ((hashCode + (c6758qB != null ? c6758qB.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ShotResult(refused=");
        switch (this.a) {
            case 1:
                str = "NO_GAME";
                break;
            case 2:
                str = "NOT_YOUR_TURN";
                break;
            case 3:
                str = "GAME_OVER";
                break;
            case 4:
                str = "STRIKER_ON_COIN";
                break;
            case 5:
                str = "BAD_SHOT";
                break;
            case 6:
                str = "BUSY";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", report=");
        sb.append(this.b);
        sb.append(", after=");
        sb.append(this.c);
        sb.append(", her=");
        return AbstractC5894mj.o(sb, this.d, ")");
    }
}
