package defpackage;

import android.util.Size;

/* renamed from: Wk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2329Wk {
    public AbstractC3195bx a = new Object();
    public C5447kw0 b;
    public final Size c;
    public final int d;
    public final int e;
    public final boolean f;
    public final C7222s20 g;
    public final C7222s20 h;

    /* JADX WARN: Type inference failed for: r0v0, types: [bx, java.lang.Object] */
    public C2329Wk(Size size, int i, int i2, boolean z, C7222s20 c7222s20, C7222s20 c7222s202) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = c7222s20;
        this.h = c7222s202;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2329Wk)) {
            return false;
        }
        C2329Wk c2329Wk = (C2329Wk) obj;
        return this.c.equals(c2329Wk.c) && this.d == c2329Wk.d && this.e == c2329Wk.e && this.f == c2329Wk.f && this.g.equals(c2329Wk.g) && this.h.equals(c2329Wk.h);
    }

    public final int hashCode() {
        return ((((((((((this.c.hashCode() ^ 1000003) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ (this.f ? 1231 : 1237)) * (-721379959)) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    public final String toString() {
        return "In{size=" + this.c + ", inputFormat=" + this.d + ", outputFormat=" + this.e + ", virtualCamera=" + this.f + ", imageReaderProxyProvider=null, requestEdge=" + this.g + ", errorEdge=" + this.h + "}";
    }
}
