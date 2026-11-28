package defpackage;

import android.util.Range;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;

/* renamed from: Zl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2645Zl {
    public static final Range e;
    public static final Range f;
    public static final WW g;
    public final WW a;
    public final Range b;
    public final Range c;
    public final int d;

    static {
        Integer valueOf = Integer.valueOf(Reader.READ_DONE);
        e = new Range(0, valueOf);
        f = new Range(0, valueOf);
        C0254Cl c0254Cl = C0254Cl.e;
        g = WW.j(Arrays.asList(c0254Cl, C0254Cl.d, C0254Cl.c), new C4901il(c0254Cl, 1));
    }

    public C2645Zl(WW ww, Range range, Range range2, int i) {
        this.a = ww;
        this.b = range;
        this.c = range2;
        this.d = i;
    }

    public static C1476Oe2 a() {
        C1476Oe2 c1476Oe2 = new C1476Oe2(6);
        c1476Oe2.z(g);
        Range range = e;
        if (range == null) {
            throw new NullPointerException("Null frameRate");
        }
        c1476Oe2.P = range;
        Range range2 = f;
        if (range2 == null) {
            throw new NullPointerException("Null bitrate");
        }
        c1476Oe2.Q = range2;
        c1476Oe2.R = -1;
        return c1476Oe2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2645Zl)) {
            return false;
        }
        C2645Zl c2645Zl = (C2645Zl) obj;
        return this.a.equals(c2645Zl.a) && this.b.equals(c2645Zl.b) && this.c.equals(c2645Zl.c) && this.d == c2645Zl.d;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoSpec{qualitySelector=");
        sb.append(this.a);
        sb.append(", frameRate=");
        sb.append(this.b);
        sb.append(", bitrate=");
        sb.append(this.c);
        sb.append(", aspectRatio=");
        return AbstractC5894mj.m(sb, this.d, "}");
    }
}
