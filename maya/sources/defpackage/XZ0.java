package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class XZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XZ0(MayaForegroundService mayaForegroundService, String str, String str2, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XZ0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            WZ0 wz0 = new WZ0(null, this.S, this.U);
            this.R = 1;
            obj = KX2.h(lv, wz0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        byte[] bArr = (byte[]) obj;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (bArr == null) {
            MayaForegroundService mayaForegroundService = this.S;
            QC qc = new QC("[error] Ye photo padh nahi paayi — koi aur try karo", true, false);
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            mayaForegroundService.F2(qc);
            return c0589Fq2;
        }
        EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.D5.getValue();
        if (enumC5732m41 == EnumC5732m41.P || enumC5732m41 == EnumC5732m41.Q) {
            U41 u41 = this.S.O;
            if (u41 != null) {
                String str = this.T;
                InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
                (interfaceC3945ew2 != null ? interfaceC3945ew2 : null).k(str, bArr);
            }
        } else {
            this.S.a3 = bArr;
            this.S.b3 = this.T;
            this.S.i2 = false;
            MayaForegroundService.g3(this.S, false, false, 3);
        }
        return c0589Fq2;
    }
}
