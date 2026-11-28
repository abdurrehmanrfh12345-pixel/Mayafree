package defpackage;

import java.util.Arrays;
import java.util.Set;

/* renamed from: Py0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1658Py0 {
    public static final Set d = AbstractC7835uU1.h("factual_error", "time_sensitive", "unanswered");
    public volatile boolean a = false;
    public final InterfaceC0543Ff0 b;
    public long c;

    public C1658Py0(C1259Mc1 c1259Mc1) {
        this.b = c1259Mc1;
    }

    public final void a(C1554Oy0 c1554Oy0, long j, EnumC7033rH1 enumC7033rH1, long j2, boolean z) {
        String f;
        if (this.a) {
            float f2 = c1554Oy0.a;
            if (f2 < 0.9f) {
                f = AbstractC1815Rl1.g("score ", String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1)), " < 0.9");
            } else if (enumC7033rH1 == EnumC7033rH1.MEDIA) {
                f = "media playing";
            } else if (enumC7033rH1 == EnumC7033rH1.MAYA_SPEAKING) {
                f = "already speaking";
            } else if (enumC7033rH1 == EnumC7033rH1.CONVERSATION && !z) {
                f = "conversation in progress and she wasn't named";
            } else if (j2 < 1500) {
                f = AbstractC1815Rl1.f(j2, "only ", "ms of silence");
            } else {
                long j3 = j - this.c;
                f = j3 < 600000 ? AbstractC1815Rl1.f(j3 / 1000, "last interjection was ", "s ago") : AbstractC2396Xa2.p(c1554Oy0.d) ? "nothing to say" : null;
            }
            if (f != null) {
                return;
            }
            this.c = j;
            try {
                this.b.l(c1554Oy0.d);
            } catch (Throwable unused) {
            }
        }
    }
}
