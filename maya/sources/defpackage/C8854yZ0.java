package defpackage;

import android.content.Context;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: yZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8854yZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public MayaForegroundService R;
    public InterfaceC8370wd0 S;
    public C8245w8 T;
    public int U;
    public final /* synthetic */ InterfaceC8370wd0 V;
    public final /* synthetic */ MayaForegroundService W;
    public final /* synthetic */ C8245w8 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8854yZ0(InterfaceC8370wd0 interfaceC8370wd0, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        C8245w8 c8245w8 = C8245w8.a;
        this.V = interfaceC8370wd0;
        this.W = mayaForegroundService;
        this.X = c8245w8;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8854yZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8854yZ0(this.V, this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x010e  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC8370wd0 interfaceC8370wd0;
        InterfaceC8370wd0 interfaceC8370wd02;
        MayaForegroundService mayaForegroundService;
        MayaForegroundService mayaForegroundService2;
        C8245w8 c8245w8;
        String r2;
        U41 u41;
        String c;
        String r22;
        U41 u412;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            interfaceC8370wd0 = this.V;
            if (interfaceC8370wd0 instanceof C7620td0) {
                mayaForegroundService2 = this.W;
                if (mayaForegroundService2.O != null) {
                    C8245w8 c8245w82 = this.X;
                    this.R = mayaForegroundService2;
                    this.S = interfaceC8370wd0;
                    this.T = c8245w82;
                    this.U = 1;
                    if (mayaForegroundService2.w1(6000L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8245w8 = c8245w82;
                    C7620td0 c7620td0 = (C7620td0) interfaceC8370wd0;
                    C6121nd0 c6121nd0 = c7620td0.a;
                    C1727Qp1 c1727Qp1 = new C1727Qp1("name", c6121nd0.c);
                    C1727Qp1 c1727Qp12 = new C1727Qp1("folder", c6121nd0.a.b);
                    int i2 = c7620td0.b;
                    c8245w8.getClass();
                    C1727Qp1[] c1727Qp1Arr = {c1727Qp1, c1727Qp12, new C1727Qp1("reason", C8245w8.b(i2)), new C1727Qp1("found", String.valueOf(c7620td0.e)), new C1727Qp1("album", AbstractC1564Pa2.v0(c7620td0.a.d, '/'))};
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    mayaForegroundService2.getClass();
                    r2 = MayaForegroundService.r2("serviceAlbumStopped", c1727Qp1Arr);
                    if (r2 != null) {
                        U41.V(u41, r2, false, false, 6);
                    }
                }
            } else if (interfaceC8370wd0 instanceof C7370sd0) {
                MayaForegroundService mayaForegroundService3 = this.W;
                if (mayaForegroundService3.O != null) {
                    this.R = mayaForegroundService3;
                    this.S = interfaceC8370wd0;
                    this.U = 2;
                    if (mayaForegroundService3.w1(6000L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC8370wd02 = interfaceC8370wd0;
                    mayaForegroundService = mayaForegroundService3;
                    C7370sd0 c7370sd0 = (C7370sd0) interfaceC8370wd02;
                    C6121nd0 c6121nd02 = c7370sd0.a;
                    C1727Qp1 c1727Qp13 = new C1727Qp1("name", c6121nd02.c);
                    C1727Qp1 c1727Qp14 = new C1727Qp1("folder", c6121nd02.a.b);
                    C1727Qp1 c1727Qp15 = new C1727Qp1("found", String.valueOf(c7370sd0.c));
                    C1727Qp1 c1727Qp16 = new C1727Qp1("album", AbstractC1564Pa2.v0(c7370sd0.a.d, '/'));
                    C1727Qp1 c1727Qp17 = new C1727Qp1("count", String.valueOf(c7370sd0.d));
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    c = C6909qm2.c(c7370sd0.d <= 0 ? "serviceGalleryOpening" : "serviceGalleryEmpty", new C1727Qp1[0]);
                    if (c == null) {
                    }
                    C1727Qp1[] c1727Qp1Arr2 = {c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, c1727Qp17, new C1727Qp1("outcome", c)};
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    mayaForegroundService.getClass();
                    r22 = MayaForegroundService.r2("serviceAlbumDone", c1727Qp1Arr2);
                    if (r22 != null) {
                        U41.V(u412, r22, false, false, 6);
                    }
                }
                if (((C7370sd0) this.V).d > 0) {
                }
            }
            return C0589Fq2.a;
        }
        if (i == 1) {
            c8245w8 = this.T;
            interfaceC8370wd0 = this.S;
            mayaForegroundService2 = this.R;
            LX2.c(obj);
            C7620td0 c7620td02 = (C7620td0) interfaceC8370wd0;
            C6121nd0 c6121nd03 = c7620td02.a;
            C1727Qp1 c1727Qp18 = new C1727Qp1("name", c6121nd03.c);
            C1727Qp1 c1727Qp122 = new C1727Qp1("folder", c6121nd03.a.b);
            int i22 = c7620td02.b;
            c8245w8.getClass();
            C1727Qp1[] c1727Qp1Arr3 = {c1727Qp18, c1727Qp122, new C1727Qp1("reason", C8245w8.b(i22)), new C1727Qp1("found", String.valueOf(c7620td02.e)), new C1727Qp1("album", AbstractC1564Pa2.v0(c7620td02.a.d, '/'))};
            C3160bo0 c3160bo03 = MayaForegroundService.p5;
            mayaForegroundService2.getClass();
            r2 = MayaForegroundService.r2("serviceAlbumStopped", c1727Qp1Arr3);
            if (r2 != null && (u41 = mayaForegroundService2.O) != null) {
                U41.V(u41, r2, false, false, 6);
            }
            return C0589Fq2.a;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC8370wd02 = this.S;
        mayaForegroundService = this.R;
        LX2.c(obj);
        C7370sd0 c7370sd02 = (C7370sd0) interfaceC8370wd02;
        C6121nd0 c6121nd022 = c7370sd02.a;
        C1727Qp1 c1727Qp132 = new C1727Qp1("name", c6121nd022.c);
        C1727Qp1 c1727Qp142 = new C1727Qp1("folder", c6121nd022.a.b);
        C1727Qp1 c1727Qp152 = new C1727Qp1("found", String.valueOf(c7370sd02.c));
        C1727Qp1 c1727Qp162 = new C1727Qp1("album", AbstractC1564Pa2.v0(c7370sd02.a.d, '/'));
        C1727Qp1 c1727Qp172 = new C1727Qp1("count", String.valueOf(c7370sd02.d));
        C6909qm2 c6909qm22 = C6909qm2.a;
        c = C6909qm2.c(c7370sd02.d <= 0 ? "serviceGalleryOpening" : "serviceGalleryEmpty", new C1727Qp1[0]);
        if (c == null) {
            c = "";
        }
        C1727Qp1[] c1727Qp1Arr22 = {c1727Qp132, c1727Qp142, c1727Qp152, c1727Qp162, c1727Qp172, new C1727Qp1("outcome", c)};
        C3160bo0 c3160bo022 = MayaForegroundService.p5;
        mayaForegroundService.getClass();
        r22 = MayaForegroundService.r2("serviceAlbumDone", c1727Qp1Arr22);
        if (r22 != null && (u412 = mayaForegroundService.O) != null) {
            U41.V(u412, r22, false, false, 6);
        }
        if (((C7370sd0) this.V).d > 0) {
            M92 m92 = AbstractC1331Mu1.a;
            Context applicationContext = this.W.getApplicationContext();
            C6121nd0 c6121nd04 = ((C7370sd0) this.V).a;
            AbstractC1331Mu1.b(applicationContext, c6121nd04.b, c6121nd04.d);
            MayaForegroundService mayaForegroundService4 = this.W;
            MayaForegroundService.c0(mayaForegroundService4, 7343, AbstractC8320wQ2.h(mayaForegroundService4, R.string.system_faces_photos_title, ((C7370sd0) this.V).a.c), AbstractC8320wQ2.h(this.W, R.string.system_faces_album_done, String.valueOf(((C7370sd0) this.V).d), AbstractC1564Pa2.v0(((C7370sd0) this.V).a.d, '/')));
            C1310Mp0 c1310Mp0 = MainActivity.k0;
            if (MainActivity.l0) {
                M92 m922 = MainActivity.m0;
                m922.getClass();
                m922.j(null, "photos_of");
            }
        }
        return C0589Fq2.a;
    }
}
