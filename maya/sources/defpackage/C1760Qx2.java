package defpackage;

/* renamed from: Qx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1760Qx2 {
    public final int a;
    public final Integer b;
    public final boolean c;

    public C1760Qx2(int i, Integer num, boolean z) {
        this.a = i;
        this.b = num;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760Qx2)) {
            return false;
        }
        C1760Qx2 c1760Qx2 = (C1760Qx2) obj;
        return this.a == c1760Qx2.a && TX2.b(this.b, c1760Qx2.b) && this.c == c1760Qx2.c;
    }

    public final int hashCode() {
        int C = AbstractC8195vw.C(this.a) * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.c) + ((C + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "UNKNOWN" : "AUDIO_FILE" : "VOICE_NOTE");
        sb.append(", seconds=");
        sb.append(this.b);
        sb.append(", durationOk=");
        return YK1.c(sb, this.c, ")");
    }
}
