package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.Locale;

/* renamed from: w31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8227w31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ C8970z12 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8227w31(C2723a32 c2723a32, C8970z12 c8970z12, String str, String str2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = c8970z12;
        this.U = str;
        this.V = str2;
        this.W = context;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8227w31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8227w31(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC3418cq0 interfaceC3418cq0;
        String i;
        int i2;
        int C;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.R;
        C2454Xp0 c2454Xp0 = C2454Xp0.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        try {
            if (i3 == 0) {
                LX2.c(obj);
                C2723a32 c2723a32 = this.S;
                String str = this.T.a;
                String str2 = this.U;
                String str3 = this.V;
                this.R = 1;
                c2723a32.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C5225k22(c2723a32, str, str2, str3, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            interfaceC3418cq0 = (InterfaceC3418cq0) obj;
            L03.g(interfaceC1367Nd1, false);
        } catch (Exception unused) {
            L03.g(interfaceC1367Nd1, false);
            interfaceC3418cq0 = c2454Xp0;
        } catch (Throwable th) {
            L03.g(interfaceC1367Nd1, false);
            throw th;
        }
        boolean z = interfaceC3418cq0 instanceof C2662Zp0;
        String str4 = null;
        if (z) {
            this.Y.setValue(null);
            Context context = this.W;
            L03.h(context, AbstractC8320wQ2.h(context, R.string.toolsui_home_pw_changed, new Object[0]));
        } else {
            if (!z) {
                if (interfaceC3418cq0.equals(C3168bq0.a)) {
                    str4 = "The current password is not right. If it was forgotten, hold the button on the box for 5 seconds — the password goes back to \"admin\".";
                } else {
                    if (interfaceC3418cq0 instanceof C2917aq0) {
                        String lowerCase = AbstractC1564Pa2.s0(((C2917aq0) interfaceC3418cq0).a).toString().toLowerCase(Locale.ROOT);
                        int hashCode = lowerCase.hashCode();
                        if (hashCode == 3327612) {
                            if (lowerCase.equals("long")) {
                                i2 = 2;
                                C = AbstractC8195vw.C(i2);
                                if (C != 0) {
                                }
                            }
                            i2 = 3;
                            C = AbstractC8195vw.C(i2);
                            if (C != 0) {
                            }
                        } else if (hashCode != 109413500) {
                            if (hashCode == 1544803905 && lowerCase.equals("default")) {
                                i2 = 4;
                                C = AbstractC8195vw.C(i2);
                                if (C != 0) {
                                    i = "Use at least 4 characters.";
                                } else if (C == 1) {
                                    i = "Use at most 32 characters.";
                                } else if (C == 2) {
                                    i = "Use English letters, numbers and symbols only, with no space at the start or end.";
                                } else {
                                    if (C != 3) {
                                        throw new RuntimeException();
                                    }
                                    i = "\"admin\" is the default — choose a password of your own.";
                                }
                            }
                            i2 = 3;
                            C = AbstractC8195vw.C(i2);
                            if (C != 0) {
                            }
                        } else {
                            if (lowerCase.equals("short")) {
                                i2 = 1;
                                C = AbstractC8195vw.C(i2);
                                if (C != 0) {
                                }
                            }
                            i2 = 3;
                            C = AbstractC8195vw.C(i2);
                            if (C != 0) {
                            }
                        }
                    } else if (interfaceC3418cq0 instanceof C2350Wp0) {
                        int i4 = ((C2350Wp0) interfaceC3418cq0).a;
                        i = i4 > 0 ? AbstractC5894mj.i("Too many wrong passwords — the box takes none for ", i4, " seconds. Wait, then try again.") : "Too many wrong passwords — the box is locked for a minute. Wait, then try again.";
                    } else if (interfaceC3418cq0.equals(C2246Vp0.a)) {
                        str4 = "Someone else changed this box's password first. Enter the new one, then change it.";
                    } else if (interfaceC3418cq0.equals(C2558Yp0.a)) {
                        str4 = "The box can't be reached — be on its WiFi, or wait until it is online.";
                    } else {
                        if (!interfaceC3418cq0.equals(c2454Xp0)) {
                            throw new RuntimeException();
                        }
                        str4 = "The box didn't answer. If the password did change, this phone will ask for the new one.";
                    }
                    str4 = i;
                }
            }
            this.Z.setValue(str4);
        }
        return C0589Fq2.a;
    }
}
