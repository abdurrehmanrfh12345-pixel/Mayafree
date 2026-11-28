package defpackage;

/* renamed from: Zu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2681Zu extends AbstractC3437cv {
    public final Object a;
    public final String b;
    public final int c;

    public C2681Zu(String str, int i, Object obj) {
        this.a = obj;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2681Zu)) {
            return false;
        }
        C2681Zu c2681Zu = (C2681Zu) obj;
        return TX2.b(this.a, c2681Zu.a) && TX2.b(this.b, c2681Zu.b) && this.c == c2681Zu.c;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendHeartbeat(to=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", seq=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
