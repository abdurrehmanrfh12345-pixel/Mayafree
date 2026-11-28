package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.SmsManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class S62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Iterator S;
    public int T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ X62 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ List a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S62(CS cs, X62 x62, String str, List list, boolean z) {
        super(2, cs);
        this.X = x62;
        this.Y = str;
        this.Z = z;
        this.a0 = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S62) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        boolean z = this.Z;
        S62 s62 = new S62(cs, this.X, this.Y, this.a0, z);
        s62.W = obj;
        return s62;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:25|(1:26)|27|(1:29)(1:108)|(1:31)|32|(1:34)(7:42|43|44|45|(1:47)|48|(12:52|53|(1:102)(3:57|(2:58|(2:60|(2:62|63)(1:99))(2:100|101))|64)|65|(6:68|(8:70|(1:93)(2:72|(5:77|78|79|80|(1:82)(2:88|89)))|84|85|(1:87)|(1:37)|38|39)|95|96|89|66)|97|98|85|(0)|(0)|38|39)(1:51))|35|(0)|38|39) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:(1:139)|140|141|142|143|144|145|146|147|148|149|150|151|(1:153)(9:154|155|156|157|(1:159)|160|(1:162)|163|(1:165)(5:166|117|118|119|(0)(0)))) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:77|78|79|80|(1:82)(2:88|89)) */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0156, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0161, code lost:
    
        r2 = r9;
        r3 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0163, code lost:
    
        r4 = r17;
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0158, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0159, code lost:
    
        r14 = r1;
        r17 = r2;
        r10 = r3;
        r18 = r4;
        r11 = r5;
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x01a6, code lost:
    
        r0 = r9;
        r3 = r3;
        r5 = r5;
        r6 = r6;
        r1 = r1;
        r2 = r2;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0310, code lost:
    
        r5 = (android.telecom.PhoneAccountHandle) defpackage.SK.N(r0 - 1, r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x019c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0335 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0307 A[Catch: SecurityException -> 0x0310, TRY_LEAVE, TryCatch #9 {SecurityException -> 0x0310, blocks: (B:80:0x02f4, B:85:0x0303, B:87:0x0307), top: B:79:0x02f4 }] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x019d -> B:109:0x01a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x034b -> B:9:0x01e6). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object a;
        Iterator it;
        int i;
        String str;
        InterfaceC7329sT interfaceC7329sT2;
        int i2;
        InterfaceC7329sT interfaceC7329sT3;
        int i3;
        X62 x62;
        String str2;
        int i4;
        int i5;
        Throwable th;
        Object rk1;
        Object obj2;
        InterfaceC7329sT interfaceC7329sT4;
        X62 x622;
        int i6;
        Iterator it2;
        String str3;
        int i7;
        Object obj3;
        Object rk12;
        PhoneAccountHandle phoneAccountHandle;
        SubscriptionInfo subscriptionInfo;
        PhoneAccountHandle phoneAccountHandle2;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        SubscriptionInfo subscriptionInfo2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i8 = this.V;
        List list = this.a0;
        int i9 = 2;
        X62 x623 = this.X;
        if (i8 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.W;
            this.W = interfaceC7329sT;
            this.V = 1;
            a = X62.a(x623, this.Y, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i8 == 1) {
            interfaceC7329sT = (InterfaceC7329sT) this.W;
            LX2.c(obj);
            a = obj;
        } else if (i8 == 2) {
            i5 = this.U;
            i4 = this.T;
            it = this.S;
            str2 = (String) this.R;
            InterfaceC7329sT interfaceC7329sT5 = (InterfaceC7329sT) this.W;
            try {
                LX2.c(obj);
                obj2 = obj;
                x62 = x623;
                i3 = 2;
                interfaceC7329sT3 = interfaceC7329sT5;
            } catch (Throwable th2) {
                th = th2;
                x62 = x623;
                i3 = 2;
                interfaceC7329sT3 = interfaceC7329sT5;
                rk1 = new RK1(th);
                if (rk1 instanceof RK1) {
                }
                if (((PB2) rk1) instanceof OB2) {
                }
                int i10 = i5;
                this.W = interfaceC7329sT3;
                this.R = str2;
                this.S = it;
                this.T = i4;
                this.U = i10;
                this.V = 3;
                if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                }
            }
            rk1 = (PB2) obj2;
            if (rk1 instanceof RK1) {
            }
            if (((PB2) rk1) instanceof OB2) {
            }
            int i102 = i5;
            this.W = interfaceC7329sT3;
            this.R = str2;
            this.S = it;
            this.T = i4;
            this.U = i102;
            this.V = 3;
            if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
            }
        } else {
            if (i8 != 3) {
                if (i8 == 4) {
                    Iterator it3 = (Iterator) this.R;
                    InterfaceC7329sT interfaceC7329sT6 = (InterfaceC7329sT) this.W;
                    LX2.c(obj);
                    interfaceC7329sT4 = interfaceC7329sT6;
                    x622 = x623;
                    it2 = it3;
                    i6 = 2;
                    obj3 = obj;
                    if (!((Boolean) obj3).booleanValue()) {
                    }
                    return C0589Fq2.a;
                }
                if (i8 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it4 = (Iterator) this.R;
                InterfaceC7329sT interfaceC7329sT7 = (InterfaceC7329sT) this.W;
                LX2.c(obj);
                interfaceC7329sT4 = interfaceC7329sT7;
                it2 = it4;
                x622 = x623;
                i6 = 2;
                if (it2.hasNext()) {
                    V90 v90 = (V90) it2.next();
                    if (AbstractC5815mP0.d(interfaceC7329sT4)) {
                        String str4 = v90.c;
                        Context context = x622.a;
                        if (RQ2.b(context, "android.permission.CALL_PHONE") == 0) {
                            Intent addFlags = new Intent("android.intent.action.CALL", Uri.parse("tel:" + Uri.encode(str4))).addFlags(268435456);
                            List list2 = H30.N;
                            TelecomManager telecomManager = (TelecomManager) context.getSystemService(TelecomManager.class);
                            List callCapablePhoneAccounts = telecomManager != null ? telecomManager.getCallCapablePhoneAccounts() : null;
                            if (callCapablePhoneAccounts != null) {
                                list2 = callCapablePhoneAccounts;
                            }
                            List list3 = list2;
                            if (list3.size() < i6) {
                                phoneAccountHandle = null;
                            } else {
                                try {
                                } catch (Throwable th3) {
                                    rk12 = new RK1(th3);
                                }
                                rk12 = Integer.valueOf(((Number) KX2.f(F30.N, new T62(x622, null))).intValue());
                                if (rk12 instanceof RK1) {
                                    rk12 = 0;
                                }
                                int intValue = ((Number) rk12).intValue();
                                if (intValue == 1 || intValue == i6) {
                                    SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
                                    if (subscriptionManager == null || (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) == null) {
                                        subscriptionInfo = null;
                                    } else {
                                        Iterator it5 = activeSubscriptionInfoList.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                subscriptionInfo2 = null;
                                                break;
                                            }
                                            ?? next = it5.next();
                                            if (((SubscriptionInfo) next).getSimSlotIndex() == intValue - 1) {
                                                subscriptionInfo2 = next;
                                                break;
                                            }
                                        }
                                        subscriptionInfo = subscriptionInfo2;
                                    }
                                    for (?? r10 : list3) {
                                        PhoneAccountHandle phoneAccountHandle3 = (PhoneAccountHandle) r10;
                                        if (subscriptionInfo != null) {
                                            if (TX2.b(phoneAccountHandle3.getId(), String.valueOf(subscriptionInfo.getSubscriptionId()))) {
                                                break;
                                            }
                                            String iccId = subscriptionInfo.getIccId();
                                            if (iccId != null && !AbstractC2396Xa2.p(iccId)) {
                                                if (AbstractC1564Pa2.x(phoneAccountHandle3.getId(), subscriptionInfo.getIccId(), false)) {
                                                    break;
                                                }
                                            }
                                            phoneAccountHandle2 = r10;
                                            phoneAccountHandle = phoneAccountHandle2;
                                            if (phoneAccountHandle == null) {
                                                phoneAccountHandle = (PhoneAccountHandle) SK.N(intValue - 1, list3);
                                            }
                                            if (phoneAccountHandle != null) {
                                                addFlags.putExtra("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
                                            }
                                            context.startActivity(addFlags);
                                        }
                                    }
                                    phoneAccountHandle2 = null;
                                    phoneAccountHandle = phoneAccountHandle2;
                                    if (phoneAccountHandle == null) {
                                    }
                                    if (phoneAccountHandle != null) {
                                    }
                                    context.startActivity(addFlags);
                                } else {
                                    phoneAccountHandle = (PhoneAccountHandle) SK.M(list3);
                                }
                            }
                            if (phoneAccountHandle != null) {
                            }
                            context.startActivity(addFlags);
                        }
                        this.W = interfaceC7329sT4;
                        this.R = it2;
                        this.S = null;
                        this.V = 4;
                        obj3 = X62.d(x622, 30000L, this);
                        if (obj3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (!((Boolean) obj3).booleanValue()) {
                            this.W = interfaceC7329sT4;
                            this.R = it2;
                            this.V = 5;
                            if (AbstractC4040fJ2.d(1200L, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (it2.hasNext()) {
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            }
            int i11 = this.U;
            int i12 = this.T;
            Iterator it6 = this.S;
            String str5 = (String) this.R;
            InterfaceC7329sT interfaceC7329sT8 = (InterfaceC7329sT) this.W;
            LX2.c(obj);
            x62 = x623;
            i3 = 2;
            i = i11;
            i2 = i12;
            interfaceC7329sT2 = interfaceC7329sT8;
            it = it6;
            str = str5;
            x623 = x62;
            i9 = i3;
            if (!it.hasNext()) {
                V90 v902 = (V90) it.next();
                if (v902.f) {
                    String str6 = v902.c;
                    Context context2 = x623.a;
                    if (RQ2.b(context2, "android.permission.SEND_SMS") == 0) {
                        SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) context2.getSystemService(SmsManager.class) : SmsManager.getDefault();
                        smsManager.sendMultipartTextMessage(str6, null, smsManager.divideMessage(str), null, null);
                        i2++;
                    }
                }
                int i13 = i2;
                if (v902.g && new C9014zC2(x623.a).p()) {
                    try {
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC7329sT3 = interfaceC7329sT2;
                        str3 = str;
                        i7 = i;
                        x62 = x623;
                        i3 = i9;
                        i4 = i13;
                    }
                    C9014zC2 c9014zC2 = new C9014zC2(x623.a);
                    String str7 = v902.c;
                    String str8 = v902.b;
                    this.W = interfaceC7329sT2;
                    this.R = str;
                    this.S = it;
                    this.T = i13;
                    this.U = i;
                    this.V = i9;
                    interfaceC7329sT3 = interfaceC7329sT2;
                    str3 = str;
                    Iterator it7 = it;
                    i7 = i;
                    x62 = x623;
                    i3 = i9;
                    obj2 = c9014zC2.R(str7, str3, str8, "", this);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i4 = i13;
                    it = it7;
                    str2 = str3;
                    i5 = i7;
                    try {
                    } catch (Throwable th5) {
                        th = th5;
                        rk1 = new RK1(th);
                        if (rk1 instanceof RK1) {
                        }
                        if (((PB2) rk1) instanceof OB2) {
                        }
                        int i1022 = i5;
                        this.W = interfaceC7329sT3;
                        this.R = str2;
                        this.S = it;
                        this.T = i4;
                        this.U = i1022;
                        this.V = 3;
                        if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                        }
                    }
                    rk1 = (PB2) obj2;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    if (((PB2) rk1) instanceof OB2) {
                        i5++;
                    }
                    int i10222 = i5;
                    this.W = interfaceC7329sT3;
                    this.R = str2;
                    this.S = it;
                    this.T = i4;
                    this.U = i10222;
                    this.V = 3;
                    if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC7329sT2 = interfaceC7329sT3;
                    String str9 = str2;
                    i = i10222;
                    i2 = i4;
                    str = str9;
                    x623 = x62;
                    i9 = i3;
                    if (!it.hasNext()) {
                    }
                } else {
                    i2 = i13;
                    it = it;
                    x623 = x623;
                    i9 = i9;
                    interfaceC7329sT2 = interfaceC7329sT2;
                    str = str;
                    i = i;
                    if (!it.hasNext()) {
                        interfaceC7329sT4 = interfaceC7329sT2;
                        x622 = x623;
                        i6 = i9;
                        list.size();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            if (((V90) obj4).h) {
                                arrayList.add(obj4);
                            }
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                        }
                        return C0589Fq2.a;
                    }
                }
            }
        }
        String str10 = (String) a;
        if (!this.Z) {
            X62.b(x623);
            X62.c(x623);
        }
        it = list.iterator();
        i = 0;
        str = str10;
        interfaceC7329sT2 = interfaceC7329sT;
        i2 = 0;
        if (!it.hasNext()) {
        }
    }
}
