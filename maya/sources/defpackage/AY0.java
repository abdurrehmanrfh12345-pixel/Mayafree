package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class AY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ArrayList R;
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AY0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AY0(cs, this.T, this.U);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0012, B:7:0x00af, B:9:0x00b5, B:13:0x00c4, B:15:0x00c8, B:19:0x0024, B:20:0x0094, B:29:0x007d), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b5 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0012, B:7:0x00af, B:9:0x00b5, B:13:0x00c4, B:15:0x00c8, B:19:0x0024, B:20:0x0094, B:29:0x007d), top: B:2:0x000c }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ArrayList arrayList;
        AbstractC0523Fa0 abstractC0523Fa0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        String str = this.U;
        MayaForegroundService mayaForegroundService = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                Iterable<PC> iterable = (Iterable) OC.k.v(mayaForegroundService.getApplicationContext()).f.N.getValue();
                arrayList = new ArrayList(UK.t(iterable, 10));
                for (PC pc : iterable) {
                    arrayList.add(new C1727Qp1(Boolean.valueOf(pc.a), pc.b));
                }
                mayaForegroundService.F2(new QC(str, false, false));
                M92 m92 = MayaForegroundService.P5;
                Boolean bool = Boolean.TRUE;
                m92.getClass();
                m92.j(null, bool);
                IW1 d = IW1.g.d(mayaForegroundService.getApplicationContext());
                this.R = arrayList;
                this.S = 1;
                obj = AbstractC7070rQ2.i(d.f, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    abstractC0523Fa0 = (AbstractC0523Fa0) obj;
                    if (!(abstractC0523Fa0 instanceof C0419Ea0)) {
                        QC qc = new QC(((C0419Ea0) abstractC0523Fa0).a, true, false);
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        mayaForegroundService.F2(qc);
                    } else if (abstractC0523Fa0 instanceof C0315Da0) {
                        QC qc2 = new QC("[chat] " + ((C0315Da0) abstractC0523Fa0).a, true, false);
                        C3160bo0 c3160bo02 = MayaForegroundService.p5;
                        mayaForegroundService.F2(qc2);
                    }
                    M92 m922 = MayaForegroundService.P5;
                    Boolean bool2 = Boolean.FALSE;
                    m922.getClass();
                    m922.j(null, bool2);
                    return C0589Fq2.a;
                }
                arrayList = this.R;
                LX2.c(obj);
            }
            C1147La0 c1147La0 = new C1147La0(((V41) obj).a);
            this.R = null;
            this.S = 2;
            obj = KX2.h(AbstractC7349sY.b, new C0731Ha0(c1147La0, arrayList, str, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            abstractC0523Fa0 = (AbstractC0523Fa0) obj;
            if (!(abstractC0523Fa0 instanceof C0419Ea0)) {
            }
            M92 m9222 = MayaForegroundService.P5;
            Boolean bool22 = Boolean.FALSE;
            m9222.getClass();
            m9222.j(null, bool22);
            return C0589Fq2.a;
        } catch (Throwable th) {
            M92 m923 = MayaForegroundService.P5;
            Boolean bool3 = Boolean.FALSE;
            m923.getClass();
            m923.j(null, bool3);
            throw th;
        }
    }
}
