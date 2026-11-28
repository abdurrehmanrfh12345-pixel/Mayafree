package defpackage;

import java.io.File;
import java.util.ArrayList;

/* renamed from: vK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8043vK {
    public final C9114zb2 a;
    public final InterfaceC0959Jf0 b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0543Ff0 d;
    public final InterfaceC0543Ff0 e;

    public C8043vK(C9114zb2 c9114zb2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03) {
        this.a = c9114zb2;
        this.b = interfaceC0959Jf0;
        this.c = interfaceC0543Ff0;
        this.d = interfaceC0543Ff02;
        this.e = interfaceC0543Ff03;
    }

    public final boolean a() {
        return (this.b == null || this.c == null || !this.a.m()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f3, code lost:
    
        r2 = r12;
        r12 = r11;
        r11 = r10;
        r10 = r15;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0027. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:109:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0074 A[Catch: all -> 0x01ec, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01ec, blocks: (B:95:0x01d8, B:112:0x0074), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0221 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01b8 -> B:38:0x01bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01c7 -> B:39:0x01f3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(FI fi, String str, CS cs) {
        C7793uK c7793uK;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        String str2;
        Object j;
        C8043vK c8043vK;
        String str3;
        FI fi2;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        ArrayList arrayList;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        int i;
        C8043vK c8043vK2;
        FI fi3;
        String str4;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2;
        String str5;
        FI fi4;
        C8043vK c8043vK3;
        int i5;
        C8043vK c8043vK4;
        Throwable th;
        Object rk1;
        Throwable th2;
        Object rk12;
        boolean booleanValue;
        int i6;
        int i7;
        ArrayList arrayList3;
        InterfaceC0543Ff0 interfaceC0543Ff04;
        String str6;
        FI fi5;
        C8043vK c8043vK5;
        String str7;
        ArrayList arrayList4;
        String str8;
        FI fi6;
        C8043vK c8043vK6;
        FI fi7 = fi;
        try {
            if (cs instanceof C7793uK) {
                c7793uK = (C7793uK) cs;
                int i8 = c7793uK.a0;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c7793uK.a0 = i8 - Integer.MIN_VALUE;
                    Object obj = c7793uK.Y;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    int i9 = 3;
                    int i10 = 2;
                    switch (c7793uK.a0) {
                        case 0:
                            LX2.c(obj);
                            InterfaceC0959Jf0 interfaceC0959Jf0 = this.b;
                            if (interfaceC0959Jf0 == null || (interfaceC0543Ff0 = this.c) == null) {
                                return "Page dekhne ki suvidha is phone par available nahi hai (browser ya accessibility service chahiye). Code padh kar hi kaam karna padega.";
                            }
                            if (!this.a.m()) {
                                return "Vision model available nahi hai, isliye page dekha nahi ja saka.";
                            }
                            c7793uK.Q = this;
                            c7793uK.R = fi7;
                            str2 = str;
                            c7793uK.S = str2;
                            c7793uK.T = interfaceC0543Ff0;
                            c7793uK.a0 = 1;
                            j = interfaceC0959Jf0.j(fi7, c7793uK);
                            if (j == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8043vK = this;
                            if (((Boolean) j).booleanValue()) {
                                return "Preview khul nahi paaya - koi browser install hai kya?";
                            }
                            c7793uK.Q = c8043vK;
                            c7793uK.R = fi7;
                            c7793uK.S = str2;
                            c7793uK.T = interfaceC0543Ff0;
                            c7793uK.a0 = 2;
                            if (AbstractC4040fJ2.d(2200L, c7793uK) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str3 = str2;
                            InterfaceC0543Ff0 interfaceC0543Ff05 = interfaceC0543Ff0;
                            fi2 = fi7;
                            interfaceC0543Ff02 = interfaceC0543Ff05;
                            arrayList = new ArrayList();
                            interfaceC0543Ff03 = interfaceC0543Ff02;
                            i = 3;
                            c8043vK2 = c8043vK;
                            fi3 = fi2;
                            str4 = str3;
                            i2 = 0;
                            if (i2 < i) {
                                try {
                                } catch (Throwable th3) {
                                    th = th3;
                                    str5 = str4;
                                    fi4 = fi3;
                                    c8043vK3 = c8043vK2;
                                    i4 = i;
                                    arrayList2 = arrayList;
                                    i3 = i2;
                                    rk1 = new RK1(th);
                                    if (rk1 instanceof RK1) {
                                    }
                                    str7 = (String) rk1;
                                    if (str7 != null) {
                                    }
                                    if (arrayList2.isEmpty()) {
                                    }
                                    arrayList = arrayList2;
                                    i = i4;
                                    c8043vK2 = c8043vK3;
                                    fi3 = fi4;
                                    i2 = i3 + 1;
                                    str4 = str5;
                                    i9 = 3;
                                    i10 = 2;
                                    if (i2 < i) {
                                    }
                                }
                                c7793uK.Q = c8043vK2;
                                c7793uK.R = fi3;
                                c7793uK.S = str4;
                                c7793uK.T = interfaceC0543Ff03;
                                c7793uK.U = arrayList;
                                c7793uK.V = i;
                                c7793uK.W = i2;
                                c7793uK.X = i2;
                                c7793uK.a0 = i9;
                                Object l = interfaceC0543Ff03.l(c7793uK);
                                if (l == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str5 = str4;
                                fi4 = fi3;
                                c8043vK3 = c8043vK2;
                                i4 = i;
                                arrayList2 = arrayList;
                                i3 = i2;
                                obj = l;
                                rk1 = (String) obj;
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                str7 = (String) rk1;
                                if (str7 != null || AbstractC2396Xa2.p(str7)) {
                                    if (arrayList2.isEmpty()) {
                                        InterfaceC0543Ff0 interfaceC0543Ff06 = c8043vK3.e;
                                        if (interfaceC0543Ff06 == null) {
                                            return "Screenshot nahi liya ja saka - accessibility service band ho sakti hai (Settings me on karke phir bolo).";
                                        }
                                        c7793uK.Q = null;
                                        c7793uK.R = null;
                                        c7793uK.S = null;
                                        c7793uK.T = null;
                                        c7793uK.U = null;
                                        c7793uK.a0 = 4;
                                        if (interfaceC0543Ff06.l(c7793uK) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        return "Screenshot nahi liya ja saka - accessibility service band ho sakti hai (Settings me on karke phir bolo).";
                                    }
                                    arrayList = arrayList2;
                                    i = i4;
                                    c8043vK2 = c8043vK3;
                                    fi3 = fi4;
                                } else {
                                    arrayList2.add(str7);
                                    if (i2 >= i10) {
                                        arrayList = arrayList2;
                                        i = i4;
                                        c8043vK2 = c8043vK3;
                                        fi3 = fi4;
                                    } else {
                                        InterfaceC0543Ff0 interfaceC0543Ff07 = c8043vK3.d;
                                        if (interfaceC0543Ff07 != null) {
                                            try {
                                            } catch (Throwable th4) {
                                                th2 = th4;
                                                i5 = i3;
                                                c8043vK4 = c8043vK3;
                                                rk12 = new RK1(th2);
                                                Object obj2 = Boolean.FALSE;
                                                if (rk12 instanceof RK1) {
                                                }
                                                booleanValue = ((Boolean) rk12).booleanValue();
                                                if (booleanValue) {
                                                }
                                            }
                                            c7793uK.Q = c8043vK3;
                                            c7793uK.R = fi4;
                                            c7793uK.S = str5;
                                            c7793uK.T = interfaceC0543Ff03;
                                            c7793uK.U = arrayList2;
                                            c7793uK.V = i4;
                                            c7793uK.W = i3;
                                            c7793uK.a0 = 5;
                                            obj = interfaceC0543Ff07.l(c7793uK);
                                            if (obj == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            i5 = i3;
                                            c8043vK4 = c8043vK3;
                                            rk12 = (Boolean) obj;
                                            rk12.getClass();
                                            Object obj22 = Boolean.FALSE;
                                            if (rk12 instanceof RK1) {
                                                rk12 = obj22;
                                            }
                                            booleanValue = ((Boolean) rk12).booleanValue();
                                            if (booleanValue) {
                                                c7793uK.Q = c8043vK4;
                                                c7793uK.R = fi4;
                                                c7793uK.S = str5;
                                                c7793uK.T = interfaceC0543Ff03;
                                                c7793uK.U = arrayList2;
                                                c7793uK.V = i4;
                                                c7793uK.W = i5;
                                                c7793uK.a0 = 6;
                                                if (AbstractC4040fJ2.d(700L, c7793uK) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                i6 = i5;
                                                i7 = i4;
                                                arrayList3 = arrayList2;
                                                interfaceC0543Ff04 = interfaceC0543Ff03;
                                                str6 = str5;
                                                fi5 = fi4;
                                                c8043vK5 = c8043vK4;
                                                i3 = i6;
                                                arrayList = arrayList3;
                                                fi3 = fi5;
                                                c8043vK2 = c8043vK5;
                                                str5 = str6;
                                                interfaceC0543Ff03 = interfaceC0543Ff04;
                                                i = i7;
                                            } else {
                                                arrayList = arrayList2;
                                                fi3 = fi4;
                                                i = i4;
                                                c8043vK2 = c8043vK4;
                                                i3 = i5;
                                            }
                                        } else {
                                            i5 = i3;
                                            c8043vK4 = c8043vK3;
                                            booleanValue = false;
                                            if (booleanValue) {
                                            }
                                        }
                                    }
                                }
                                i2 = i3 + 1;
                                str4 = str5;
                                i9 = 3;
                                i10 = 2;
                                if (i2 < i) {
                                    InterfaceC0543Ff0 interfaceC0543Ff08 = c8043vK2.e;
                                    if (interfaceC0543Ff08 != null) {
                                        try {
                                            c7793uK.Q = c8043vK2;
                                            c7793uK.R = fi3;
                                            c7793uK.S = str4;
                                            c7793uK.T = arrayList;
                                            c7793uK.U = null;
                                            c7793uK.a0 = 7;
                                            if (interfaceC0543Ff08.l(c7793uK) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        arrayList4 = arrayList;
                                        str8 = str4;
                                        fi6 = fi3;
                                        c8043vK6 = c8043vK2;
                                        arrayList = arrayList4;
                                        fi3 = fi6;
                                        c8043vK2 = c8043vK6;
                                        str4 = str8;
                                    }
                                    if (!arrayList.isEmpty()) {
                                        return "Page ka koi screenshot nahi mila.";
                                    }
                                    File file = W5.a;
                                    W5.c("  CODE viewer: " + arrayList.size() + " frame(s) of '" + fi3.a + "'");
                                    StringBuilder sb = new StringBuilder("YE PAGE EK ASLI PHONE KI SCREEN PAR KHULA HAI. ");
                                    sb.append(arrayList.size());
                                    sb.append(" screenshot hain, upar se neeche ke kram me");
                                    String n = AbstractC5894mj.n(sb, arrayList.size() > 1 ? " (scroll karke liye gaye)" : "", ".\n\nJO DEKHNA HAI:\n", str4, "\n\nAb batao page SACH ME kaisa dikh raha hai.");
                                    C9114zb2 c9114zb2 = c8043vK2.a;
                                    c7793uK.Q = null;
                                    c7793uK.R = null;
                                    c7793uK.S = null;
                                    c7793uK.T = null;
                                    c7793uK.U = null;
                                    c7793uK.a0 = 8;
                                    obj = c9114zb2.s("Tum Maya ki coding team ki VIEWER ho. Tumhe ek website ke screenshot diye\njayenge, jaise wo asli phone par dikh rahi hai. Tum code nahi dekhti, sirf\nSCREEN dekhti ho - aur team me tum akeli ho jo dekh sakti hai.\n\nJo dikh raha hai wahi batao, points me:\n- TOOTA hua kya hai: khaali/safed jagah, aadha rendered section, ek doosre ke\n  upar chadhe elements, screen se bahar nikla content, aisa text jo padha na\n  ja sake, image jo aayi hi nahi.\n- PHONE par kya galat lag raha hai: bahut chhota text, button jo ungli se tap\n  na ho sake, cheezein kinare se chipki hui, itni kam jagah ki sab bhida hua\n  lage, side me scroll karna pad raha ho.\n- DIKHNE me kya kamzor hai: aisa contrast jisme text background me kho jaye,\n  do rang jo alag hi na lagein, bina soche hue size, aisa layout jisme aankh\n  ko pata na chale pehle kya padhna hai.\n- Kya ACCHHA hai. Ye bhi zaroori hai - warna writer wo cheez bhi badal dega jo\n  sahi thi.\n\nHar baat ke saath jagah batao (\"hero ke neeche wale teen cards\", \"sabse upar\nwala menu\") taaki writer usse code me dhoondh sake.\n\nSABSE ZAROORI: sirf wahi likho jo screenshot me DIKH raha hai. Andaza mat\nlagao, code ke baare me kuch mat socho, jo nahi dikha uske baare me kuch mat\nkaho. Ek jhoothi baat writer ko us cheez ko \"theek\" karne bhej degi jo pehle\nse sahi thi - aur wo galti tumhare hi bharose pe hogi.\n\nAgar screen khaali/safed hai to yahi saaf-saaf likho - ye sabse zaroori\njaankari hai, kyunki uska matlab page chal hi nahi raha.\n\n15 line se zyada mat likho.", n, arrayList, c7793uK);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    String str9 = (String) obj;
                                    return (str9 == null || AbstractC2396Xa2.p(str9)) ? "Page ke screenshot le liye par vision model se jawab nahi aaya." : str9;
                                }
                            }
                            break;
                        case 1:
                            InterfaceC0543Ff0 interfaceC0543Ff09 = (InterfaceC0543Ff0) c7793uK.T;
                            String str10 = c7793uK.S;
                            FI fi8 = c7793uK.R;
                            c8043vK = c7793uK.Q;
                            LX2.c(obj);
                            interfaceC0543Ff0 = interfaceC0543Ff09;
                            fi7 = fi8;
                            j = obj;
                            str2 = str10;
                            if (((Boolean) j).booleanValue()) {
                            }
                            break;
                        case 2:
                            interfaceC0543Ff02 = (InterfaceC0543Ff0) c7793uK.T;
                            str3 = c7793uK.S;
                            fi2 = c7793uK.R;
                            c8043vK = c7793uK.Q;
                            LX2.c(obj);
                            arrayList = new ArrayList();
                            interfaceC0543Ff03 = interfaceC0543Ff02;
                            i = 3;
                            c8043vK2 = c8043vK;
                            fi3 = fi2;
                            str4 = str3;
                            i2 = 0;
                            if (i2 < i) {
                            }
                            break;
                        case 3:
                            i2 = c7793uK.X;
                            i3 = c7793uK.W;
                            i4 = c7793uK.V;
                            arrayList2 = c7793uK.U;
                            interfaceC0543Ff03 = (InterfaceC0543Ff0) c7793uK.T;
                            str5 = c7793uK.S;
                            fi4 = c7793uK.R;
                            c8043vK3 = c7793uK.Q;
                            try {
                                LX2.c(obj);
                            } catch (Throwable th5) {
                                th = th5;
                                rk1 = new RK1(th);
                                if (rk1 instanceof RK1) {
                                }
                                str7 = (String) rk1;
                                if (str7 != null) {
                                }
                                if (arrayList2.isEmpty()) {
                                }
                                arrayList = arrayList2;
                                i = i4;
                                c8043vK2 = c8043vK3;
                                fi3 = fi4;
                                i2 = i3 + 1;
                                str4 = str5;
                                i9 = 3;
                                i10 = 2;
                                if (i2 < i) {
                                }
                            }
                            rk1 = (String) obj;
                            if (rk1 instanceof RK1) {
                            }
                            str7 = (String) rk1;
                            if (str7 != null) {
                                break;
                            }
                            if (arrayList2.isEmpty()) {
                            }
                            arrayList = arrayList2;
                            i = i4;
                            c8043vK2 = c8043vK3;
                            fi3 = fi4;
                            i2 = i3 + 1;
                            str4 = str5;
                            i9 = 3;
                            i10 = 2;
                            if (i2 < i) {
                            }
                            break;
                        case 4:
                            LX2.c(obj);
                            return "Screenshot nahi liya ja saka - accessibility service band ho sakti hai (Settings me on karke phir bolo).";
                        case 5:
                            i5 = c7793uK.W;
                            i4 = c7793uK.V;
                            arrayList2 = c7793uK.U;
                            interfaceC0543Ff03 = (InterfaceC0543Ff0) c7793uK.T;
                            str5 = c7793uK.S;
                            fi4 = c7793uK.R;
                            c8043vK4 = c7793uK.Q;
                            try {
                                LX2.c(obj);
                            } catch (Throwable th6) {
                                th2 = th6;
                                rk12 = new RK1(th2);
                                Object obj222 = Boolean.FALSE;
                                if (rk12 instanceof RK1) {
                                }
                                booleanValue = ((Boolean) rk12).booleanValue();
                                if (booleanValue) {
                                }
                            }
                            rk12 = (Boolean) obj;
                            rk12.getClass();
                            Object obj2222 = Boolean.FALSE;
                            if (rk12 instanceof RK1) {
                            }
                            booleanValue = ((Boolean) rk12).booleanValue();
                            if (booleanValue) {
                            }
                            break;
                        case 6:
                            i6 = c7793uK.W;
                            i7 = c7793uK.V;
                            arrayList3 = c7793uK.U;
                            interfaceC0543Ff04 = (InterfaceC0543Ff0) c7793uK.T;
                            str6 = c7793uK.S;
                            fi5 = c7793uK.R;
                            c8043vK5 = c7793uK.Q;
                            LX2.c(obj);
                            i3 = i6;
                            arrayList = arrayList3;
                            fi3 = fi5;
                            c8043vK2 = c8043vK5;
                            str5 = str6;
                            interfaceC0543Ff03 = interfaceC0543Ff04;
                            i = i7;
                            i2 = i3 + 1;
                            str4 = str5;
                            i9 = 3;
                            i10 = 2;
                            if (i2 < i) {
                            }
                            break;
                        case 7:
                            arrayList4 = (ArrayList) c7793uK.T;
                            str8 = c7793uK.S;
                            fi6 = c7793uK.R;
                            c8043vK6 = c7793uK.Q;
                            try {
                                LX2.c(obj);
                            } catch (Throwable unused2) {
                            }
                            arrayList = arrayList4;
                            fi3 = fi6;
                            c8043vK2 = c8043vK6;
                            str4 = str8;
                            if (!arrayList.isEmpty()) {
                            }
                            break;
                        case 8:
                            LX2.c(obj);
                            String str92 = (String) obj;
                            if (str92 == null) {
                                return "Page ke screenshot le liye par vision model se jawab nahi aaya.";
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (c7793uK.a0) {
            }
        } catch (Throwable unused3) {
            return "Screenshot nahi liya ja saka - accessibility service band ho sakti hai (Settings me on karke phir bolo).";
        }
        c7793uK = new C7793uK(this, cs);
        Object obj3 = c7793uK.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i92 = 3;
        int i102 = 2;
    }
}
