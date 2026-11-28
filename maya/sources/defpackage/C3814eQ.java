package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* renamed from: eQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3814eQ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public InterfaceC1367Nd1 S;
    public InterfaceC0439Ef0 T;
    public InterfaceC1367Nd1 U;
    public InterfaceC1367Nd1 V;
    public int W;
    public final /* synthetic */ WP X;
    public final /* synthetic */ YP Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ Context b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC0439Ef0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3814eQ(WP wp, YP yp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.X = wp;
        this.Y = yp;
        this.Z = interfaceC1367Nd1;
        this.a0 = interfaceC1367Nd12;
        this.b0 = context;
        this.c0 = interfaceC1367Nd13;
        this.d0 = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3814eQ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3814eQ(this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009f  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object c;
        Object b;
        Object obj2;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        Throwable a;
        Throwable a2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.W;
        YP yp = this.Y;
        WP wp = this.X;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.a0;
        InterfaceC1367Nd1 interfaceC1367Nd15 = this.Z;
        if (i == 0) {
            LX2.c(obj);
            G03.f(interfaceC1367Nd15, true);
            interfaceC1367Nd14.setValue(null);
            this.W = 1;
            c = wp.c(yp, this);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1367Nd1 = this.V;
                interfaceC1367Nd12 = this.U;
                interfaceC0439Ef0 = this.T;
                interfaceC1367Nd13 = this.S;
                obj2 = this.R;
                LX2.c(obj);
                b = ((SK1) obj).N;
                if (!(b instanceof RK1)) {
                    G03.f(interfaceC1367Nd12, false);
                    interfaceC0439Ef0.a();
                }
                a2 = SK1.a(b);
                if (a2 != null) {
                    G03.f(interfaceC1367Nd12, false);
                    interfaceC1367Nd13.setValue(null);
                    interfaceC1367Nd1.setValue(a2.getMessage());
                }
                c = obj2;
                a = SK1.a(c);
                if (a != null) {
                    G03.f(interfaceC1367Nd15, false);
                    interfaceC1367Nd14.setValue(a.getMessage());
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
            c = ((SK1) obj).N;
        }
        if (!(c instanceof RK1)) {
            JP jp = (JP) c;
            InterfaceC1367Nd1 interfaceC1367Nd16 = this.c0;
            interfaceC1367Nd16.setValue(jp);
            String str = jp.b;
            Context context = this.b0;
            Object systemService = context.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("Maya connector code", str));
            }
            AbstractC3599dY2.h(context, jp.c);
            this.R = c;
            this.S = interfaceC1367Nd16;
            InterfaceC0439Ef0 interfaceC0439Ef02 = this.d0;
            this.T = interfaceC0439Ef02;
            this.U = interfaceC1367Nd15;
            this.V = interfaceC1367Nd14;
            this.W = 2;
            b = wp.b(yp, jp, this);
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
            obj2 = c;
            interfaceC0439Ef0 = interfaceC0439Ef02;
            interfaceC1367Nd1 = interfaceC1367Nd14;
            interfaceC1367Nd12 = interfaceC1367Nd15;
            interfaceC1367Nd13 = interfaceC1367Nd16;
            if (!(b instanceof RK1)) {
            }
            a2 = SK1.a(b);
            if (a2 != null) {
            }
            c = obj2;
        }
        a = SK1.a(c);
        if (a != null) {
        }
        return C0589Fq2.a;
    }
}
