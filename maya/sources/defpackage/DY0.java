package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.telephony.SmsManager;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DY0(MayaForegroundService mayaForegroundService, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DY0(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = MayaForegroundService.u0(mayaForegroundService, this.T, this.U, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        String str = (String) obj;
        C6719q10 D = C6719q10.c.D(mayaForegroundService.getApplicationContext());
        String obj2 = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj2 == null) {
            obj2 = "";
        }
        String str2 = obj2;
        if (str2.length() == 0) {
            return EnumC6968r10.O;
        }
        Context context = D.a;
        if (RQ2.b(context, "android.permission.SEND_SMS") != 0) {
            return EnumC6968r10.P;
        }
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str2.charAt(i2);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (sb2.length() > 10) {
            sb2 = AbstractC1564Pa2.q0(10, sb2);
        }
        String concat = "sms_".concat(sb2);
        SharedPreferences sharedPreferences = D.b;
        long j = sharedPreferences.getLong(concat, 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j > 0) {
            long j2 = currentTimeMillis - j;
            if (j2 >= 0 && j2 < 1800000) {
                return EnumC6968r10.Q;
            }
        }
        String Y = UG.Y(D.d(), this.V);
        try {
            SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) context.getSystemService(SmsManager.class) : SmsManager.getDefault();
            ArrayList<String> divideMessage = smsManager.divideMessage(Y);
            smsManager.sendMultipartTextMessage(str2, null, divideMessage, null, null);
            sharedPreferences.edit().putLong(concat, System.currentTimeMillis()).apply();
            divideMessage.size();
            return EnumC6968r10.N;
        } catch (Exception unused) {
            return EnumC6968r10.R;
        }
    }
}
