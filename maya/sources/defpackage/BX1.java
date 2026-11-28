package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class BX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ EnumC4949ix0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BX1(Context context, EnumC4949ix0 enumC4949ix0, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = enumC4949ix0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BX1(this.S, this.T, cs);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0048. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.R) {
            case 0:
                LX2.c(obj);
                Context applicationContext = this.S.getApplicationContext();
                IW1 d = IW1.g.d(applicationContext);
                int ordinal = this.T.ordinal();
                boolean z2 = true;
                C6490p61 c6490p61 = d.f;
                switch (ordinal) {
                    case 0:
                        this.R = 1;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).k;
                        return Boolean.valueOf(z);
                    case 1:
                        C0398Dv c0398Dv = C0398Dv.a;
                        z = C0398Dv.h(applicationContext);
                        return Boolean.valueOf(z);
                    case 2:
                        C0398Dv c0398Dv2 = C0398Dv.a;
                        z = C0398Dv.f(applicationContext);
                        return Boolean.valueOf(z);
                    case 3:
                        try {
                            z2 = applicationContext.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
                        } catch (Exception unused) {
                        }
                        z = z2;
                        return Boolean.valueOf(z);
                    case 4:
                        PG1 pg1 = PG1.a;
                        z = PG1.c(applicationContext);
                        return Boolean.valueOf(z);
                    case 5:
                        z = applicationContext.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).getBoolean("announce_whatsapp", true);
                        return Boolean.valueOf(z);
                    case 6:
                        this.R = 2;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).L;
                        return Boolean.valueOf(z);
                    case 7:
                        this.R = 3;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).a0;
                        return Boolean.valueOf(z);
                    case 8:
                        this.R = 4;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).x;
                        return Boolean.valueOf(z);
                    case 9:
                        this.R = 5;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).y;
                        return Boolean.valueOf(z);
                    case 10:
                        AbstractC1177Lh2.b(applicationContext);
                        z = ((Boolean) AbstractC1177Lh2.c.getValue()).booleanValue();
                        return Boolean.valueOf(z);
                    case 11:
                        this.R = 6;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).e0;
                        return Boolean.valueOf(z);
                    case 12:
                        this.R = 7;
                        obj = AbstractC7070rQ2.i(c6490p61, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z = ((V41) obj).h0;
                        return Boolean.valueOf(z);
                    default:
                        throw new RuntimeException();
                }
            case 1:
                LX2.c(obj);
                z = ((V41) obj).k;
                return Boolean.valueOf(z);
            case 2:
                LX2.c(obj);
                z = ((V41) obj).L;
                return Boolean.valueOf(z);
            case 3:
                LX2.c(obj);
                z = ((V41) obj).a0;
                return Boolean.valueOf(z);
            case 4:
                LX2.c(obj);
                z = ((V41) obj).x;
                return Boolean.valueOf(z);
            case 5:
                LX2.c(obj);
                z = ((V41) obj).y;
                return Boolean.valueOf(z);
            case 6:
                LX2.c(obj);
                z = ((V41) obj).e0;
                return Boolean.valueOf(z);
            case 7:
                LX2.c(obj);
                z = ((V41) obj).h0;
                return Boolean.valueOf(z);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
