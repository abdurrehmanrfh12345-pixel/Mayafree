package defpackage;

import java.util.List;

/* renamed from: Qw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1755Qw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ MY U;
    public final /* synthetic */ C0204By1 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ JF0 X;
    public final /* synthetic */ C2663Zp1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1755Qw1(List list, MY my, C0204By1 c0204By1, String str, JF0 jf0, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.T = list;
        this.U = my;
        this.V = c0204By1;
        this.W = str;
        this.X = jf0;
        this.Y = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1755Qw1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1755Qw1 c1755Qw1 = new C1755Qw1(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
        c1755Qw1.S = obj;
        return c1755Qw1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        MY my;
        C2663Zp1 c2663Zp1;
        LY ly;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        List list = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (!list.isEmpty()) {
                JF0 jf0 = this.X;
                int size = list.size() - 1;
                this.R = 1;
                if (JF0.f(jf0, size, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            my = this.U;
            if ((my == null ? my.c : 0) > 0) {
                this.V.z(this.W);
            }
            c2663Zp1 = this.Y;
            if (c2663Zp1.h() >= 0 && list.size() > c2663Zp1.h()) {
                ly = (LY) SK.T(list);
                if (ly == null && !ly.b) {
                    C7882ug0.b(C7882ug0.a, EnumC3097bY1.l0, 0.0f, 6);
                }
            }
            c2663Zp1.i(list.size());
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        my = this.U;
        if ((my == null ? my.c : 0) > 0) {
        }
        c2663Zp1 = this.Y;
        if (c2663Zp1.h() >= 0) {
            ly = (LY) SK.T(list);
            if (ly == null && !ly.b) {
            }
        }
        c2663Zp1.i(list.size());
        return C0589Fq2.a;
    }
}
