package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: Jl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0982Jl {
    public static final C0982Jl d = new C0982Jl(0, 2, null);
    public static final Set e = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));
    public static final C8567xQ f = new C8567xQ(new C0982Jl(0, 1, null));
    public final int a;
    public final int b;
    public final C1813Rl c;

    public C0982Jl(int i, int i2, C1813Rl c1813Rl) {
        this.a = i;
        if (i2 == 0) {
            throw new NullPointerException("Null streamState");
        }
        this.b = i2;
        this.c = c1813Rl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0982Jl)) {
            return false;
        }
        C0982Jl c0982Jl = (C0982Jl) obj;
        if (this.a == c0982Jl.a && AbstractC8195vw.a(this.b, c0982Jl.b)) {
            C1813Rl c1813Rl = c0982Jl.c;
            C1813Rl c1813Rl2 = this.c;
            if (c1813Rl2 == null) {
                if (c1813Rl == null) {
                    return true;
                }
            } else if (c1813Rl2.equals(c1813Rl)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int C = (((this.a ^ 1000003) * 1000003) ^ AbstractC8195vw.C(this.b)) * 1000003;
        C1813Rl c1813Rl = this.c;
        return (c1813Rl == null ? 0 : c1813Rl.hashCode()) ^ C;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamInfo{id=");
        sb.append(this.a);
        sb.append(", streamState=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "INACTIVE" : "ACTIVE");
        sb.append(", inProgressTransformationInfo=");
        sb.append(this.c);
        sb.append("}");
        return sb.toString();
    }
}
