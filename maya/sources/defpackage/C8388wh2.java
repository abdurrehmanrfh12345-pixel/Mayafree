package defpackage;

import com.getmaya.android.R;

/* renamed from: wh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8388wh2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3134bh2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8388wh2(C3134bh2 c3134bh2, int i) {
        super(3);
        this.O = i;
        this.P = c3134bh2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String g;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC1073Kh2.f(0, to, p13.h(R.string.toolsui_term_dropped, new Object[]{String.valueOf(this.P.i.e)}, to));
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    long j = this.P.j;
                    if (j >= 1048576) {
                        long j2 = 10;
                        long j3 = (j * j2) / 1048576;
                        g = (j3 / j2) + "." + (j3 % j2) + " MB";
                    } else {
                        g = j >= 1024 ? AbstractC5894mj.g(j / 1024, " KB") : AbstractC5894mj.g(j, " B");
                    }
                    AbstractC1073Kh2.f(0, to2, p13.h(R.string.toolsui_term_skipped, new Object[]{g}, to2));
                }
                return C0589Fq2.a;
        }
    }
}
