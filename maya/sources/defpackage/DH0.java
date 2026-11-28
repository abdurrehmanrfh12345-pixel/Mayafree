package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class DH0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4536hI0 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DH0(C4536hI0 c4536hI0, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = c4536hI0;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DH0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DH0(this.S, this.T, this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str2 = (String) this.U.getValue();
            this.R = 1;
            obj = this.S.d(str2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4690hu2 abstractC4690hu2 = (AbstractC4690hu2) obj;
        if (!(abstractC4690hu2 instanceof C4439gu2)) {
            boolean z = abstractC4690hu2 instanceof C3937eu2;
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
            if (z) {
                C2566Yr0 c2566Yr0 = C4536hI0.w;
                C3937eu2 c3937eu2 = (C3937eu2) abstractC4690hu2;
                String str3 = c3937eu2.a;
                switch (str3.hashCode()) {
                    case -1770111376:
                        if (str3.equals("deactivated")) {
                            str = "Yeh license deactivate ho gaya hai. getmaya.online/contact pe baat karo.";
                            break;
                        }
                        str = c3937eu2.b;
                        if (str.length() == 0) {
                            str = "Kuch gadbad ho gayi... thodi der baad try karo.";
                            break;
                        }
                        break;
                    case -952833001:
                        if (str3.equals("invalid_key")) {
                            str = "Yeh key galat lag rahi hai... ek baar check karke dobara try karo na 🥺";
                            break;
                        }
                        str = c3937eu2.b;
                        if (str.length() == 0) {
                        }
                        break;
                    case -468155295:
                        if (str3.equals("unverified")) {
                            str = "Server ka jawaab verify nahi ho paaya. Wifi ya mobile data badal ke dobara try karo — key theek ho sakti hai.";
                            break;
                        }
                        str = c3937eu2.b;
                        if (str.length() == 0) {
                        }
                        break;
                    case 1090001563:
                        if (str3.equals("clock_skew")) {
                            str = "Tumhare phone ki date/time galat hai isliye verify nahi ho paaya. Settings > Date & time me 'automatic' on karke dobara try karo — key theek hai.";
                            break;
                        }
                        str = c3937eu2.b;
                        if (str.length() == 0) {
                        }
                        break;
                    case 1320085162:
                        if (str3.equals("already_activated")) {
                            str = "Yeh key kisi aur phone pe already active hai. Website dashboard pe jaake 'Unlink phone' karo, phir yahan try karo.";
                            break;
                        }
                        str = c3937eu2.b;
                        if (str.length() == 0) {
                        }
                        break;
                    default:
                        str = c3937eu2.b;
                        if (str.length() == 0) {
                        }
                        break;
                }
                interfaceC1367Nd1.setValue(str);
            } else if (abstractC4690hu2 instanceof C4188fu2) {
                interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(this.T, R.string.shell_lic_no_internet, new Object[0]));
            }
        }
        this.W.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
