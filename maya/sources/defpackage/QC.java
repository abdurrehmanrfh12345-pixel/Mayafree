package defpackage;

/* loaded from: classes.dex */
public final class QC {
    public final boolean a;
    public final String b;
    public final boolean c;

    public QC(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QC)) {
            return false;
        }
        QC qc = (QC) obj;
        return this.a == qc.a && TX2.b(this.b, qc.b) && this.c == qc.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatMessage(fromMaya=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", partial=");
        return YK1.c(sb, this.c, ")");
    }

    public /* synthetic */ QC(boolean z, String str) {
        this(str, z, false);
    }
}
