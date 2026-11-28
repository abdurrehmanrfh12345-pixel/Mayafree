package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: cP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3311cP1 {
    public final int a;
    public final AccessibilityNodeInfo b;
    public final C1937Sq c;
    public final String d;
    public final String e;

    public C3311cP1(int i, AccessibilityNodeInfo accessibilityNodeInfo, C1937Sq c1937Sq, String str, String str2) {
        this.a = i;
        this.b = accessibilityNodeInfo;
        this.c = c1937Sq;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3311cP1)) {
            return false;
        }
        C3311cP1 c3311cP1 = (C3311cP1) obj;
        return this.a == c3311cP1.a && TX2.b(this.b, c3311cP1.b) && TX2.b(this.c, c3311cP1.c) && TX2.b(this.d, c3311cP1.d) && TX2.b(this.e, c3311cP1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31, this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(handle=");
        sb.append(this.a);
        sb.append(", node=");
        sb.append(this.b);
        sb.append(", box=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", fingerprint=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
