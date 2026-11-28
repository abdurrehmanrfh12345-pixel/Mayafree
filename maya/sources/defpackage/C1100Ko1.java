package defpackage;

import androidx.compose.foundation.layout.a;

/* renamed from: Ko1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1100Ko1 {
    public final long a;
    public final InterfaceC8669xp1 b;

    public C1100Ko1() {
        long d = AbstractC5216k03.d(4284900966L);
        C9169zp1 b = a.b(0.0f, 0.0f, 3);
        this.a = d;
        this.b = b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1100Ko1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C1100Ko1 c1100Ko1 = (C1100Ko1) obj;
        return ZK.c(this.a, c1100Ko1.a) && TX2.b(this.b, c1100Ko1.b);
    }

    public final int hashCode() {
        int i = ZK.i;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC1815Rl1.j(this.a, ", drawPadding=", sb);
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
