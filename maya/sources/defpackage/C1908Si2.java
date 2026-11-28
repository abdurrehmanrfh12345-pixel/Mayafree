package defpackage;

import java.util.List;

/* renamed from: Si2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1908Si2 extends AbstractC2220Vi2 {
    public final int a;
    public final List b;

    public C1908Si2(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1908Si2)) {
            return false;
        }
        C1908Si2 c1908Si2 = (C1908Si2) obj;
        return this.a == c1908Si2.a && TX2.b(this.b, c1908Si2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "StillRunning(seconds=" + this.a + ", pids=" + this.b + ")";
    }
}
