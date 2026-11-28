package defpackage;

import android.window.BackEvent;

/* renamed from: tn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7659tn {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public C7659tn(BackEvent backEvent) {
        C3119be c3119be = C3119be.a;
        float d = c3119be.d(backEvent);
        float e = c3119be.e(backEvent);
        float b = c3119be.b(backEvent);
        int c = c3119be.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(", swipeEdge=");
        return AbstractC5894mj.l(sb, this.d, '}');
    }
}
