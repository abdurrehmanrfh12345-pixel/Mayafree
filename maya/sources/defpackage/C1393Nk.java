package defpackage;

import android.util.Range;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: Nk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1393Nk {
    public static final Range f;
    public static final Range g;
    public final Range a;
    public final int b;
    public final int c;
    public final Range d;
    public final int e;

    static {
        Integer valueOf = Integer.valueOf(Reader.READ_DONE);
        f = new Range(0, valueOf);
        g = new Range(0, valueOf);
        C6484p5 a = a();
        a.f = 0;
        a.g();
    }

    public C1393Nk(Range range, int i, int i2, Range range2, int i3) {
        this.a = range;
        this.b = i;
        this.c = i2;
        this.d = range2;
        this.e = i3;
    }

    public static C6484p5 a() {
        C6484p5 c6484p5 = new C6484p5(3, false);
        c6484p5.c = -1;
        c6484p5.d = -1;
        c6484p5.f = -1;
        Range range = f;
        if (range == null) {
            throw new NullPointerException("Null bitrate");
        }
        c6484p5.b = range;
        Range range2 = g;
        if (range2 == null) {
            throw new NullPointerException("Null sampleRate");
        }
        c6484p5.e = range2;
        return c6484p5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1393Nk)) {
            return false;
        }
        C1393Nk c1393Nk = (C1393Nk) obj;
        return this.a.equals(c1393Nk.a) && this.b == c1393Nk.b && this.c == c1393Nk.c && this.d.equals(c1393Nk.d) && this.e == c1393Nk.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioSpec{bitrate=");
        sb.append(this.a);
        sb.append(", sourceFormat=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", sampleRate=");
        sb.append(this.d);
        sb.append(", channelCount=");
        return AbstractC5894mj.m(sb, this.e, "}");
    }
}
