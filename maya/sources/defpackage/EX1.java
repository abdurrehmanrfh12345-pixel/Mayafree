package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class EX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public IW1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ EnumC4949ix0 U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EX1(Context context, EnumC4949ix0 enumC4949ix0, boolean z, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = enumC4949ix0;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new EX1(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0005. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a5 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        IW1 iw1;
        boolean z;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.S) {
            case 0:
                LX2.c(obj);
                Context applicationContext = this.T.getApplicationContext();
                UU1 uu1 = IW1.g;
                IW1 d = uu1.d(applicationContext);
                switch (this.U.ordinal()) {
                    case 0:
                        boolean z2 = this.V;
                        this.S = 1;
                        if (DT2.c(UU1.a(uu1, d.a), new JV1(z2, null), this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    case 1:
                        C0398Dv c0398Dv = C0398Dv.a;
                        C0398Dv.m(applicationContext, this.V);
                        return C0589Fq2.a;
                    case 2:
                        C0398Dv c0398Dv2 = C0398Dv.a;
                        try {
                            applicationContext.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).edit().putBoolean("speaker_after_dial", this.V).apply();
                        } catch (Throwable unused) {
                        }
                        return C0589Fq2.a;
                    case 3:
                        try {
                            applicationContext.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).edit().putBoolean("auto_download", this.V).apply();
                        } catch (Throwable unused2) {
                        }
                        if (this.V) {
                            KX2.d(FX1.a, null, 0, new DX1(applicationContext, null), 3);
                        }
                        return C0589Fq2.a;
                    case 4:
                        PG1 pg1 = PG1.a;
                        boolean z3 = this.V;
                        Context applicationContext2 = applicationContext.getApplicationContext();
                        applicationContext2.getSharedPreferences("maya_reels", 0).edit().putBoolean("auto_scroll", z3).remove("auto_scroll_checked_day").putBoolean("auto_scroll_default_off_v1", true).apply();
                        if (z3) {
                            pg1.h(applicationContext2);
                        } else {
                            if (PG1.f()) {
                                C3707e c3707e = C3707e.a;
                                MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                                if (TX2.b(mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null, "com.instagram.android")) {
                                    KX2.d(PG1.b, null, 0, new LG1(applicationContext2, null), 3);
                                }
                            }
                            if (!PG1.d(applicationContext2)) {
                                pg1.i("auto scroll turned off");
                            }
                        }
                        return C0589Fq2.a;
                    case 5:
                        applicationContext.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).edit().putBoolean("announce_whatsapp", this.V).apply();
                        return C0589Fq2.a;
                    case 6:
                        boolean z4 = this.V;
                        this.S = 2;
                        if (DT2.c(UU1.a(uu1, d.a), new TV1(z4, null), this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    case 7:
                        boolean z5 = this.V;
                        this.S = 3;
                        if (DT2.c(UU1.a(uu1, d.a), new RV1(z5, null), this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    case 8:
                        boolean z6 = this.V;
                        this.R = d;
                        this.S = 4;
                        if (d.J(z6, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        iw1 = d;
                        z = this.V;
                        this.R = null;
                        this.S = 5;
                        if (DT2.c(UU1.a(IW1.g, iw1.a), new C8839yV1(z, null), this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    case 9:
                        boolean z7 = this.V;
                        this.S = 6;
                        if (d.Q(z7, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    case 10:
                        M92 m92 = AbstractC1177Lh2.a;
                        AbstractC1177Lh2.c(applicationContext, this.V);
                        return C0589Fq2.a;
                    case 11:
                        boolean z8 = this.V;
                        this.S = 7;
                        if (DT2.c(UU1.a(uu1, d.a), new C6594pW1(z8, null), this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    case 12:
                        boolean z9 = this.V;
                        this.S = 8;
                        if (DT2.c(UU1.a(uu1, d.a), new LV1(z9, null), this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return C0589Fq2.a;
                    default:
                        return C0589Fq2.a;
                }
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
                LX2.c(obj);
                return C0589Fq2.a;
            case 4:
                iw1 = this.R;
                LX2.c(obj);
                z = this.V;
                this.R = null;
                this.S = 5;
                if (DT2.c(UU1.a(IW1.g, iw1.a), new C8839yV1(z, null), this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
