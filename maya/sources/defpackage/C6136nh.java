package defpackage;

import android.content.Intent;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: nh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6136nh extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2663Zp1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6136nh(int i, C2663Zp1 c2663Zp1) {
        super(1);
        this.O = i;
        this.P = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Intent intent;
        int i = 1;
        switch (this.O) {
            case 0:
                ((Boolean) obj).getClass();
                AbstractC4244g8.o(1, this.P);
                return C0589Fq2.a;
            case 1:
                ((Boolean) obj).getClass();
                AbstractC4244g8.o(1, this.P);
                return C0589Fq2.a;
            case 2:
                AbstractC4244g8.o(1, this.P);
                return C0589Fq2.a;
            case 3:
                int intValue = ((Number) obj).intValue();
                C2663Zp1 c2663Zp1 = this.P;
                int i2 = intValue * 25;
                return new C6390oi(new Integer[]{Integer.valueOf(c2663Zp1.h() + i2), Integer.valueOf(c2663Zp1.h() - i2)}, 0);
            case 4:
                AbstractC8106vZ2.a = new C4635hh(5, this.P);
                return new C1565Pb(i);
            case 5:
                this.P.i(((Number) obj).intValue());
                return C0589Fq2.a;
            case 6:
                this.P.i(((Number) FK0.a.get(((Number) obj).intValue())).intValue());
                return C0589Fq2.a;
            case 7:
                C2663Zp1 c2663Zp12 = this.P;
                AbstractC7074rR2.s(c2663Zp12.h() + 1, c2663Zp12);
                return C0589Fq2.a;
            case 8:
                G2 g2 = (G2) obj;
                if (g2.N == -1 && (intent = g2.O) != null) {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService.Z6 = intent;
                }
                AbstractC7074rR2.s(this.P.h() + 1, this.P);
                return C0589Fq2.a;
            case 9:
                this.P.i(((Number) obj).intValue());
                return C0589Fq2.a;
            case 10:
                this.P.i(((Number) obj).intValue());
                return C0589Fq2.a;
            case 11:
                this.P.i((int) ((Number) obj).floatValue());
                return C0589Fq2.a;
            default:
                this.P.i((int) ((Number) obj).floatValue());
                return C0589Fq2.a;
        }
    }
}
