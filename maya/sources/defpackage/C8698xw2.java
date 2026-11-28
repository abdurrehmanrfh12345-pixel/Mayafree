package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: xw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8698xw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8698xw2(C6675pq2 c6675pq2, IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, boolean z, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = iw1;
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = z;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8698xw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8698xw2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0118. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01bb  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C3124bf0 c3124bf0;
        K7 k7;
        String str;
        EnumC2873af0 enumC2873af0;
        K7 k72;
        String str2;
        Object j;
        C3625df0 c3625df0;
        Object h;
        int i = 1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        C6675pq2 c6675pq2 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
        Context context = this.U;
        try {
        } catch (Exception unused) {
            c3124bf0 = null;
        }
        if (i2 == 0) {
            LX2.c(obj);
            this.R = 1;
            j = AbstractC1444Nw2.j(this, this.V, context);
            if (j == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                h = obj;
                c3124bf0 = (C3124bf0) h;
                ArrayList arrayList = AbstractC1444Nw2.a;
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                this.a0.setValue(OR2.d(context));
                if (c3124bf0 == null) {
                    int i3 = c3124bf0.c;
                    String a = i3 == 0 ? c6675pq2.a(new Object[0], R.string.settings_voice_free_used_none) : c6675pq2.b(new Object[]{String.valueOf(i3)}, i3);
                    C0142Bj c0142Bj = c3124bf0.a;
                    if (c0142Bj != null && (str2 = c0142Bj.a) != null) {
                        if (!(!AbstractC2396Xa2.p(str2))) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            str = c6675pq2.a(new Object[]{str2}, R.string.settings_voice_free_keeping);
                            enumC2873af0 = c3124bf0.b;
                            switch (enumC2873af0 != null ? -1 : AbstractC1236Lw2.a[enumC2873af0.ordinal()]) {
                                case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                                    String str3 = c0142Bj != null ? c0142Bj.a : null;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    k7 = new K7(true, c6675pq2.a(new Object[]{str3, a}, R.string.settings_voice_free_ok));
                                    break;
                                case 0:
                                default:
                                    throw new RuntimeException();
                                case 1:
                                    k7 = AbstractC1444Nw2.o(str, c6675pq2.a(new Object[0], R.string.settings_voice_free_list_unreachable));
                                    break;
                                case 2:
                                    k72 = new K7(false, c6675pq2.a(new Object[0], R.string.settings_voice_free_no_models));
                                    k7 = k72;
                                    break;
                                case 3:
                                    k7 = AbstractC1444Nw2.o(str, c6675pq2.a(new Object[0], R.string.settings_voice_free_day_limit));
                                    break;
                                case 4:
                                    k7 = AbstractC1444Nw2.o(str, c6675pq2.a(new Object[0], R.string.settings_voice_free_minute_limit));
                                    break;
                                case 5:
                                    k72 = new K7(false, c6675pq2.a(new Object[0], R.string.settings_voice_free_no_credit));
                                    k7 = k72;
                                    break;
                                case 6:
                                    k72 = new K7(false, c6675pq2.a(new Object[0], R.string.settings_voice_free_bad_key));
                                    k7 = k72;
                                    break;
                                case 7:
                                    k7 = AbstractC1444Nw2.o(str, c6675pq2.a(new Object[0], R.string.settings_voice_free_unreachable));
                                    break;
                                case 8:
                                    k7 = AbstractC1444Nw2.o(str, c6675pq2.a(new Object[]{a}, R.string.settings_voice_free_none_worked));
                                    break;
                            }
                        }
                    }
                    str = null;
                    enumC2873af0 = c3124bf0.b;
                    switch (enumC2873af0 != null ? -1 : AbstractC1236Lw2.a[enumC2873af0.ordinal()]) {
                    }
                } else {
                    k7 = new K7(false, c6675pq2.a(new Object[0], R.string.settings_voice_agentic_check_unfinished));
                }
                interfaceC1367Nd1.setValue(k7);
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.b0;
                interfaceC1367Nd13.setValue(Integer.valueOf(((Number) interfaceC1367Nd13.getValue()).intValue() + 1));
                return c0589Fq2;
            }
            LX2.c(obj);
            j = obj;
        }
        String str4 = (String) j;
        if (AbstractC2396Xa2.p(str4)) {
            ArrayList arrayList2 = AbstractC1444Nw2.a;
            interfaceC1367Nd12.setValue(Boolean.FALSE);
            interfaceC1367Nd1.setValue(new K7(false, c6675pq2.a(new Object[0], this.T.s() ? R.string.settings_voice_agentic_saved_key_shut : R.string.settings_voice_agentic_paste_or_key)));
            return c0589Fq2;
        }
        ArrayList arrayList3 = AbstractC1444Nw2.a;
        String str5 = (String) this.Y.getValue();
        C7686tt2 c7686tt2 = C7686tt2.b0;
        if (AbstractC2514Ye0.c(str5)) {
            Context applicationContext = context.getApplicationContext();
            List list = O7.q;
            c3625df0 = new C3625df0(new C2335Wl1(str5, str4, LR2.e()), new E0(applicationContext, 9), new Q7(applicationContext, i), c7686tt2);
        } else {
            c3625df0 = null;
        }
        if (c3625df0 == null) {
            interfaceC1367Nd12.setValue(Boolean.FALSE);
            return c0589Fq2;
        }
        LV lv = AbstractC7349sY.b;
        C8448ww2 c8448ww2 = new C8448ww2(c3625df0, this.Z, null);
        this.R = 2;
        h = KX2.h(lv, c8448ww2, this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        c3124bf0 = (C3124bf0) h;
        ArrayList arrayList4 = AbstractC1444Nw2.a;
        interfaceC1367Nd12.setValue(Boolean.FALSE);
        this.a0.setValue(OR2.d(context));
        if (c3124bf0 == null) {
        }
        interfaceC1367Nd1.setValue(k7);
        InterfaceC1367Nd1 interfaceC1367Nd132 = this.b0;
        interfaceC1367Nd132.setValue(Integer.valueOf(((Number) interfaceC1367Nd132.getValue()).intValue() + 1));
        return c0589Fq2;
    }
}
