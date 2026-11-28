package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Kk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1082Kk {
    public final C1293Ml a;
    public final int b;
    public final Size c;
    public final V10 d;
    public final List e;
    public final InterfaceC5814mP f;
    public final Range g;

    public C1082Kk(C1293Ml c1293Ml, int i, Size size, V10 v10, ArrayList arrayList, InterfaceC5814mP interfaceC5814mP, Range range) {
        if (c1293Ml == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.a = c1293Ml;
        this.b = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        if (v10 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.d = v10;
        this.e = arrayList;
        this.f = interfaceC5814mP;
        this.g = range;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1082Kk)) {
            return false;
        }
        C1082Kk c1082Kk = (C1082Kk) obj;
        if (this.a.equals(c1082Kk.a) && this.b == c1082Kk.b && this.c.equals(c1082Kk.c) && this.d.equals(c1082Kk.d) && this.e.equals(c1082Kk.e)) {
            InterfaceC5814mP interfaceC5814mP = c1082Kk.f;
            InterfaceC5814mP interfaceC5814mP2 = this.f;
            if (interfaceC5814mP2 != null ? interfaceC5814mP2.equals(interfaceC5814mP) : interfaceC5814mP == null) {
                Range range = c1082Kk.g;
                Range range2 = this.g;
                if (range2 == null) {
                    if (range == null) {
                        return true;
                    }
                } else if (range2.equals(range)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        InterfaceC5814mP interfaceC5814mP = this.f;
        int hashCode2 = (hashCode ^ (interfaceC5814mP == null ? 0 : interfaceC5814mP.hashCode())) * 1000003;
        Range range = this.g;
        return hashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", dynamicRange=" + this.d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f + ", targetFrameRate=" + this.g + "}";
    }
}
