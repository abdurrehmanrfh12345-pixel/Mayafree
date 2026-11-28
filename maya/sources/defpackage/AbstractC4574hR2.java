package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.util.List;

/* renamed from: hR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4574hR2 {
    public static C1854Rv0 a;
    public static volatile InterfaceC0543Ff0 b;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
    
        if ((!r8) == false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005f -> B:10:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C0017Ad2 c0017Ad2, CS cs) {
        C4122fe0 c4122fe0;
        int i;
        boolean z;
        if (cs instanceof C4122fe0) {
            C4122fe0 c4122fe02 = (C4122fe0) cs;
            int i2 = c4122fe02.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4122fe02.S = i2 - Integer.MIN_VALUE;
                c4122fe0 = c4122fe02;
                Object obj = c4122fe0.R;
                Object obj2 = EnumC7579tT.N;
                i = c4122fe0.S;
                if (i != 0) {
                    LX2.c(obj);
                    List list = c0017Ad2.R.f0.a;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            z = false;
                            break;
                        }
                        if (((OA1) list.get(i3)).d) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C0017Ad2 c0017Ad22 = c4122fe0.Q;
                    LX2.c(obj);
                    c0017Ad2 = c0017Ad22;
                    List list2 = ((HA1) obj).a;
                    int size2 = list2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        if (((OA1) list2.get(i4)).d) {
                            IA1 ia1 = IA1.P;
                            c4122fe0.Q = c0017Ad2;
                            c4122fe0.S = 1;
                            obj = c0017Ad2.b(ia1, c4122fe0);
                            c0017Ad2 = c0017Ad2;
                            if (obj == obj2) {
                                return obj2;
                            }
                            List list22 = ((HA1) obj).a;
                            int size22 = list22.size();
                            int i42 = 0;
                            while (i42 < size22) {
                            }
                        } else {
                            i42++;
                        }
                    }
                    return C0589Fq2.a;
                }
            }
        }
        c4122fe0 = new DS(cs);
        Object obj3 = c4122fe0.R;
        Object obj22 = EnumC7579tT.N;
        i = c4122fe0.S;
        if (i != 0) {
        }
    }

    public static final Object b(C0329Dd2 c0329Dd2, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        Object Q0 = c0329Dd2.Q0(new C4373ge0(cs.h(), interfaceC0959Jf0, null), cs);
        return Q0 == EnumC7579tT.N ? Q0 : C0589Fq2.a;
    }

    public static boolean c(byte b2) {
        return b2 > -65;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(Context context, String str, String str2, String str3, String str4) {
        Object rk1;
        boolean booleanValue;
        Object rk12;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        boolean z;
        try {
            interfaceC0543Ff0 = b;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (interfaceC0543Ff0 != null) {
            boolean booleanValue2 = ((Boolean) interfaceC0543Ff0.l(str)).booleanValue();
            z = true;
            if (booleanValue2) {
                rk1 = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                booleanValue = ((Boolean) rk1).booleanValue();
                File file = W5.a;
                W5.c("PCWORK tell " + str4 + " spoken=" + booleanValue);
                if (booleanValue) {
                    Context applicationContext = context.getApplicationContext();
                    try {
                        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                        notificationManager.createNotificationChannel(new NotificationChannel("pc_work", AbstractC8320wQ2.h(applicationContext, R.string.system_pcwork_channel, new Object[0]), 3));
                        int hashCode = (str4.hashCode() & 32767) + 1346568192;
                        PendingIntent activity = PendingIntent.getActivity(applicationContext, hashCode, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "pc_hub").addFlags(335544320), 201326592);
                        C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "pc_work");
                        c6888qh1.v.icon = R.drawable.ic_stat_maya;
                        c6888qh1.e = C6888qh1.c(str2);
                        c6888qh1.f = C6888qh1.c(str3);
                        C6510pB1 c6510pB1 = new C6510pB1(12);
                        c6510pB1.P = C6888qh1.c(str3);
                        c6888qh1.e(c6510pB1);
                        c6888qh1.d(8);
                        c6888qh1.d(16);
                        c6888qh1.g = activity;
                        HT2.d(applicationContext, c6888qh1, "pc_work");
                        notificationManager.notify(hashCode, c6888qh1.b());
                        rk12 = C0589Fq2.a;
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    Throwable a2 = SK1.a(rk12);
                    if (a2 != null) {
                        File file2 = W5.a;
                        W5.c("PCWORK notice failed ".concat(a2.getClass().getSimpleName()));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        rk1 = Boolean.valueOf(z);
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        booleanValue = ((Boolean) rk1).booleanValue();
        File file3 = W5.a;
        W5.c("PCWORK tell " + str4 + " spoken=" + booleanValue);
        if (booleanValue) {
        }
    }
}
