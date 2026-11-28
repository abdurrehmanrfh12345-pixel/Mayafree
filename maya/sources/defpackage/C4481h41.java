package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: h41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4481h41 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U41 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4481h41(U41 u41, int i) {
        super(2);
        this.O = i;
        this.P = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        boolean z = false;
        switch (this.O) {
            case 0:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                WW0 ww0 = this.P.c;
                ww0.getClass();
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                ww0.a.getClass();
                File file = W5.a;
                W5.c("STT gone why=" + ((EnumC7166ro2) obj) + " deepgram=" + booleanValue);
                return C0589Fq2.a;
            case 1:
                String str = (String) obj;
                long longValue = ((Number) obj2).longValue();
                U41 u41 = this.P;
                C1552Ox2 c1552Ox2 = u41.e0;
                long max = Math.max(c1552Ox2.C, c1552Ox2.D);
                if (longValue > 0 && max > 0 && longValue <= max + 800 && U41.i(u41, str, false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                MayaForegroundService mayaForegroundService = this.P.c.a;
                KX2.d(mayaForegroundService.N, null, 0, new C4102fZ0(mayaForegroundService, (A7) obj, (String) obj2, null), 3);
                return C0589Fq2.a;
            default:
                String str2 = (String) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                U41 u412 = this.P;
                u412.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                u412.r.b(currentTimeMillis, str2);
                u412.s.a(currentTimeMillis, false);
                C8741y7 c8741y7 = u412.Y;
                if (c8741y7 != null && u412.v) {
                    KX2.d(u412.l, null, 0, new P41(u412, booleanValue2, str2, c8741y7, null), 3);
                }
                return C0589Fq2.a;
        }
    }
}
