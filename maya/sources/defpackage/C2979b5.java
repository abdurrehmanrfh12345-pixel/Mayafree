package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: b5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2979b5 {
    public final Y4 a;
    public final InterfaceC0543Ff0 b;
    public volatile String c;
    public C4913io d = new C4913io();
    public final C7413so e = new Object();
    public final WG1 f = new WG1();
    public final C3230c50[] g;
    public final ArrayList h;

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, so] */
    public C2979b5(Y4 y4, C9202zx2 c9202zx2) {
        this.a = y4;
        this.b = c9202zx2;
        C3230c50[] c3230c50Arr = new C3230c50[3];
        for (int i = 0; i < 3; i++) {
            c3230c50Arr[i] = new C3230c50(1000L);
        }
        this.g = c3230c50Arr;
        this.h = new ArrayList();
    }

    public static String c(float f) {
        return Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public final void a(String str) {
        if (this.c != null) {
            return;
        }
        this.c = str;
        this.h.clear();
        try {
            this.b.l("BARGE aec3 off why=".concat(XU2.i(str)));
        } catch (Throwable unused) {
        }
    }

    public final boolean b() {
        return this.c == null;
    }

    public final String d() {
        String c = c(this.a.j);
        float f = this.a.j;
        if (!Float.isNaN(f)) {
            f += Z4.D.i;
        }
        String c2 = c(f);
        String c3 = c(this.a.k);
        String c4 = c(this.a.l);
        String c5 = c(this.a.u);
        long j = this.a.n;
        long j2 = this.a.s;
        long j3 = this.a.b.d.l;
        int i = this.a.b.n;
        String engine = this.a.a.getEngine();
        String c6 = c(this.a.m);
        long j4 = this.a.p;
        int i2 = this.a.q;
        int i3 = this.a.r;
        int i4 = this.a.w;
        String c7 = c(this.a.x);
        Y4 y4 = this.a;
        C6723q20 c6723q20 = y4.v;
        int i5 = c6723q20.u;
        int i6 = c6723q20.w;
        String c8 = c(y4.y);
        int i7 = this.a.h;
        StringBuilder o = AbstractC8195vw.o(" aec_delay_ms=", c, " delay_ms=", c2, " erle_db=");
        AbstractC3637di0.o(o, c3, " erl_db=", c4, " room_db=");
        o.append(c5);
        o.append(" processed=");
        o.append(j);
        YK1.f(o, " render_active=", j2, " dropped_ref=");
        o.append(j3);
        o.append(" lost_events=");
        o.append(i);
        AbstractC3637di0.o(o, " engine=", engine, " block_us=", c6);
        YK1.f(o, " idle_frames=", j4, " restarts=");
        AbstractC8195vw.x(o, i2, " concurrent=", i3, " echo_shift_ms=");
        AbstractC8195vw.t(i4, " echo_heard_ms=", c7, " echo_moves=", o);
        AbstractC8195vw.x(o, i5, " echo_rebases=", i6, " echo_confirmed_ms=");
        o.append(c8);
        o.append(" delay_in_use_ms=");
        o.append(i7);
        return o.toString();
    }
}
