package defpackage;

import java.util.Collections;
import java.util.List;

/* renamed from: Hl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774Hl {
    public final AbstractC4842iW a;
    public final List b;
    public final String c;
    public final int d;
    public final V10 e;

    public C0774Hl(AbstractC4842iW abstractC4842iW, List list, String str, int i, V10 v10) {
        this.a = abstractC4842iW;
        this.b = list;
        this.c = str;
        this.d = i;
        this.e = v10;
    }

    public static C6484p5 a(AbstractC4842iW abstractC4842iW) {
        C6484p5 c6484p5 = new C6484p5(5, false);
        if (abstractC4842iW == null) {
            throw new NullPointerException("Null surface");
        }
        c6484p5.b = abstractC4842iW;
        List emptyList = Collections.emptyList();
        if (emptyList == null) {
            throw new NullPointerException("Null sharedSurfaces");
        }
        c6484p5.c = emptyList;
        c6484p5.d = null;
        c6484p5.e = -1;
        c6484p5.f = V10.d;
        return c6484p5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0774Hl)) {
            return false;
        }
        C0774Hl c0774Hl = (C0774Hl) obj;
        if (this.a.equals(c0774Hl.a) && this.b.equals(c0774Hl.b)) {
            String str = c0774Hl.c;
            String str2 = this.c;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.d == c0774Hl.d && this.e.equals(c0774Hl.e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return ((((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
