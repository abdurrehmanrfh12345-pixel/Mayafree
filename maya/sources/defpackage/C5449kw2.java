package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;

/* renamed from: kw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5449kw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ C6675pq2 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ C3233c6 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ InterfaceC7329sT d0;
    public final /* synthetic */ InterfaceC0439Ef0 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5449kw2(IW1 iw1, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, C3233c6 c3233c6, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, boolean z, AS as, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.T = iw1;
        this.U = c6675pq2;
        this.V = interfaceC1367Nd1;
        this.W = context;
        this.X = c3233c6;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
        this.a0 = interfaceC1367Nd14;
        this.b0 = interfaceC1367Nd15;
        this.c0 = z;
        this.d0 = as;
        this.e0 = c3417cq;
        this.f0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5449kw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5449kw2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (AS) this.d0, (C3417cq) this.e0, this.f0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0084  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        K7 k7;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.S = 1;
            obj = AbstractC1444Nw2.j(this, this.V, this.W);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = this.R;
                LX2.c(obj);
                str2 = str;
                k7 = (K7) obj;
                ArrayList arrayList = AbstractC1444Nw2.a;
                this.a0.setValue(Boolean.FALSE);
                this.b0.setValue(k7);
                if (k7.a) {
                    AbstractC1444Nw2.h(this.c0, (AS) this.d0, this.Y, this.Z, this.X, this.W, this.V, (C3417cq) this.e0, this.f0, str2);
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        String str3 = (String) obj;
        if (AbstractC2396Xa2.p(str3) && this.T.s()) {
            k7 = new K7(false, this.U.a(new Object[0], R.string.settings_voice_agentic_saved_key_shut));
            str2 = str3;
            ArrayList arrayList2 = AbstractC1444Nw2.a;
            this.a0.setValue(Boolean.FALSE);
            this.b0.setValue(k7);
            if (k7.a) {
            }
            return C0589Fq2.a;
        }
        LV lv = AbstractC7349sY.b;
        C5198jw2 c5198jw2 = new C5198jw2(str3, this.X, this.Y, this.Z, null);
        this.R = str3;
        this.S = 2;
        Object h = KX2.h(lv, c5198jw2, this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        str = str3;
        obj = h;
        str2 = str;
        k7 = (K7) obj;
        ArrayList arrayList22 = AbstractC1444Nw2.a;
        this.a0.setValue(Boolean.FALSE);
        this.b0.setValue(k7);
        if (k7.a) {
        }
        return C0589Fq2.a;
    }
}
