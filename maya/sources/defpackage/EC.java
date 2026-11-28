package defpackage;

/* loaded from: classes2.dex */
public final class EC extends CC {
    static {
        new CC((char) 1, (char) 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (defpackage.TX2.c(r2.N, r2.O) > 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj instanceof EC) {
            char c = this.N;
            char c2 = this.O;
            if (TX2.c(c, c2) > 0) {
                EC ec = (EC) obj;
            }
            EC ec2 = (EC) obj;
            if (c == ec2.N && c2 == ec2.O) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        char c = this.N;
        char c2 = this.O;
        if (TX2.c(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    public final String toString() {
        return this.N + ".." + this.O;
    }
}
