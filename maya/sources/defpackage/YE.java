package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Collections;

/* loaded from: classes.dex */
public final class YE extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YE(Object obj, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.T = obj;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new YE((C4029fH) this.T, cs, 0).u(C0589Fq2.a);
            case 1:
                return new YE((C4280gH) this.T, cs, 1).u(C0589Fq2.a);
            case 2:
                return new YE((C2832aV) ((InterfaceC0543Ff0) this.T), cs, 2).u(C0589Fq2.a);
            case 3:
                return new YE((ZB0) this.T, cs, 3).u(C0589Fq2.a);
            case 4:
                return new YE((C4536hI0) this.T, cs, 4).u(C0589Fq2.a);
            case 5:
                return new YE((C3534dI1) this.T, cs, 5).u(C0589Fq2.a);
            case 6:
                return new YE((A42) this.T, cs, 6).u(C0589Fq2.a);
            case 7:
                return new YE((C2663Zp1) this.T, cs, 7).u(C0589Fq2.a);
            default:
                return new YE((Context) this.T, cs, 8).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE = C5520lE.a;
                    String str = ((C4029fH) this.T).a;
                    this.S = 1;
                    if (C5520lE.t(c5520lE, str, null, this, 2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 1:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE2 = C5520lE.a;
                    String str2 = ((C4280gH) this.T).a;
                    this.S = 1;
                    if (c5520lE2.u(str2, this) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 2:
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                int i3 = this.S;
                if (i3 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = ((InterfaceC0543Ff0) this.T).l(this);
                    if (obj == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 3:
                EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                int i4 = this.S;
                if (i4 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    ZB0 zb0 = (ZB0) this.T;
                    AccessibilityNodeInfo m = zb0.m();
                    if (m == null) {
                        obj = zb0.g(this);
                    } else {
                        zb0.a.getClass();
                        obj = MayaAccessibilityService.v(m) ? new JB0(AbstractC1815Rl1.g("enter (", ZB0.p(m, -1, 0), ")"), null, true) : new JB0("is field pe keyboard ka enter/go key nahi mila — screen pe uska button (Search, Send, Next) tap karo", "blocked_by_os", false);
                    }
                    if (obj == enumC7579tT4) {
                        return enumC7579tT4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 4:
                EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                int i5 = this.S;
                if (i5 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = ((C4536hI0) this.T).r(this);
                    if (obj == enumC7579tT5) {
                        return enumC7579tT5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 5:
                EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
                int i6 = this.S;
                if (i6 == 0) {
                    LX2.c(obj);
                    C4536hI0 r = C4536hI0.w.r(((C3534dI1) this.T).a);
                    this.S = 1;
                    obj = r.t(this);
                    if (obj == enumC7579tT6) {
                        return enumC7579tT6;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 6:
                EnumC7579tT enumC7579tT7 = EnumC7579tT.N;
                int i7 = this.S;
                if (i7 == 0) {
                    LX2.c(obj);
                    N32 n32 = N32.a;
                    int i8 = ((A42) this.T).a;
                    this.S = 1;
                    if (n32.f(i8, this) == enumC7579tT7) {
                        return enumC7579tT7;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 7:
                EnumC7579tT enumC7579tT8 = EnumC7579tT.N;
                int i9 = this.S;
                if (i9 == 0) {
                    LX2.c(obj);
                    N32 n322 = N32.a;
                    int h = ((C2663Zp1) this.T).h();
                    this.S = 1;
                    if (n322.f(h, this) == enumC7579tT8) {
                        return enumC7579tT8;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            default:
                EnumC7579tT enumC7579tT9 = EnumC7579tT.N;
                int i10 = this.S;
                if (i10 == 0) {
                    LX2.c(obj);
                    IW1 d = IW1.g.d((Context) this.T);
                    this.S = 1;
                    obj = AbstractC7070rQ2.i(d.f, this);
                    if (obj == enumC7579tT9) {
                        return enumC7579tT9;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                String str3 = ((V41) obj).h;
                return AbstractC2396Xa2.p(str3) ? H30.N : Collections.singletonList(Y82.b(str3));
        }
    }
}
