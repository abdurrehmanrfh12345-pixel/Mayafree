package defpackage;

import android.util.Size;

/* renamed from: Sk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1913Sk {
    public final String a;
    public final Class b;
    public final C4836iU1 c;
    public final InterfaceC6683ps2 d;
    public final Size e;

    public C1913Sk(String str, Class cls, C4836iU1 c4836iU1, InterfaceC6683ps2 interfaceC6683ps2, Size size) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.a = str;
        this.b = cls;
        if (c4836iU1 == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.c = c4836iU1;
        if (interfaceC6683ps2 == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.d = interfaceC6683ps2;
        this.e = size;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1913Sk)) {
            return false;
        }
        C1913Sk c1913Sk = (C1913Sk) obj;
        if (this.a.equals(c1913Sk.a) && this.b.equals(c1913Sk.b) && this.c.equals(c1913Sk.c) && this.d.equals(c1913Sk.d)) {
            Size size = c1913Sk.e;
            Size size2 = this.e;
            if (size2 == null) {
                if (size == null) {
                    return true;
                }
            } else if (size2.equals(size)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        return hashCode ^ (size == null ? 0 : size.hashCode());
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.a + ", useCaseType=" + this.b + ", sessionConfig=" + this.c + ", useCaseConfig=" + this.d + ", surfaceResolution=" + this.e + "}";
    }
}
