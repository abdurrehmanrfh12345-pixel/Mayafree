package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: iT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4831iT0 {
    public final AccessibilityNodeInfo a;
    public final C2177Uy b;

    public C4831iT0(AccessibilityNodeInfo accessibilityNodeInfo, C2177Uy c2177Uy) {
        this.a = accessibilityNodeInfo;
        this.b = c2177Uy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4831iT0)) {
            return false;
        }
        C4831iT0 c4831iT0 = (C4831iT0) obj;
        return TX2.b(this.a, c4831iT0.a) && TX2.b(this.b, c4831iT0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NodeCandidate(node=" + this.a + ", candidate=" + this.b + ")";
    }
}
