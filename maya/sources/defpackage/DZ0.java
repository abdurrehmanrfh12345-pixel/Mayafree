package defpackage;

import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public MayaForegroundService S;
    public String T;
    public C4632hg0 U;
    public int V;
    public final /* synthetic */ MayaForegroundService W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C4632hg0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DZ0(MayaForegroundService mayaForegroundService, String str, String str2, C4632hg0 c4632hg0, CS cs) {
        super(2, cs);
        this.W = mayaForegroundService;
        this.X = str;
        this.Y = str2;
        this.Z = c4632hg0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DZ0(this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0085  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int intValue;
        MayaForegroundService mayaForegroundService;
        int i;
        String str;
        C4632hg0 c4632hg0;
        String c;
        String r2;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.V;
        if (i2 == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            CZ0 cz0 = new CZ0(null, this.W, this.X);
            this.V = 1;
            obj = KX2.h(lv, cz0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.R;
                c4632hg0 = this.U;
                str = this.T;
                mayaForegroundService = this.S;
                LX2.c(obj);
                C1727Qp1 c1727Qp1 = new C1727Qp1("name", str);
                C1727Qp1 c1727Qp12 = new C1727Qp1("count", String.valueOf(i));
                C1727Qp1 c1727Qp13 = new C1727Qp1("scanned", String.valueOf(c4632hg0.a));
                C6909qm2 c6909qm2 = C6909qm2.a;
                c = C6909qm2.c(i <= 0 ? "serviceGalleryOpening" : "serviceGalleryEmpty", new C1727Qp1[0]);
                if (c == null) {
                    c = "";
                }
                C1727Qp1[] c1727Qp1Arr = {c1727Qp1, c1727Qp12, c1727Qp13, new C1727Qp1("outcome", c)};
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                mayaForegroundService.getClass();
                r2 = MayaForegroundService.r2("serviceGalleryDone", c1727Qp1Arr);
                if (r2 != null && (u41 = mayaForegroundService.O) != null) {
                    U41.V(u41, r2, false, false, 6);
                }
                intValue = i;
                if (intValue > 0) {
                    M92 m92 = AbstractC1331Mu1.a;
                    AbstractC1331Mu1.a(this.W.getApplicationContext(), this.X);
                    MayaForegroundService mayaForegroundService2 = this.W;
                    MayaForegroundService.c0(mayaForegroundService2, 7342, AbstractC8320wQ2.h(mayaForegroundService2, R.string.system_faces_photos_title, this.Y), AbstractC8320wQ2.g(this.W, R.plurals.system_faces_photos_found, intValue, Arrays.copyOf(new Object[]{String.valueOf(intValue)}, 1)));
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    if (MainActivity.l0) {
                        M92 m922 = MainActivity.m0;
                        m922.getClass();
                        m922.j(null, "photos_of");
                    }
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        intValue = ((Number) obj).intValue();
        mayaForegroundService = this.W;
        if (mayaForegroundService.O != null) {
            String str2 = this.Y;
            C4632hg0 c4632hg02 = this.Z;
            this.S = mayaForegroundService;
            this.T = str2;
            this.U = c4632hg02;
            this.R = intValue;
            this.V = 2;
            if (mayaForegroundService.w1(6000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            i = intValue;
            str = str2;
            c4632hg0 = c4632hg02;
            C1727Qp1 c1727Qp14 = new C1727Qp1("name", str);
            C1727Qp1 c1727Qp122 = new C1727Qp1("count", String.valueOf(i));
            C1727Qp1 c1727Qp132 = new C1727Qp1("scanned", String.valueOf(c4632hg0.a));
            C6909qm2 c6909qm22 = C6909qm2.a;
            c = C6909qm2.c(i <= 0 ? "serviceGalleryOpening" : "serviceGalleryEmpty", new C1727Qp1[0]);
            if (c == null) {
            }
            C1727Qp1[] c1727Qp1Arr2 = {c1727Qp14, c1727Qp122, c1727Qp132, new C1727Qp1("outcome", c)};
            C3160bo0 c3160bo02 = MayaForegroundService.p5;
            mayaForegroundService.getClass();
            r2 = MayaForegroundService.r2("serviceGalleryDone", c1727Qp1Arr2);
            if (r2 != null) {
                U41.V(u41, r2, false, false, 6);
            }
            intValue = i;
        }
        if (intValue > 0) {
        }
        return C0589Fq2.a;
    }
}
